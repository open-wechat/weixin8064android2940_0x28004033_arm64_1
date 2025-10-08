package com.tencent.tmassistantsdk.openSDK;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadTaskInfo;
import com.tencent.tmassistantsdk.downloadservice.NetworkMonitorReceiver;
import com.tencent.tmassistantsdk.logreport.DownloadReportManager;
import com.tencent.tmassistantsdk.logreport.GetSettingEngine;
import com.tencent.tmassistantsdk.logreport.LogReportManager;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.QQDownloaderInstalled;
import com.tencent.tmassistantsdk.openSDK.param.jce.BatchDownloadActionRequest;
import com.tencent.tmassistantsdk.protocol.jce.DownloadChunkLogInfo;
import com.tencent.tmassistantsdk.util.GlobalUtil;
import com.tencent.tmassistantsdk.util.TMLog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes11.dex */
public class TMQQDownloaderOpenSDK_V2 extends BaseQQDownloaderOpenSDK implements ITMQQDownloaderOpenSDKListener, QQDownloaderInstalled.IQQDownloaderInstalled {
    protected static final String TAG = "QQDownloaderOpenSDK";
    protected static TMQQDownloaderOpenSDK_V2 mInstance;
    protected CopyOnWriteArrayList<TMQQDownloaderOpenSDKParam> mTaskList;

    public TMQQDownloaderOpenSDK_V2() {
        this.mTaskList = null;
        this.mTaskList = new CopyOnWriteArrayList<>();
    }

    public static String about() {
        return "TMQQDownloaderOpenSDK_2014_05_13_17_36_release_35169";
    }

