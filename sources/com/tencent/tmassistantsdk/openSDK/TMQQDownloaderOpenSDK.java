package com.tencent.tmassistantsdk.openSDK;

import android.app.Application;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import com.tencent.tmassistantsdk.channel.TMAssistantSDKChannel;
import com.tencent.tmassistantsdk.channel.TMAssistantSDKChannelDataItem;
import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadTaskInfo;
import com.tencent.tmassistantsdk.downloadservice.NetworkMonitorReceiver;
import com.tencent.tmassistantsdk.logreport.DownloadReportManager;
import com.tencent.tmassistantsdk.logreport.GetSettingEngine;
import com.tencent.tmassistantsdk.logreport.LogReportManager;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import com.tencent.tmassistantsdk.protocol.jce.DownloadChunkLogInfo;
import com.tencent.tmassistantsdk.util.GlobalUtil;
import com.tencent.tmassistantsdk.util.TMLog;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public class TMQQDownloaderOpenSDK extends BaseQQDownloaderOpenSDK implements IDownloadStateChangedListener, ITMQQDownloaderOpenSDK {
    public static final String AUTHORITY = "com.tencent.android.qqdownloader.provider";
    public static final Uri CONTENT_URI = AssistantStore.DownloadInfos.CONTENT_URI;
    protected static final String TAG = "QQDownloaderOpenSDK";
    protected static TMQQDownloaderOpenSDK mInstance;
    private byte _hellAccFlag_;
    Map<String, TMQQDownloaderOpenSDKParam> mDownloadParams;
    protected int sdkAPILevel = 1;

    private TMQQDownloaderOpenSDK() {
        this.mDownloadParams = null;
        this.mDownloadParams = new ConcurrentHashMap();
    }

    public static String about() {
        return "TMQQDownloaderOpenSDK_2014_05_13_17_36_release_35169";
    }

    public static synchronized TMQQDownloaderOpenSDK getInstance() {
        if (mInstance == null) {
            mInstance = new TMQQDownloaderOpenSDK();
        }
        return mInstance;
    }

    public static boolean isExistActoin(long j16) {
        ArrayList<TMAssistantSDKChannelDataItem> channelDataItemList;
        if (j16 >= 0 && (channelDataItemList = new TMAssistantSDKChannel().getChannelDataItemList()) != null && channelDataItemList.size() > 0) {
            Iterator<TMAssistantSDKChannelDataItem> it = channelDataItemList.iterator();
            while (it.hasNext()) {
                TMAssistantSDKChannelDataItem next = it.next();
                if (next.mDBIdentity == j16 && next.mDataItemEndTime - next.mDataItemStartTime <= 300000) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean isFileExist(String str) {
        z7 z7VarA = z7.a(str);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        return !z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b);
    }

    private void relateToQQDownloader(Context context, TMQQDownloaderOpenSDKParam tMQQDownloaderOpenSDKParam, String str) {
        Map<String, String> mapParams = super.formatMapParams(tMQQDownloaderOpenSDKParam, false, false);
        mapParams.put("taskid", str);
        String intentUriPath = super.formatIntentUriPath(4, mapParams);
        Intent intent = new Intent("com.tencent.android.qqdownloader.action.RELATED");
        intent.setPackage("com.tencent.android.qqdownloader");
        intent.putExtra("command", "cmd_updatedownload");
        intent.putExtra("relatedurl", intentUriPath);
        context.sendBroadcast(intent);
    }

    @Override // com.tencent.tmassistantsdk.openSDK.BaseQQDownloaderOpenSDK
    public long addDownloadTaskFromAppDetail(TMQQDownloaderOpenSDKParam tMQQDownloaderOpenSDKParam, boolean z16, boolean z17) {
        if (this.mDownloadParams != null && tMQQDownloaderOpenSDKParam != null) {
            this.mDownloadParams.put(UUID.randomUUID().toString(), tMQQDownloaderOpenSDKParam);
        }
        return super.buildAddDBData(tMQQDownloaderOpenSDKParam, z16, z17, tMQQDownloaderOpenSDKParam.actionFlag, null, 2);
    }

    @Override // com.tencent.tmassistantsdk.openSDK.BaseQQDownloaderOpenSDK, com.tencent.tmassistantsdk.openSDK.ITMQQDownloaderOpenSDK
    public long addDownloadTaskFromAuthorize(TMQQDownloaderOpenSDKParam tMQQDownloaderOpenSDKParam, String str) {
        if (this.mDownloadParams != null && tMQQDownloaderOpenSDKParam != null) {
            this.mDownloadParams.put(UUID.randomUUID().toString(), tMQQDownloaderOpenSDKParam);
        }
        return super.buildAddDBData(tMQQDownloaderOpenSDKParam, true, true, tMQQDownloaderOpenSDKParam.actionFlag, str, 3);
    }

    @Override // com.tencent.tmassistantsdk.openSDK.BaseQQDownloaderOpenSDK, com.tencent.tmassistantsdk.openSDK.ITMQQDownloaderOpenSDK
    public long addDownloadTaskFromTaskList(TMQQDownloaderOpenSDKParam tMQQDownloaderOpenSDKParam, boolean z16, boolean z17) {
        if (this.mDownloadParams != null && tMQQDownloaderOpenSDKParam != null) {
            this.mDownloadParams.put(UUID.randomUUID().toString(), tMQQDownloaderOpenSDKParam);
        }
        return super.buildAddDBData(tMQQDownloaderOpenSDKParam, z16, z17, tMQQDownloaderOpenSDKParam.actionFlag, null, 1);
    }

    public int checkQQDownloaderInstalled(int i16) throws Exception {
        Context context = this.mContext;
        if (context == null) {
            throw new Exception("you must initial openSDK,by calling initQQDownloaderOpenSDK method!");
        }
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            try {
                if (packageManager.getPackageInfo("com.tencent.android.qqdownloader", 0) == null) {
                    return 1;
                }
                return (this.sdkAPILevel <= GlobalUtil.getInstance().getQQDownloaderAPILevel() && i16 <= GlobalUtil.getInstance().getQQDownloaderVersionCode()) ? 0 : 2;
            } catch (PackageManager.NameNotFoundException e16) {
                m2.n(TAG, e16, "", new Object[0]);
            }
        }
        return 1;
    }

    @Override // com.tencent.tmassistantsdk.openSDK.BaseQQDownloaderOpenSDK, com.tencent.tmassistantsdk.openSDK.ITMQQDownloaderOpenSDK
    public void destroyQQDownloaderOpenSDK() {
        NetworkMonitorReceiver.getInstance().unregisterReceiver();
        GetSettingEngine.getInstance().cancleRequest();
        LogReportManager.getInstance().cancleReport();
        LogReportManager.getInstance().destory();
        if (this.mContext != null) {
            DownloadStateChangedReceiver.getInstance().unRegisteReceiver(this.mContext);
            DownloadStateChangedReceiver.getInstance().removeDownloadStateChangedListener(this);
        }
        GlobalUtil.getInstance().destroy();
        this.mContext = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r6v4, types: [com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadTaskInfo] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // com.tencent.tmassistantsdk.openSDK.BaseQQDownloaderOpenSDK, com.tencent.tmassistantsdk.openSDK.ITMQQDownloaderOpenSDK
    public TMAssistantDownloadTaskInfo getDownloadTaskState(TMQQDownloaderOpenSDKParam tMQQDownloaderOpenSDKParam) throws Exception {
        TMAssistantDownloadTaskInfo tMAssistantDownloadTaskInfo;
        Context context = this.mContext;
        if (context == null) {
            throw new Exception("Context shouldn't be null !");
        }
        if (tMQQDownloaderOpenSDKParam == null) {
            throw new Exception("QQDownloaderParam param cann't is null!");
        }
        ContentResolver contentResolver = context.getContentResolver();
        ?? r66 = 0;
        r66 = 0;
        r66 = 0;
        Cursor cursor = null;
        try {
            try {
                boolean z16 = true;
                Cursor cursorQuery = contentResolver.query(CONTENT_URI, null, "packageName=? and versionCode=? and channelId=?", new String[]{tMQQDownloaderOpenSDKParam.taskPackageName, String.valueOf(tMQQDownloaderOpenSDKParam.taskVersion), tMQQDownloaderOpenSDKParam.channelId}, null);
                try {
                    try {
                        TMLog.d(TAG, "getDownloadTaskState from qqdownloader , taskPackageName = " + tMQQDownloaderOpenSDKParam.taskPackageName + ", taskVersion=" + String.valueOf(tMQQDownloaderOpenSDKParam.taskVersion) + ", channelId=" + tMQQDownloaderOpenSDKParam.channelId);
                        if (cursorQuery != null && cursorQuery.moveToFirst()) {
                            TMLog.i(TAG, "relate to qqdownloader , packageName = " + tMQQDownloaderOpenSDKParam.taskPackageName);
                            long j16 = cursorQuery.getLong(cursorQuery.getColumnIndex(AssistantStore.DownloadInfos.DownloadInfoColumns.APKID));
                            String str = GlobalUtil.String2List(cursorQuery.getString(cursorQuery.getColumnIndex(AssistantStore.DownloadInfos.DownloadInfoColumns.APPURLS))).get(0);
                            String string = cursorQuery.getString(cursorQuery.getColumnIndex(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH));
                            long j17 = cursorQuery.getLong(cursorQuery.getColumnIndex(AssistantStore.DownloadInfos.DownloadInfoColumns.RECEIVEDLENGTH));
                            long j18 = cursorQuery.getLong(cursorQuery.getColumnIndex(AssistantStore.DownloadInfos.DownloadInfoColumns.TOTALLENGTH));
                            int iAssistantState2SDKState = GlobalUtil.assistantState2SDKState(cursorQuery.getInt(cursorQuery.getColumnIndex("state")));
                            TMLog.i(TAG, "getDownloadTaskState state = " + iAssistantState2SDKState);
                            if (4 == iAssistantState2SDKState && !isFileExist(string)) {
                                cursorQuery.close();
                                return null;
                            }
                            tMAssistantDownloadTaskInfo = new TMAssistantDownloadTaskInfo(str, string, iAssistantState2SDKState, j17, j18, "application/vnd.android.package-archive");
                            if (iAssistantState2SDKState == 5 || iAssistantState2SDKState == 4 || iAssistantState2SDKState == 3) {
                                try {
                                    DownloadChunkLogInfo downloadChunkLogInfoCreateNewChunkLogInfo = DownloadReportManager.getInstance().createNewChunkLogInfo((byte) 1);
                                    downloadChunkLogInfoCreateNewChunkLogInfo.via = tMQQDownloaderOpenSDKParam.via;
                                    downloadChunkLogInfoCreateNewChunkLogInfo.appId = String.valueOf(j16);
                                    downloadChunkLogInfoCreateNewChunkLogInfo.resultState = iAssistantState2SDKState;
                                    downloadChunkLogInfoCreateNewChunkLogInfo.requestUrl = str;
                                    DownloadReportManager.getInstance().addLogData(downloadChunkLogInfoCreateNewChunkLogInfo);
                                } catch (Exception e16) {
                                    e = e16;
                                    cursor = cursorQuery;
                                    m2.n(TAG, e, "", new Object[0]);
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    r66 = tMAssistantDownloadTaskInfo;
                                    return r66;
                                }
                            }
                            Map<String, TMQQDownloaderOpenSDKParam> map = this.mDownloadParams;
                            if (map != null) {
                                Iterator<Map.Entry<String, TMQQDownloaderOpenSDKParam>> it = map.entrySet().iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z16 = false;
                                        break;
                                    }
                                    TMQQDownloaderOpenSDKParam value = it.next().getValue();
                                    if (value != null && value.taskPackageName.equals(tMQQDownloaderOpenSDKParam.taskPackageName) && value.taskVersion == tMQQDownloaderOpenSDKParam.taskVersion) {
                                        break;
                                    }
                                }
                                if (!z16) {
                                    TMLog.i(TAG, "relate to qqdownloader , packageName = " + tMQQDownloaderOpenSDKParam.taskPackageName);
                                    String string2 = UUID.randomUUID().toString();
                                    tMQQDownloaderOpenSDKParam.taskApkId = String.valueOf(j16);
                                    this.mDownloadParams.put(string2, tMQQDownloaderOpenSDKParam);
                                    relateToQQDownloader(this.mContext, tMQQDownloaderOpenSDKParam, string2);
                                }
                            }
                            r66 = tMAssistantDownloadTaskInfo;
                        }
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    } catch (Exception e17) {
                        e = e17;
                        tMAssistantDownloadTaskInfo = null;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    r66 = cursorQuery;
                    if (r66 != 0) {
                        r66.close();
                    }
                    throw th;
                }
            } catch (Exception e18) {
                e = e18;
                tMAssistantDownloadTaskInfo = null;
            }
            return r66;
        } catch (Throwable th7) {
            th = th7;
        }
    }

    @Override // com.tencent.tmassistantsdk.openSDK.BaseQQDownloaderOpenSDK, com.tencent.tmassistantsdk.openSDK.ITMQQDownloaderOpenSDK
    public void initQQDownloaderOpenSDK(Context context) {
        this.mContext = context;
        this.hostPackageName = context.getPackageName();
        this.hostVersionCode = GlobalUtil.getAppVersionCode(this.mContext);
        GlobalUtil.getInstance().setContext(this.mContext);
        this.sdkAPILevel = 1;
        DownloadStateChangedReceiver.getInstance().registeReceiver(this.mContext);
        DownloadStateChangedReceiver.getInstance().addDownloadStateChangedListener(this);
        NetworkMonitorReceiver.getInstance().registerReceiver();
        GetSettingEngine.getInstance().sendRequest();
        LogReportManager.getInstance().reportLog();
    }

    @Override // com.tencent.tmassistantsdk.openSDK.IDownloadStateChangedListener
    public void onDownloadStateChanged(TMQQDownloaderStateChangeParam tMQQDownloaderStateChangeParam) {
        TMQQDownloaderOpenSDKParam tMQQDownloaderOpenSDKParam = tMQQDownloaderStateChangeParam.param;
        int iAssistantState2SDKState = GlobalUtil.assistantState2SDKState(tMQQDownloaderStateChangeParam.state);
        int iAssistantErrorCode2SDKErrorCode = GlobalUtil.assistantErrorCode2SDKErrorCode(tMQQDownloaderStateChangeParam.errorCode);
        String str = tMQQDownloaderStateChangeParam.errorMsg;
        String str2 = tMQQDownloaderStateChangeParam.taskId;
        TMLog.i(TAG, "onDownloadStateChanged state = " + iAssistantState2SDKState);
        TMQQDownloaderOpenSDKParam tMQQDownloaderOpenSDKParam2 = (str2 == null || str2.trim().length() <= 0) ? null : this.mDownloadParams.get(str2);
        if (tMQQDownloaderOpenSDKParam2 != null) {
            onStateChanged(tMQQDownloaderOpenSDKParam2, iAssistantState2SDKState, iAssistantErrorCode2SDKErrorCode, str);
        } else {
            TMLog.i(TAG, "onDownloadStateChanged storeParam = null");
        }
        if (6 == iAssistantState2SDKState) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, TMQQDownloaderOpenSDKParam> entry : this.mDownloadParams.entrySet()) {
                TMQQDownloaderOpenSDKParam value = entry.getValue();
                String key = entry.getKey();
                if (value != null && !TextUtils.isEmpty(tMQQDownloaderOpenSDKParam.taskPackageName) && value.taskPackageName.equals(tMQQDownloaderOpenSDKParam.taskPackageName) && value.taskVersion == tMQQDownloaderOpenSDKParam.taskVersion) {
                    arrayList.add(key);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.mDownloadParams.remove((String) it.next());
            }
        }
    }

    public void startQQDownloader(Context context) {
        if (context != null) {
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage("com.tencent.android.qqdownloader");
            if (context instanceof Application) {
                launchIntentForPackage.addFlags(268435456);
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(launchIntentForPackage);
            Collections.reverse(arrayList);
            a.d(context, arrayList.toArray(), "com/tencent/tmassistantsdk/openSDK/TMQQDownloaderOpenSDK", "startQQDownloader", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            a.f(context, "com/tencent/tmassistantsdk/openSDK/TMQQDownloaderOpenSDK", "startQQDownloader", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }

    public void startToAppDetail(Context context, TMQQDownloaderOpenSDKParam tMQQDownloaderOpenSDKParam, boolean z16, boolean z17) throws Exception {
        if (context == null) {
            throw new Exception("you must input an application or activity context!");
        }
        String string = UUID.randomUUID().toString();
        Map<String, TMQQDownloaderOpenSDKParam> map = this.mDownloadParams;
        if (map != null) {
            map.put(string, tMQQDownloaderOpenSDKParam);
        }
        if (z16) {
            DownloadChunkLogInfo downloadChunkLogInfoCreateNewChunkLogInfo = DownloadReportManager.getInstance().createNewChunkLogInfo((byte) 1);
            downloadChunkLogInfoCreateNewChunkLogInfo.via = tMQQDownloaderOpenSDKParam.via;
            downloadChunkLogInfoCreateNewChunkLogInfo.UUID = string;
            downloadChunkLogInfoCreateNewChunkLogInfo.appId = tMQQDownloaderOpenSDKParam.taskAppId;
            downloadChunkLogInfoCreateNewChunkLogInfo.resultState = 1;
            DownloadReportManager.getInstance().addLogData(downloadChunkLogInfoCreateNewChunkLogInfo);
        }
        Map<String, String> mapParams = super.formatMapParams(tMQQDownloaderOpenSDKParam, z16, z17);
        mapParams.put("taskid", string);
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(super.formatIntentUriPath(2, mapParams)));
        if (context instanceof Application) {
            intent.addFlags(268435456);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        a.d(context, arrayList.toArray(), "com/tencent/tmassistantsdk/openSDK/TMQQDownloaderOpenSDK", "startToAppDetail", "(Landroid/content/Context;Lcom/tencent/tmassistantsdk/openSDK/TMQQDownloaderOpenSDKParam;ZZ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        a.f(context, "com/tencent/tmassistantsdk/openSDK/TMQQDownloaderOpenSDK", "startToAppDetail", "(Landroid/content/Context;Lcom/tencent/tmassistantsdk/openSDK/TMQQDownloaderOpenSDKParam;ZZ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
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
        Map<String, TMQQDownloaderOpenSDKParam> map = this.mDownloadParams;
        if (map != null) {
            map.put(string, tMQQDownloaderOpenSDKParam);
        }
        DownloadChunkLogInfo downloadChunkLogInfoCreateNewChunkLogInfo = DownloadReportManager.getInstance().createNewChunkLogInfo((byte) 1);
        downloadChunkLogInfoCreateNewChunkLogInfo.via = tMQQDownloaderOpenSDKParam.via;
        downloadChunkLogInfoCreateNewChunkLogInfo.UUID = string;
        downloadChunkLogInfoCreateNewChunkLogInfo.appId = tMQQDownloaderOpenSDKParam.taskAppId;
        downloadChunkLogInfoCreateNewChunkLogInfo.resultState = 1;
        DownloadReportManager.getInstance().addLogData(downloadChunkLogInfoCreateNewChunkLogInfo);
        Map<String, String> mapParams = super.formatMapParams(tMQQDownloaderOpenSDKParam, true, true);
        mapParams.put("verifytype", str);
        mapParams.put("taskid", string);
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(super.formatIntentUriPath(3, mapParams)));
        if (context instanceof Application) {
            intent.addFlags(268435456);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        a.d(context, arrayList.toArray(), "com/tencent/tmassistantsdk/openSDK/TMQQDownloaderOpenSDK", "startToAuthorized", "(Landroid/content/Context;Lcom/tencent/tmassistantsdk/openSDK/TMQQDownloaderOpenSDKParam;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        a.f(context, "com/tencent/tmassistantsdk/openSDK/TMQQDownloaderOpenSDK", "startToAuthorized", "(Landroid/content/Context;Lcom/tencent/tmassistantsdk/openSDK/TMQQDownloaderOpenSDKParam;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // com.tencent.tmassistantsdk.openSDK.ITMQQDownloaderOpenSDK
    public void startToDownloadTaskList(Context context, TMQQDownloaderOpenSDKParam tMQQDownloaderOpenSDKParam, boolean z16, boolean z17) throws Exception {
        if (context == null) {
            throw new Exception("you must input an application or activity context!");
        }
        if (tMQQDownloaderOpenSDKParam == null) {
            return;
        }
        String string = UUID.randomUUID().toString();
        Map<String, TMQQDownloaderOpenSDKParam> map = this.mDownloadParams;
        if (map != null) {
            map.put(string, tMQQDownloaderOpenSDKParam);
        }
        if (z16) {
            DownloadChunkLogInfo downloadChunkLogInfoCreateNewChunkLogInfo = DownloadReportManager.getInstance().createNewChunkLogInfo((byte) 1);
            downloadChunkLogInfoCreateNewChunkLogInfo.UUID = string;
            downloadChunkLogInfoCreateNewChunkLogInfo.requestUrl = "";
            downloadChunkLogInfoCreateNewChunkLogInfo.via = tMQQDownloaderOpenSDKParam.via;
            downloadChunkLogInfoCreateNewChunkLogInfo.appId = tMQQDownloaderOpenSDKParam.taskAppId;
            DownloadReportManager.getInstance().addLogData(downloadChunkLogInfoCreateNewChunkLogInfo);
        }
        Map<String, String> mapParams = super.formatMapParams(tMQQDownloaderOpenSDKParam, z16, z17);
        mapParams.put("taskid", string);
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(super.formatIntentUriPath(1, mapParams)));
        if (context instanceof Application) {
            intent.addFlags(268435456);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        a.d(context, arrayList.toArray(), "com/tencent/tmassistantsdk/openSDK/TMQQDownloaderOpenSDK", "startToDownloadTaskList", "(Landroid/content/Context;Lcom/tencent/tmassistantsdk/openSDK/TMQQDownloaderOpenSDKParam;ZZ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        a.f(context, "com/tencent/tmassistantsdk/openSDK/TMQQDownloaderOpenSDK", "startToDownloadTaskList", "(Landroid/content/Context;Lcom/tencent/tmassistantsdk/openSDK/TMQQDownloaderOpenSDKParam;ZZ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // com.tencent.tmassistantsdk.openSDK.BaseQQDownloaderOpenSDK
    public void startToWebView(Context context, String str) throws Exception {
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
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(intentUriPath));
        if (context instanceof Application) {
            intent.addFlags(268435456);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        a.d(context, arrayList.toArray(), "com/tencent/tmassistantsdk/openSDK/TMQQDownloaderOpenSDK", "startToWebView", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        a.f(context, "com/tencent/tmassistantsdk/openSDK/TMQQDownloaderOpenSDK", "startToWebView", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public long addDownloadTaskFromAuthorize(String str) {
        String encryptUrl = super.formatEncryptUrl(str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        return this.sdkChannel.AddDataItem(this.hostPackageName, this.hostVersionCode, "", 0, encryptUrl, jCurrentTimeMillis, jCurrentTimeMillis + 300000, 0, null);
    }

    public void startToAuthorized(Context context, String str) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(formatEncryptUrl(str)));
        if (context instanceof Application) {
            intent.addFlags(268435456);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        a.d(context, arrayList.toArray(), "com/tencent/tmassistantsdk/openSDK/TMQQDownloaderOpenSDK", "startToAuthorized", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        a.f(context, "com/tencent/tmassistantsdk/openSDK/TMQQDownloaderOpenSDK", "startToAuthorized", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
