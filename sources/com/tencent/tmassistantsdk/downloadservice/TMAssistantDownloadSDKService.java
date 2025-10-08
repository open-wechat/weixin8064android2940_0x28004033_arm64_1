package com.tencent.tmassistantsdk.downloadservice;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Process;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.os.SystemClock;
import com.tencent.mm.plugin.appbrand.jsapi.appdownload.h1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.aidl.ITMAssistantDownloadSDKServiceCallback;
import com.tencent.tmassistantsdk.aidl.ITMAssistantDownloadSDKServiceInterface;
import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadTaskInfo;
import com.tencent.tmassistantsdk.downloadservice.taskmanager.IServiceDownloadTaskManagerListener;
import com.tencent.tmassistantsdk.downloadservice.taskmanager.ServiceDownloadTaskManager;
import com.tencent.tmassistantsdk.logreport.GetSettingEngine;
import com.tencent.tmassistantsdk.logreport.LogReportManager;
import com.tencent.tmassistantsdk.storage.DBManager;
import com.tencent.tmassistantsdk.util.GlobalUtil;
import com.tencent.tmassistantsdk.util.TMLog;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import je0.c;

/* loaded from: classes11.dex */
public class TMAssistantDownloadSDKService extends Service implements IServiceDownloadTaskManagerListener {
    protected static final String TAG = "TMAssistantDownloadSDKService";
    private byte _hellAccFlag_;
    protected final TMAssistantDownloadSDKServiceImpl downloadSDKServiceImpl = new TMAssistantDownloadSDKServiceImpl();
    protected final RemoteCallbackList<ITMAssistantDownloadSDKServiceCallback> mCallbacks = new RemoteCallbackList<>();
    protected final HashMap<ITMAssistantDownloadSDKServiceCallback, String> mCallbackHashMap = new HashMap<>();
    ServiceDownloadTaskManager mServiceDownloadTaskManager = null;

    public class TMAssistantDownloadSDKServiceImpl extends ITMAssistantDownloadSDKServiceInterface.Stub {
        public TMAssistantDownloadSDKServiceImpl() {
        }

        @Override // com.tencent.tmassistantsdk.aidl.ITMAssistantDownloadSDKServiceInterface
        public void cancelDownloadTask(String str, String str2) {
            ServiceDownloadTaskManager serviceDownloadTaskManager = TMAssistantDownloadSDKService.this.mServiceDownloadTaskManager;
            if (serviceDownloadTaskManager != null) {
                serviceDownloadTaskManager.cancelDownload(str, str2);
            }
        }

        @Override // com.tencent.tmassistantsdk.aidl.ITMAssistantDownloadSDKServiceInterface
        public TMAssistantDownloadTaskInfo getDownloadTaskInfo(String str, String str2) {
            TMLog.i(TMAssistantDownloadSDKService.TAG, "getDownloadTaskInfo");
            ServiceDownloadTaskManager serviceDownloadTaskManager = TMAssistantDownloadSDKService.this.mServiceDownloadTaskManager;
            if (serviceDownloadTaskManager != null) {
                return serviceDownloadTaskManager.getDownloadTaskInfo(str, str2);
            }
            return null;
        }

        @Override // com.tencent.tmassistantsdk.aidl.ITMAssistantDownloadSDKServiceInterface
        public int getServiceVersion() {
            return 1;
        }

        @Override // com.tencent.tmassistantsdk.aidl.ITMAssistantDownloadSDKServiceInterface
        public boolean isAllDownloadFinished() {
            return ApkDownloadManager.getInstance().isAllDownloadFinished().booleanValue();
        }

        @Override // com.tencent.tmassistantsdk.aidl.ITMAssistantDownloadSDKServiceInterface
        public void pauseDownloadTask(String str, String str2) {
            TMLog.i(TMAssistantDownloadSDKService.TAG, h1.NAME);
            try {
                ServiceDownloadTaskManager serviceDownloadTaskManager = TMAssistantDownloadSDKService.this.mServiceDownloadTaskManager;
                if (serviceDownloadTaskManager != null) {
                    serviceDownloadTaskManager.pauseDownload(str, str2);
                }
            } catch (Exception e16) {
                m2.n(TMAssistantDownloadSDKService.TAG, e16, "", new Object[0]);
            }
            TMLog.i(TMAssistantDownloadSDKService.TAG, "pauseDownloadTask end");
        }

