package com.tencent.tmassistantsdk.downloadservice;

import com.tencent.tmassistantsdk.downloadservice.NetworkMonitorReceiver;
import com.tencent.tmassistantsdk.storage.DBManager;
import com.tencent.tmassistantsdk.util.TMLog;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public class ApkDownloadManager implements NetworkMonitorReceiver.INetworkChangedObserver {
    protected static final long INTERVAL = 180000;
    protected static final String TAG = "ApkDownloadManager";
    protected static ApkDownloadManager mApkDownloadManager;
    final Map<String, DownloadInfo> mDownloads = new ConcurrentHashMap();

    private ApkDownloadManager() {
    }

    public static ApkDownloadManager getInstance() {
        if (mApkDownloadManager == null) {
            mApkDownloadManager = new ApkDownloadManager();
        }
        return mApkDownloadManager;
    }

    public void AddDownloadListener(IDownloadManagerListener iDownloadManagerListener) {
        TMLog.i(TAG, "call AddDownloadListener, dl: " + iDownloadManagerListener);
        DownloadListenerManager.getInstance().Add(iDownloadManagerListener);
    }

    public void RemoveDownloadListener(IDownloadManagerListener iDownloadManagerListener) {
        TMLog.i(TAG, "call RemoveDownloadListener, dl: " + iDownloadManagerListener);
        DownloadListenerManager.getInstance().Remove(iDownloadManagerListener);
    }

    public void cancelDownload(String str) {
        TMLog.i(TAG, "call cancelDownload, url: " + str);
        DownloadInfo downloadInfoRemove = this.mDownloads.remove(str);
        if (downloadInfoRemove != null) {
            downloadInfoRemove.stopDownload();
        }
    }

    public void init() {
        TMLog.i(TAG, "Start to load DownloadInfo list.");
        this.mDownloads.clear();
        ArrayList<DownloadInfo> arrayListQueryDownloadInfoList = DBManager.getInstance().queryDownloadInfoList();
        if (arrayListQueryDownloadInfoList != null) {
            TMLog.i(TAG, "The size of downloadinfo_list: " + arrayListQueryDownloadInfoList.size());
            Iterator<DownloadInfo> it = arrayListQueryDownloadInfoList.iterator();
            while (it.hasNext()) {
                DownloadInfo next = it.next();
                TMLog.i(TAG, "---------------load download info---------------");
                next.dump(TAG);
                this.mDownloads.put(next.mURL, next);
                if (!next.hasFinished()) {
                    next.updateStatus(3, false);
                }
            }
        }
        TMLog.i(TAG, "Add NetworkChangedObserver to NetworkMonitorReceiver");
        NetworkMonitorReceiver.getInstance().addNetworkChangedObserver(this);
    }

    public Boolean isAllDownloadFinished() {
        Iterator<String> it = this.mDownloads.keySet().iterator();
        while (it.hasNext()) {
            if (!this.mDownloads.get(it.next()).hasFinished()) {
                return Boolean.FALSE;
            }
        }
        return Boolean.TRUE;
    }

    @Override // com.tencent.tmassistantsdk.downloadservice.NetworkMonitorReceiver.INetworkChangedObserver
    public void onNetworkChanged() throws IOException {
        TMLog.i(TAG, "onNetworkChanged");
        if (DownloadHelper.isNetworkConncted() && DownloadSetting.getInstance().isAutoDownload()) {
            String netStatus = DownloadHelper.getNetStatus();
            TMLog.i(TAG, "currentNetType = " + netStatus);
            Iterator<String> it = this.mDownloads.keySet().iterator();
            while (it.hasNext()) {
                DownloadInfo downloadInfo = this.mDownloads.get(it.next());
                if (DownloadSetting.getInstance().isAutoDownload(downloadInfo.mNetType, netStatus)) {
                    TMLog.i(TAG, "onNetworkChanged, errCode = " + downloadInfo.mDownloadFailedErrCode);
                    int i16 = downloadInfo.mDownloadFailedErrCode;
                    if (i16 == 601 || i16 == 602 || i16 == 605 || i16 == 603 || i16 == 606) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        TMLog.i(TAG, "onNetworkChanged, currentTime = " + jCurrentTimeMillis + ", DownloadFailedTime = " + downloadInfo.mDownloadFailedTime);
                        if (jCurrentTimeMillis - downloadInfo.mDownloadFailedTime < INTERVAL) {
                            downloadInfo.startDownloadIfReady(true);
                        }
                    }
                }
            }
        }
    }

    public void pauseDownload(String str) {
        TMLog.i(TAG, "call pauseDownload, url: " + str);
        DownloadInfo downloadInfo = this.mDownloads.get(str);
        if (downloadInfo != null) {
            downloadInfo.pauseDownload();
        }
    }

    public DownloadInfo queryDownloadInfo(String str) {
        TMLog.i(TAG, "call queryDownloadInfo, url: " + str);
        DownloadInfo downloadInfoQueryDownloadInfoByUrl = this.mDownloads.get(str);
        if (downloadInfoQueryDownloadInfoByUrl == null) {
            downloadInfoQueryDownloadInfoByUrl = DBManager.getInstance().queryDownloadInfoByUrl(str);
        }
        boolean zIsDownloadFileExisted = downloadInfoQueryDownloadInfoByUrl != null ? downloadInfoQueryDownloadInfoByUrl.mContentType.equals("application/tm.android.apkdiff") ? DownloadHelper.isDownloadFileExisted(str, downloadInfoQueryDownloadInfoByUrl.mContentType) : DownloadHelper.isDownloadFileExisted(downloadInfoQueryDownloadInfoByUrl.mFileName) : false;
        if (downloadInfoQueryDownloadInfoByUrl == null || !downloadInfoQueryDownloadInfoByUrl.hasReceivedAllDataBytes() || zIsDownloadFileExisted) {
            return downloadInfoQueryDownloadInfoByUrl;
        }
        this.mDownloads.remove(str);
        DBManager.getInstance().deleteDownloadInfo(str);
        return null;
    }

    public int startDownload(String str, String str2, long j16, int i16, String str3, String str4, Map<String, String> map) {
        TMLog.i(TAG, "call startDownload, url: " + str + "priority: " + i16);
        if (!DownloadHelper.isNetworkConncted()) {
            TMLog.i(TAG, "call startDownload, return errCode: 1");
            return 1;
        }
        if (!DownloadHelper.getNetStatus().equalsIgnoreCase("wifi") && DownloadSetting.getInstance().getIsDownloadWifiOnly()) {
            TMLog.i(TAG, "call startDownload, return errCode: 2");
            return 2;
        }
        if (!DownloadHelper.isValidURL(str)) {
            TMLog.i(TAG, "call startDownload, return errCode: 3");
            return 3;
        }
        if (DownloadHelper.isDownloadFileExisted(str, str3)) {
            TMLog.i(TAG, "call startDownload, return errCode: 4");
            return 4;
        }
        DownloadInfo downloadInfoQueryDownloadInfoByUrl = this.mDownloads.get(str);
        if (downloadInfoQueryDownloadInfoByUrl == null) {
            downloadInfoQueryDownloadInfoByUrl = DBManager.getInstance().queryDownloadInfoByUrl(str);
            if (downloadInfoQueryDownloadInfoByUrl == null) {
                DownloadInfo downloadInfo = new DownloadInfo(str, str2, j16, i16, str3);
                if (downloadInfo.mContentType.equals("resource/tm.android.unknown")) {
                    downloadInfo.mFileName = str4;
                }
                downloadInfoQueryDownloadInfoByUrl = downloadInfo;
            } else {
                if (downloadInfoQueryDownloadInfoByUrl.mContentType.equals("application/tm.android.apkdiff") ? DownloadHelper.isDownloadFileExisted(str, downloadInfoQueryDownloadInfoByUrl.mContentType) : DownloadHelper.isDownloadFileExisted(downloadInfoQueryDownloadInfoByUrl.mFileName)) {
                    TMLog.i(TAG, "call startDownload, return errCode: 4");
                    return 4;
                }
            }
            this.mDownloads.put(str, downloadInfoQueryDownloadInfoByUrl);
        }
        HashMap<String, String> map2 = (HashMap) map;
        downloadInfoQueryDownloadInfoByUrl.setHeaderParams(map2);
        boolean zIsDownloadFileExisted = downloadInfoQueryDownloadInfoByUrl.mContentType.equals("application/tm.android.apkdiff") ? DownloadHelper.isDownloadFileExisted(str, downloadInfoQueryDownloadInfoByUrl.mContentType) : DownloadHelper.isDownloadFileExisted(downloadInfoQueryDownloadInfoByUrl.mFileName);
        TMLog.i(TAG, "fileExited = " + zIsDownloadFileExisted);
        if (zIsDownloadFileExisted) {
            return 4;
        }
        if (downloadInfoQueryDownloadInfoByUrl.hasReceivedAllDataBytes() && !zIsDownloadFileExisted) {
            this.mDownloads.remove(str);
            DBManager.getInstance().deleteDownloadInfo(str);
            DownloadInfo downloadInfo2 = new DownloadInfo(str, str2, j16, i16, str3);
            if (downloadInfo2.mContentType.equals("resource/tm.android.unknown")) {
                downloadInfo2.mFileName = str4;
            }
            downloadInfo2.setHeaderParams(map2);
            this.mDownloads.put(str, downloadInfo2);
            downloadInfoQueryDownloadInfoByUrl = downloadInfo2;
        }
        int iStartDownloadIfReady = downloadInfoQueryDownloadInfoByUrl.startDownloadIfReady();
        TMLog.i(TAG, "call startDownload, return errCode: " + iStartDownloadIfReady);
        return iStartDownloadIfReady;
    }

    public void uninit() {
        NetworkMonitorReceiver.getInstance().removeNetworkChangedObserver(this);
        ArrayList<DownloadInfo> arrayList = new ArrayList<>();
        if (!this.mDownloads.isEmpty()) {
            Iterator<String> it = this.mDownloads.keySet().iterator();
            while (it.hasNext()) {
                DownloadInfo downloadInfo = this.mDownloads.get(it.next());
                if (downloadInfo.mStatus == 2) {
                    pauseDownload(downloadInfo.mURL);
                }
                arrayList.add(downloadInfo);
            }
        }
        TMLog.i(TAG, "Start to save DownloadInfo list.");
        DBManager.getInstance().saveDownloadInfoList(arrayList);
    }
}
