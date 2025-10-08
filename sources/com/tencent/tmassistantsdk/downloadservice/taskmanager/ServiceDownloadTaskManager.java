package com.tencent.tmassistantsdk.downloadservice.taskmanager;

import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadTaskInfo;
import com.tencent.tmassistantsdk.downloadservice.ApkDownloadManager;
import com.tencent.tmassistantsdk.downloadservice.DownloadHelper;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import com.tencent.tmassistantsdk.downloadservice.IDownloadManagerListener;
import com.tencent.tmassistantsdk.storage.TMAssistantFile;
import com.tencent.tmassistantsdk.util.TMLog;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public class ServiceDownloadTaskManager implements IDownloadManagerListener {
    protected static final String TAG = "ServiceDownloadTaskManager";
    protected ArrayList<ServiceDownloadTask> mServiceTaskList = new ArrayList<>();
    protected IServiceDownloadTaskManagerListener mListener = null;

    public ServiceDownloadTaskManager(ArrayList<ServiceDownloadTask> arrayList) {
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        this.mServiceTaskList.addAll(arrayList);
    }

    @Override // com.tencent.tmassistantsdk.downloadservice.IDownloadManagerListener
    public void OnDownloadProgressChanged(String str, long j16, long j17) {
        ArrayList<ServiceDownloadTask> arrayListFindDownloadTask;
        if (this.mListener == null || (arrayListFindDownloadTask = findDownloadTask(str)) == null || arrayListFindDownloadTask.size() <= 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator<ServiceDownloadTask> it = arrayListFindDownloadTask.iterator();
        while (it.hasNext()) {
            ServiceDownloadTask next = it.next();
            if (next.checkIsNeedUpdateProgress(j16, j17, jCurrentTimeMillis)) {
                TMLog.i(TAG, "OnDownloadProgressChanged,clientKey:" + next.mClientKey + ",receivedLen:" + j16 + ",url:" + str.hashCode());
                this.mListener.OnDownloadProgressChanged(next.mClientKey, str, j16, j17);
            }
        }
    }

    @Override // com.tencent.tmassistantsdk.downloadservice.IDownloadManagerListener
    public void OnDownloadStateChanged(String str, int i16, int i17, String str2, boolean z16, boolean z17) {
        ArrayList<ServiceDownloadTask> arrayListFindDownloadTask;
        if (this.mListener == null || (arrayListFindDownloadTask = findDownloadTask(str)) == null || arrayListFindDownloadTask.size() <= 0) {
            return;
        }
        Iterator<ServiceDownloadTask> it = arrayListFindDownloadTask.iterator();
        while (it.hasNext()) {
            ServiceDownloadTask next = it.next();
            TMLog.i(TAG, "OnDownloadStateChanged,clientKey:" + next.mClientKey + ",state:" + i16 + ",errorcode:" + i17 + ",url:" + str.hashCode());
            next.mState = i16;
            this.mListener.OnDownloadStateChanged(next.mClientKey, str, i16, i17, str2, z16, z17);
        }
    }

    public void cancelDownload(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        TMLog.i(TAG, "cancelDownload,clientKey:".concat(str));
        ServiceDownloadTask serviceDownloadTaskFindDownloadTask = findDownloadTask(str, str2);
        if (serviceDownloadTaskFindDownloadTask != null) {
            this.mServiceTaskList.remove(serviceDownloadTaskFindDownloadTask);
            TMLog.i(TAG, "cancelDownload,clientKey:" + str + ",remove taskItem");
        } else {
            TMLog.w(TAG, "cancelDownload,clientKey:" + str + ",taskItem is null");
        }
        ArrayList<ServiceDownloadTask> arrayListFindDownloadTask = findDownloadTask(str2);
        if (arrayListFindDownloadTask == null || arrayListFindDownloadTask.size() == 0) {
            TMLog.i(TAG, "cancelDownload,clientKey:" + str + ",taskItem is the only on cancelAll");
            ApkDownloadManager.getInstance().cancelDownload(str2);
        }
    }

    public synchronized ServiceDownloadTask findDownloadTask(String str, String str2) {
        if (str == null || str2 == null) {
            return null;
        }
        Iterator<ServiceDownloadTask> it = this.mServiceTaskList.iterator();
        while (it.hasNext()) {
            ServiceDownloadTask next = it.next();
            String str3 = next.mClientKey;
            if (str3 != null && str3.equals(str) && next.mUrl.equals(str2)) {
                return next;
            }
        }
        return null;
    }

    public TMAssistantDownloadTaskInfo getDownloadTaskInfo(String str, String str2) throws NoSuchAlgorithmException {
        DownloadInfo downloadInfoQueryDownloadInfo = ApkDownloadManager.getInstance().queryDownloadInfo(str2);
        if (downloadInfoQueryDownloadInfo != null) {
            return new TMAssistantDownloadTaskInfo(downloadInfoQueryDownloadInfo.mURL, TMAssistantFile.getSaveFilePath(downloadInfoQueryDownloadInfo.mFileName), downloadInfoQueryDownloadInfo.mStatus, downloadInfoQueryDownloadInfo.mReceivedBytes, downloadInfoQueryDownloadInfo.getTotalSize(), downloadInfoQueryDownloadInfo.mContentType);
        }
        if (DownloadHelper.isDownloadFileExisted(str2, "application/vnd.android.package-archive")) {
            String strGenerateFileNameFromURL = DownloadHelper.generateFileNameFromURL(str2, "application/vnd.android.package-archive");
            String saveFilePath = TMAssistantFile.getSaveFilePath(strGenerateFileNameFromURL);
            TMAssistantFile tMAssistantFile = new TMAssistantFile(strGenerateFileNameFromURL, strGenerateFileNameFromURL);
            return new TMAssistantDownloadTaskInfo(str2, saveFilePath, 4, tMAssistantFile.length(), tMAssistantFile.length(), "application/vnd.android.package-archive");
        }
        if (!DownloadHelper.isDownloadFileExisted(str2, "application/tm.android.apkdiff")) {
            removeDownloadTask(str2);
            return null;
        }
        String strGenerateFileNameFromURL2 = DownloadHelper.generateFileNameFromURL(str2, "application/tm.android.apkdiff");
        String saveFilePath2 = TMAssistantFile.getSaveFilePath(strGenerateFileNameFromURL2);
        TMAssistantFile tMAssistantFile2 = new TMAssistantFile(strGenerateFileNameFromURL2, strGenerateFileNameFromURL2);
        return new TMAssistantDownloadTaskInfo(str2, saveFilePath2, 4, tMAssistantFile2.length(), tMAssistantFile2.length(), "application/tm.android.apkdiff");
    }

    public void pauseDownload(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        TMLog.i(TAG, "pauseDownload,clientKey:".concat(str));
        ServiceDownloadTask serviceDownloadTaskFindDownloadTask = findDownloadTask(str, str2);
        if (serviceDownloadTaskFindDownloadTask != null) {
            serviceDownloadTaskFindDownloadTask.mState = 3;
            this.mServiceTaskList.remove(serviceDownloadTaskFindDownloadTask);
            TMLog.i(TAG, "pauseDownload,clientKey:" + str + ",remove taskItem");
            ArrayList<ServiceDownloadTask> arrayListFindDownloadTask = findDownloadTask(str2);
            if (arrayListFindDownloadTask == null || arrayListFindDownloadTask.size() == 0) {
                TMLog.i(TAG, "pauseDownload,clientKey:" + str + ",taskItem is the only on pauseAll");
                ApkDownloadManager.getInstance().pauseDownload(str2);
                TMLog.i(TAG, "pauseDownload end,clientKey:" + str + ",taskItem is the only on pauseAll");
            }
            IServiceDownloadTaskManagerListener iServiceDownloadTaskManagerListener = this.mListener;
            if (iServiceDownloadTaskManagerListener != null) {
                iServiceDownloadTaskManagerListener.OnDownloadStateChanged(str, str2, serviceDownloadTaskFindDownloadTask.mState, 0, null, false, false);
            }
        } else {
            TMLog.w(TAG, "pauseDownload,clientKey:" + str + ",taskItem is null");
        }
        TMLog.i(TAG, "pauseDownload end,clientKey:".concat(str));
    }

    public void registerApkDownloadManagerListener() {
        ApkDownloadManager.getInstance().AddDownloadListener(this);
    }

    public synchronized void removeDownloadTask(String str) {
        if (str == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<ServiceDownloadTask> it = this.mServiceTaskList.iterator();
        while (it.hasNext()) {
            ServiceDownloadTask next = it.next();
            if (next.mUrl.equals(str)) {
                arrayList.add(next);
            }
        }
        if (arrayList.size() > 0) {
            this.mServiceTaskList.removeAll(arrayList);
        }
    }

    public void setListener(IServiceDownloadTaskManagerListener iServiceDownloadTaskManagerListener) {
        this.mListener = iServiceDownloadTaskManagerListener;
    }

    public int startDownload(String str, String str2, String str3, long j16, int i16, String str4, String str5, Map<String, String> map) {
        if (str == null || str2 == null) {
            return 3;
        }
        TMLog.i(TAG, "startDownload,clientKey:".concat(str));
        if (findDownloadTask(str, str2) != null) {
            TMLog.i(TAG, "startDownload,clientKey:" + str + ",taskItem isn't null");
            return ApkDownloadManager.getInstance().startDownload(str2, str3, j16, i16, str4, str5, map);
        }
        ArrayList<ServiceDownloadTask> arrayListFindDownloadTask = findDownloadTask(str2);
        ServiceDownloadTask serviceDownloadTask = new ServiceDownloadTask(str, str2);
        serviceDownloadTask.mState = 1;
        this.mServiceTaskList.add(serviceDownloadTask);
        TMLog.i(TAG, "startDownload,clientKey:" + str + ",add newTask");
        Iterator<ServiceDownloadTask> it = arrayListFindDownloadTask.iterator();
        boolean z16 = false;
        boolean z17 = false;
        while (it.hasNext()) {
            int i17 = it.next().mState;
            if (i17 == 2) {
                z16 = true;
            } else if (i17 == 1) {
                z17 = true;
            }
        }
        if (!z16 && !z17) {
            TMLog.i(TAG, "startDownload,clientKey:" + str + ",start newTask download");
            return ApkDownloadManager.getInstance().startDownload(str2, str3, j16, i16, str4, str5, map);
        }
        if (z16) {
            serviceDownloadTask.mState = 2;
        } else if (z17) {
            serviceDownloadTask.mState = 1;
        }
        IServiceDownloadTaskManagerListener iServiceDownloadTaskManagerListener = this.mListener;
        if (iServiceDownloadTaskManagerListener != null) {
            iServiceDownloadTaskManagerListener.OnDownloadStateChanged(str, str2, serviceDownloadTask.mState, 0, null, false, false);
        }
        TMLog.i(TAG, "startDownload,clientKey:" + str + ",newTask is downloading, state = " + serviceDownloadTask.mState);
        return 0;
    }

    public void unRegisterApkDownloadManagerListener() {
        ApkDownloadManager.getInstance().RemoveDownloadListener(this);
    }

    public synchronized ArrayList<ServiceDownloadTask> findDownloadTask(String str) {
        if (str == null) {
            return null;
        }
        ArrayList<ServiceDownloadTask> arrayList = new ArrayList<>();
        Iterator<ServiceDownloadTask> it = this.mServiceTaskList.iterator();
        while (it.hasNext()) {
            ServiceDownloadTask next = it.next();
            if (next.mUrl.equals(str)) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }
}