        @Override // com.tencent.tmassistantsdk.aidl.ITMAssistantDownloadSDKServiceInterface
        public void registerDownloadTaskCallback(String str, ITMAssistantDownloadSDKServiceCallback iTMAssistantDownloadSDKServiceCallback) {
            TMLog.i(TMAssistantDownloadSDKService.TAG, "registerDownloadTaskCallback,clientKey:" + str);
            if (str == null || iTMAssistantDownloadSDKServiceCallback == null) {
                return;
            }
            TMAssistantDownloadSDKService.this.mCallbacks.register(iTMAssistantDownloadSDKServiceCallback);
            synchronized (this) {
                TMAssistantDownloadSDKService.this.mCallbackHashMap.put(iTMAssistantDownloadSDKServiceCallback, str);
            }
        }

        @Override // com.tencent.tmassistantsdk.aidl.ITMAssistantDownloadSDKServiceInterface
        public void setServiceSetingIsDownloadWifiOnly(boolean z16) {
            DownloadSetting.getInstance().setIsDownloadWifiOnly(z16);
        }

        @Override // com.tencent.tmassistantsdk.aidl.ITMAssistantDownloadSDKServiceInterface
        public void setServiceSetingIsTaskAutoResume(boolean z16) {
            DownloadSetting.getInstance().setIsTaskAutoResume(z16);
        }

        @Override // com.tencent.tmassistantsdk.aidl.ITMAssistantDownloadSDKServiceInterface
        public void setServiceSetingMaxTaskNum(int i16) {
            DownloadSetting.getInstance().setMaxTaskNum(i16);
        }

        @Override // com.tencent.tmassistantsdk.aidl.ITMAssistantDownloadSDKServiceInterface
        public int startDownloadTask(String str, String str2, String str3, long j16, int i16, String str4, String str5, Map map) {
            TMLog.i(TMAssistantDownloadSDKService.TAG, "startDownloadTask\uff0cclientkey:" + str + ",url:" + str2 + ",manager:" + TMAssistantDownloadSDKService.this.mServiceDownloadTaskManager + ",fileName:" + str5);
            if (TMAssistantDownloadSDKService.this.mServiceDownloadTaskManager == null) {
                return 3;
            }
            DBManager.getInstance().saveClientInfo(str, str2);
            return TMAssistantDownloadSDKService.this.mServiceDownloadTaskManager.startDownload(str, str2, str3, j16, i16, str4, str5, map);
        }

        @Override // com.tencent.tmassistantsdk.aidl.ITMAssistantDownloadSDKServiceInterface
        public void unregisterDownloadTaskCallback(String str, ITMAssistantDownloadSDKServiceCallback iTMAssistantDownloadSDKServiceCallback) {
            TMLog.i(TMAssistantDownloadSDKService.TAG, "unregisterDownloadTaskCallback,clientKey:" + str);
            if (str == null || iTMAssistantDownloadSDKServiceCallback == null) {
                return;
            }
            TMAssistantDownloadSDKService.this.mCallbacks.unregister(iTMAssistantDownloadSDKServiceCallback);
            synchronized (this) {
                TMAssistantDownloadSDKService.this.mCallbackHashMap.remove(iTMAssistantDownloadSDKServiceCallback);
            }
        }
    }

    @Override // com.tencent.tmassistantsdk.downloadservice.taskmanager.IServiceDownloadTaskManagerListener
    public void OnDownloadProgressChanged(String str, String str2, long j16, long j17) {
        ITMAssistantDownloadSDKServiceCallback iTMAssistantDownloadSDKServiceCallback;
        String str3;
        try {
            int iBeginBroadcast = this.mCallbacks.beginBroadcast();
            for (int i16 = 0; i16 < iBeginBroadcast; i16++) {
                try {
                    iTMAssistantDownloadSDKServiceCallback = (ITMAssistantDownloadSDKServiceCallback) this.mCallbacks.getBroadcastItem(i16);
                    str3 = this.mCallbackHashMap.get(iTMAssistantDownloadSDKServiceCallback);
                } catch (RemoteException unused) {
                }
                if (str3 != null && str3.equals(str)) {
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append("OnDownloadProgressChanged,clientKey:");
                    sb6.append(str);
                    sb6.append(",receivedLen:");
                    try {
                        sb6.append(j16);
                        sb6.append(",url:");
                        try {
                            sb6.append(str2);
                            TMLog.i(TAG, sb6.toString());
                            iTMAssistantDownloadSDKServiceCallback.OnDownloadSDKServiceTaskProgressChanged(str, str2, j16, j17);
                            break;
                        } catch (RemoteException unused2) {
                            continue;
                        }
                    } catch (RemoteException unused3) {
                    }
                }
            }
            this.mCallbacks.finishBroadcast();
        } catch (Throwable unused4) {
        }
    }