    private synchronized void addToTaskList(TMQQDownloaderOpenSDKParam tMQQDownloaderOpenSDKParam) {
        boolean z16;
        String str;
        if (tMQQDownloaderOpenSDKParam != null) {
            CopyOnWriteArrayList<TMQQDownloaderOpenSDKParam> copyOnWriteArrayList = this.mTaskList;
            if (copyOnWriteArrayList != null) {
                Iterator<TMQQDownloaderOpenSDKParam> it = copyOnWriteArrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z16 = false;
                        break;
                    }
                    TMQQDownloaderOpenSDKParam next = it.next();
                    String str2 = next.taskAppId;
                    z16 = true;
                    if (str2 == null) {
                        String str3 = next.taskPackageName;
                        if (str3 != null && str3.equals(tMQQDownloaderOpenSDKParam.taskPackageName)) {
                            break;
                        }
                    } else if (str2.equals(tMQQDownloaderOpenSDKParam.taskAppId) && ((str = next.taskPackageName) == null || str.equals(tMQQDownloaderOpenSDKParam.taskPackageName))) {
                        break;
                    }
                }
                if (!z16) {
                    this.mTaskList.add(tMQQDownloaderOpenSDKParam);
                }
            }
        }
    }

    private int getBatchRequestType(boolean z16, int i16) {
        if (z16) {
            if (i16 != 0) {
                if (i16 == 1) {
                    return 1;
                }
                if (i16 == 2) {
                    return 6;
                }
                if (i16 == 3) {
                    return 5;
                }
            }
        } else {
            if (i16 == 0 || i16 == 1) {
                return 4;
            }
            if (i16 == 2) {
                return 8;
            }
            if (i16 == 3) {
                return 7;
            }
        }
        return 2;
    }

    public static synchronized TMQQDownloaderOpenSDK_V2 getInstance() {
        if (mInstance == null) {
            mInstance = new TMQQDownloaderOpenSDK_V2();
        }
        return mInstance;
    }

    private void onProgressChanged(TMQQDownloaderOpenSDKParam tMQQDownloaderOpenSDKParam, long j16, long j17) {
        Iterator<WeakReference<ITMQQDownloaderOpenSDKListener>> it = this.mWeakListenerArrayList.iterator();
        while (it.hasNext()) {
            ITMQQDownloaderOpenSDKListener iTMQQDownloaderOpenSDKListener = it.next().get();
            if (iTMQQDownloaderOpenSDKListener == null) {
                TMLog.i(TAG, "onDownloadStateChanged listener = null");
            } else {
                iTMQQDownloaderOpenSDKListener.OnDownloadTaskProgressChanged(tMQQDownloaderOpenSDKParam, j16, j17);
            }
        }
    }

    @Override // com.tencent.tmassistantsdk.openSDK.ITMQQDownloaderOpenSDKListener
    public void OnDownloadTaskProgressChanged(TMQQDownloaderOpenSDKParam tMQQDownloaderOpenSDKParam, long j16, long j17) {
        if (tMQQDownloaderOpenSDKParam != null) {
            onProgressChanged(tMQQDownloaderOpenSDKParam, j16, j17);
        }
    }

    @Override // com.tencent.tmassistantsdk.openSDK.ITMQQDownloaderOpenSDKListener
    public void OnDownloadTaskStateChanged(TMQQDownloaderOpenSDKParam tMQQDownloaderOpenSDKParam, int i16, int i17, String str) {
        if (tMQQDownloaderOpenSDKParam != null) {
            onStateChanged(tMQQDownloaderOpenSDKParam, i16, i17, str);
        }
    }

    @Override // com.tencent.tmassistantsdk.openSDK.ITMQQDownloaderOpenSDKListener
    public void OnQQDownloaderInvalid() {
        Iterator<WeakReference<ITMQQDownloaderOpenSDKListener>> it = this.mWeakListenerArrayList.iterator();
        while (it.hasNext()) {
            ITMQQDownloaderOpenSDKListener iTMQQDownloaderOpenSDKListener = it.next().get();
            if (iTMQQDownloaderOpenSDKListener == null) {
                TMLog.i(TAG, "OnQQDownloaderInvalid listener = null");
            } else {
                iTMQQDownloaderOpenSDKListener.OnQQDownloaderInvalid();
            }
        }
    }

    @Override // com.tencent.tmassistantsdk.openSDK.ITMQQDownloaderOpenSDKListener
    public void OnServiceFree() {
        Iterator<WeakReference<ITMQQDownloaderOpenSDKListener>> it = this.mWeakListenerArrayList.iterator();
        while (it.hasNext()) {
            ITMQQDownloaderOpenSDKListener iTMQQDownloaderOpenSDKListener = it.next().get();
            if (iTMQQDownloaderOpenSDKListener == null) {
                TMLog.i(TAG, "OnQQDownloaderInvalid listener = null");
            } else {
                iTMQQDownloaderOpenSDKListener.OnServiceFree();
            }
        }
    }

    public long addBatchUpdateOperationToDB(ArrayList<TMQQDownloaderOpenSDKParam> arrayList, boolean z16, int i16, String str, String str2, String str3) {
        byte[] bArrBuildSendData;
        boolean z17 = arrayList == null || arrayList.size() == 0;
        int batchRequestType = getBatchRequestType(z17, i16);
        if (batchRequestType != 3 && !z17) {
            Iterator<TMQQDownloaderOpenSDKParam> it = arrayList.iterator();
            while (it.hasNext()) {
                TMQQDownloaderOpenSDKParam next = it.next();
                if (next != null) {
                    addToTaskList(next);
                }
            }
        }
        BatchDownloadActionRequest batchDownloadActionRequestBuildBatchActionRequest = TMQQDownloaderOpenSDKDataProcessor.buildBatchActionRequest(batchRequestType, arrayList, str, str2, str3);
        if (batchDownloadActionRequestBuildBatchActionRequest == null || (bArrBuildSendData = TMQQDownloaderOpenSDKDataProcessor.buildSendData(batchDownloadActionRequestBuildBatchActionRequest)) == null) {
            return -1L;
        }
        return buildAddDBData(bArrBuildSendData);
    }

    @Override // com.tencent.tmassistantsdk.openSDK.BaseQQDownloaderOpenSDK
    public long addDownloadTaskFromAppDetail(TMQQDownloaderOpenSDKParam tMQQDownloaderOpenSDKParam, boolean z16, boolean z17) {
        addToTaskList(tMQQDownloaderOpenSDKParam);
        return super.buildAddDBData(tMQQDownloaderOpenSDKParam, z16, z17, tMQQDownloaderOpenSDKParam.actionFlag, null, 2);
    }

    @Override // com.tencent.tmassistantsdk.openSDK.BaseQQDownloaderOpenSDK, com.tencent.tmassistantsdk.openSDK.ITMQQDownloaderOpenSDK
    public long addDownloadTaskFromAuthorize(TMQQDownloaderOpenSDKParam tMQQDownloaderOpenSDKParam, String str) {
        addToTaskList(tMQQDownloaderOpenSDKParam);
        return super.buildAddDBData(tMQQDownloaderOpenSDKParam, true, true, tMQQDownloaderOpenSDKParam.actionFlag, str, 3);
    }

    @Override // com.tencent.tmassistantsdk.openSDK.BaseQQDownloaderOpenSDK, com.tencent.tmassistantsdk.openSDK.ITMQQDownloaderOpenSDK
    public long addDownloadTaskFromTaskList(TMQQDownloaderOpenSDKParam tMQQDownloaderOpenSDKParam, boolean z16, boolean z17) {
        addToTaskList(tMQQDownloaderOpenSDKParam);
        return super.buildAddDBData(tMQQDownloaderOpenSDKParam, z16, z17, tMQQDownloaderOpenSDKParam.actionFlag, null, 1);
    }

    @Override // com.tencent.tmassistantsdk.openSDK.BaseQQDownloaderOpenSDK, com.tencent.tmassistantsdk.openSDK.ITMQQDownloaderOpenSDK
    public void destroyQQDownloaderOpenSDK() {
        NetworkMonitorReceiver.getInstance().unregisterReceiver();
        GetSettingEngine.getInstance().cancleRequest();
        LogReportManager.getInstance().cancleReport();
        LogReportManager.getInstance().destory();
        Context context = this.mContext;
        if (context != null) {
            TMQQDownloaderOpenSDKDataProcessor.getInstance(context).unregisterIQQDownloaderOpenSDKListener();
            QQDownloaderInstalled.getInstance().unregisteListener();
            QQDownloaderInstalled.getInstance().unRegisteReceiver(this.mContext);
        }
        GlobalUtil.getInstance().destroy();
        this.mContext = null;
    }

    public ArrayList<TMAssistantDownloadTaskInfo> getBatchTaskState(ArrayList<TMQQDownloaderOpenSDKParam> arrayList, String str, String str2, String str3) throws Exception {
        if (this.mContext == null) {
            throw new Exception("mContext shouldn't be null !");
        }
        if (arrayList == null || arrayList.size() <= 0) {
            throw new Exception("ArrayList<TMQQDownloaderOpenSDKParam> appList cann't be null or empty!");
        }
        int qQDownloadApiLevel = BaseQQDownloaderOpenSDK.getQQDownloadApiLevel(this.mContext);
        if (qQDownloadApiLevel <= 1) {
            return null;
        }
        if (qQDownloadApiLevel >= 4) {
            return TMQQDownloaderOpenSDKDataProcessor.getInstance(this.mContext).getBatchTaskInfos(arrayList, str, str2, str3);
        }
        TMAssistantDownloadTaskInfo downloadTask = TMQQDownloaderOpenSDKDataProcessor.getInstance(this.mContext).getDownloadTask(arrayList.get(0));
        if (downloadTask == null) {
            return null;
        }
        ArrayList<TMAssistantDownloadTaskInfo> arrayList2 = new ArrayList<>();
        arrayList2.add(downloadTask);
        return arrayList2;
    }

    @Override // com.tencent.tmassistantsdk.openSDK.BaseQQDownloaderOpenSDK, com.tencent.tmassistantsdk.openSDK.ITMQQDownloaderOpenSDK
    public TMAssistantDownloadTaskInfo getDownloadTaskState(TMQQDownloaderOpenSDKParam tMQQDownloaderOpenSDKParam) throws Exception {
        Context context = this.mContext;
        if (context == null) {
            throw new Exception("Context shouldn't be null !");
        }
        if (tMQQDownloaderOpenSDKParam != null) {
            return TMQQDownloaderOpenSDKDataProcessor.getInstance(context).getDownloadTask(tMQQDownloaderOpenSDKParam);
        }
        throw new Exception("TMQQDownloaderOpenSDKParam param cann't is null!");
    }

    @Override // com.tencent.tmassistantsdk.openSDK.BaseQQDownloaderOpenSDK, com.tencent.tmassistantsdk.openSDK.ITMQQDownloaderOpenSDK
    public void initQQDownloaderOpenSDK(Context context) {
        this.mContext = context;
        this.hostPackageName = context.getPackageName();
        this.hostVersionCode = GlobalUtil.getAppVersionCode(this.mContext);
        GlobalUtil.getInstance().setContext(this.mContext);
        this.sdkAPILevel = 2;
        Context context2 = this.mContext;
        if (context2 != null) {
            TMQQDownloaderOpenSDKDataProcessor.getInstance(context2).registerIQQDownloaderOpenSDKListener(this);
            QQDownloaderInstalled.getInstance().registeReceiver(this.mContext);
            QQDownloaderInstalled.getInstance().registeListener(this);
        }
        NetworkMonitorReceiver.getInstance().registerReceiver();
        GetSettingEngine.getInstance().sendRequest();
        LogReportManager.getInstance().reportLog();
    }

    @Override // com.tencent.tmassistantsdk.openSDK.QQDownloader.QQDownloaderInstalled.IQQDownloaderInstalled
    public synchronized void onQQDownloaderInstalled(Context context) {
        TMLog.i(TAG, "received qqdownload install broadcase!");
        CopyOnWriteArrayList<TMQQDownloaderOpenSDKParam> copyOnWriteArrayList = this.mTaskList;
        if (copyOnWriteArrayList != null) {
            Iterator<TMQQDownloaderOpenSDKParam> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                TMQQDownloaderOpenSDKParam next = it.next();
                if (next != null) {
                    try {
                        getDownloadTaskState(next);
                    } catch (Exception e16) {
                        m2.n(TAG, e16, "", new Object[0]);
                    }
                    this.mTaskList.remove(next);
                }
            }
        }
    }

    public void releaseIPCConnected() {
        Context context = this.mContext;
        if (context != null) {
            TMQQDownloaderOpenSDKDataProcessor.getInstance(context).releaseIPCClient();
        }
    }

    public void startToAppDetail(Context context, TMQQDownloaderOpenSDKParam tMQQDownloaderOpenSDKParam, boolean z16, boolean z17, int i16) throws Exception {
        if (context == null) {
            throw new Exception("you must input an application or activity context!");
        }
        String string = UUID.randomUUID().toString();
        if (z16) {
            DownloadChunkLogInfo downloadChunkLogInfoCreateNewChunkLogInfo = DownloadReportManager.getInstance().createNewChunkLogInfo((byte) 1);
            downloadChunkLogInfoCreateNewChunkLogInfo.via = tMQQDownloaderOpenSDKParam.via;
            downloadChunkLogInfoCreateNewChunkLogInfo.UUID = string;
            downloadChunkLogInfoCreateNewChunkLogInfo.appId = tMQQDownloaderOpenSDKParam.taskAppId;
            downloadChunkLogInfoCreateNewChunkLogInfo.resultState = 1;
            DownloadReportManager.getInstance().addLogData(downloadChunkLogInfoCreateNewChunkLogInfo);
        }
        if (tMQQDownloaderOpenSDKParam != null) {
            String oplist = super.formatOplist(z16, z17);
            int i17 = 1 != i16 ? 4 : 1;
            addToTaskList(tMQQDownloaderOpenSDKParam);
            TMQQDownloaderOpenSDKDataProcessor.getInstance(this.mContext).handleDownloadTask(tMQQDownloaderOpenSDKParam, i17, oplist, tMQQDownloaderOpenSDKParam.actionFlag, null);
        }
    }

    @Override // com.tencent.tmassistantsdk.openSDK.BaseQQDownloaderOpenSDK, com.tencent.tmassistantsdk.openSDK.ITMQQDownloaderOpenSDK
    public void startToAuthorized(Context context, TMQQDownloaderOpenSDKParam tMQQDownloaderOpenSDKParam, String str) throws Exception {
        if (context == null) {
            throw new Exception("you must input an application or activity context!");
        }
        if (tMQQDownloaderOpenSDKParam == null) {
            throw new Exception("QQDownloaderParam param cann't be null!");
        }
        String string = UUID.randomUUID().toString();
        DownloadChunkLogInfo downloadChunkLogInfoCreateNewChunkLogInfo = DownloadReportManager.getInstance().createNewChunkLogInfo((byte) 1);
        downloadChunkLogInfoCreateNewChunkLogInfo.via = tMQQDownloaderOpenSDKParam.via;
        downloadChunkLogInfoCreateNewChunkLogInfo.UUID = string;
        downloadChunkLogInfoCreateNewChunkLogInfo.appId = tMQQDownloaderOpenSDKParam.taskAppId;
        downloadChunkLogInfoCreateNewChunkLogInfo.resultState = 1;
        DownloadReportManager.getInstance().addLogData(downloadChunkLogInfoCreateNewChunkLogInfo);
        addToTaskList(tMQQDownloaderOpenSDKParam);
        TMQQDownloaderOpenSDKDataProcessor.getInstance(this.mContext).handleDownloadTask(tMQQDownloaderOpenSDKParam, 3, super.formatOplist(true, true), tMQQDownloaderOpenSDKParam.actionFlag, str);
    }

    public int startToBatchUpdateOperation(Context context, ArrayList<TMQQDownloaderOpenSDKParam> arrayList, boolean z16, int i16, String str, String str2, String str3) throws Exception {
        if (context == null) {
            throw new Exception("you must input an application or activity context!");
        }
        int qQDownloadApiLevel = BaseQQDownloaderOpenSDK.getQQDownloadApiLevel(context);
        boolean z17 = true;
        if (qQDownloadApiLevel <= 0) {
            return 1;
        }
        if (qQDownloadApiLevel < 4) {
            return 2;
        }
        if (arrayList != null && arrayList.size() != 0) {
            z17 = false;
        }
        int batchRequestType = getBatchRequestType(z17, i16);
        if (!TMQQDownloaderOpenSDKDataProcessor.getInstance(this.mContext).handleBatchRequestAction(batchRequestType, arrayList, str, str2, str3)) {
            TMLog.w(TAG, "handleBatchRequestAction return false with batchRequestType=" + batchRequestType);
        }
        return 0;
    }

    public void startToDownloadTaskList(Context context, TMQQDownloaderOpenSDKParam tMQQDownloaderOpenSDKParam, boolean z16, boolean z17, int i16) throws Exception {
        if (context == null) {
            throw new Exception("you must input an application or activity context!");
        }
        if (tMQQDownloaderOpenSDKParam == null) {
            return;
        }
        String string = UUID.randomUUID().toString();
        if (z16) {
            DownloadChunkLogInfo downloadChunkLogInfoCreateNewChunkLogInfo = DownloadReportManager.getInstance().createNewChunkLogInfo((byte) 1);
            downloadChunkLogInfoCreateNewChunkLogInfo.UUID = string;
            downloadChunkLogInfoCreateNewChunkLogInfo.requestUrl = "";
            downloadChunkLogInfoCreateNewChunkLogInfo.via = tMQQDownloaderOpenSDKParam.via;
            downloadChunkLogInfoCreateNewChunkLogInfo.appId = tMQQDownloaderOpenSDKParam.taskAppId;
            DownloadReportManager.getInstance().addLogData(downloadChunkLogInfoCreateNewChunkLogInfo);
        }
        if (tMQQDownloaderOpenSDKParam != null) {
            String oplist = super.formatOplist(z16, z17);
            int i17 = 1 == i16 ? 2 : 5;
            addToTaskList(tMQQDownloaderOpenSDKParam);
            TMQQDownloaderOpenSDKDataProcessor.getInstance(this.mContext).handleDownloadTask(tMQQDownloaderOpenSDKParam, i17, oplist, tMQQDownloaderOpenSDKParam.actionFlag, null);
        }
    }

    @Override // com.tencent.tmassistantsdk.openSDK.BaseQQDownloaderOpenSDK
    public void startToWebView(Context context, String str) throws Exception {
        Context context2;
        if (context == null) {
            throw new Exception("you must input an application or activity context!");
        }
        if (TextUtils.isEmpty(str)) {
            throw new Exception("param url shouldn't be null!");
        }
        HashMap map = new HashMap();
        map.put("url", str);
        String intentUriPath = super.formatIntentUriPath(5, map);
        TMLog.i(TAG, "startToWebView finalPath:" + intentUriPath);
        if (TextUtils.isEmpty(str) || (context2 = this.mContext) == null) {
            return;
        }
        TMQQDownloaderOpenSDKDataProcessor.getInstance(context2).handleUriAction(intentUriPath);
    }

    public void startToAuthorized(Context context, String str) {
        Context context2;
        String encryptUrl = super.formatEncryptUrl(str);
        if (TextUtils.isEmpty(str) || (context2 = this.mContext) == null) {
            return;
        }
        TMQQDownloaderOpenSDKDataProcessor.getInstance(context2).handleUriAction(encryptUrl);
    }
}