    @Override // com.tencent.tmassistantsdk.downloadservice.taskmanager.IServiceDownloadTaskManagerListener
    public void OnDownloadStateChanged(String str, String str2, int i16, int i17, String str3, boolean z16, boolean z17) {
        ITMAssistantDownloadSDKServiceCallback iTMAssistantDownloadSDKServiceCallback;
        String str4;
        try {
            int iBeginBroadcast = this.mCallbacks.beginBroadcast();
            for (int i18 = 0; i18 < iBeginBroadcast; i18++) {
                try {
                    iTMAssistantDownloadSDKServiceCallback = (ITMAssistantDownloadSDKServiceCallback) this.mCallbacks.getBroadcastItem(i18);
                    str4 = this.mCallbackHashMap.get(iTMAssistantDownloadSDKServiceCallback);
                } catch (RemoteException unused) {
                }
                if (str4 != null && str4.equals(str)) {
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append("OnDownloadStateChanged,clientKey:");
                    sb6.append(str);
                    sb6.append(",state:");
                    try {
                        sb6.append(i16);
                        sb6.append(",url:");
                        try {
                            sb6.append(str2);
                            TMLog.i(TAG, sb6.toString());
                            iTMAssistantDownloadSDKServiceCallback.OnDownloadSDKServiceTaskStateChanged(str, str2, i16, i17, str3, z16, z17);
                            break;
                        } catch (RemoteException unused2) {
                            continue;
                        }
                    } catch (RemoteException unused3) {
                    }
                }
            }
            this.mCallbacks.finishBroadcast();
        } catch (Throwable unused4) {
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        TMLog.i(TAG, "onBind ,intent:" + intent);
        return this.downloadSDKServiceImpl;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        GlobalUtil.getInstance().setContext(this);
        NetworkMonitorReceiver.getInstance().registerReceiver();
        ServiceDownloadTaskManager serviceDownloadTaskManager = new ServiceDownloadTaskManager(DBManager.getInstance().queryWaitingAndDownloadingTaskList());
        this.mServiceDownloadTaskManager = serviceDownloadTaskManager;
        serviceDownloadTaskManager.setListener(this);
        this.mServiceDownloadTaskManager.registerApkDownloadManagerListener();
        ApkDownloadManager.getInstance().init();
        TMLog.i(TAG, "onCreate");
    }

    @Override // android.app.Service
    public void onDestroy() {
        TMLog.i(TAG, "onDestroy");
        super.onDestroy();
        ApkDownloadManager.getInstance().uninit();
        GetSettingEngine.getInstance().cancleRequest();
        LogReportManager.getInstance().cancleReport();
        LogReportManager.getInstance().destory();
        this.mServiceDownloadTaskManager.unRegisterApkDownloadManagerListener();
        this.mServiceDownloadTaskManager.setListener(null);
        this.mServiceDownloadTaskManager = null;
        NetworkMonitorReceiver.getInstance().unregisterReceiver();
        GlobalUtil.getInstance().destroy();
        SystemClock.sleep(300L);
        int iMyPid = Process.myPid();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(iMyPid));
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/tmassistantsdk/downloadservice/TMAssistantDownloadSDKService", "onDestroy", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
        Process.killProcess(((Integer) arrayList.get(0)).intValue());
        a.f(obj, "com/tencent/tmassistantsdk/downloadservice/TMAssistantDownloadSDKService", "onDestroy", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        TMLog.i(TAG, "onUnbind ,intent:" + intent);
        return super.onUnbind(intent);
    }
}
