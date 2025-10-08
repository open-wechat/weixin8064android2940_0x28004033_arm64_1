package com.tencent.thumbplayer.api;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.thumbplayer.adapter.player.thumbplayer.TPDrmCapability;
import com.tencent.thumbplayer.adapter.strategy.utils.TPNativeKeyMapUtil;
import com.tencent.thumbplayer.common.report.TPBeaconReportWrapper;
import com.tencent.thumbplayer.common.report.TPDeviceCapabilityReportManager;
import com.tencent.thumbplayer.config.TPPlayerConfig;
import com.tencent.thumbplayer.core.common.ITPNativeLibraryExternalLoader;
import com.tencent.thumbplayer.core.common.ITPNativeLogCallback;
import com.tencent.thumbplayer.core.common.TPNativeLibraryLoader;
import com.tencent.thumbplayer.core.common.TPNativeLog;
import com.tencent.thumbplayer.core.common.TPSystemInfo;
import com.tencent.thumbplayer.core.common.TPThumbplayerCapabilityHelper;
import com.tencent.thumbplayer.core.downloadproxy.api.ITPDLProxyNativeLibLoader;
import com.tencent.thumbplayer.core.downloadproxy.api.ITPDownloadProxy;
import com.tencent.thumbplayer.core.downloadproxy.api.ITPProxyAdapter;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyHelper;
import com.tencent.thumbplayer.datatransport.ITPProxyManagerAdapter;
import com.tencent.thumbplayer.datatransport.TPProxyGlobalManager;
import com.tencent.thumbplayer.datatransport.config.TPProxyConfig;
import com.tencent.thumbplayer.utils.TPCommonUtils;
import com.tencent.thumbplayer.utils.TPElapsedTimeStatistics;
import com.tencent.thumbplayer.utils.TPGlobalEventNofication;
import com.tencent.thumbplayer.utils.TPLogUtil;
import com.tencent.thumbplayer.utils.TPNetworkChangeMonitor;
import com.tencent.thumbplayer.utils.TPProcessLifeCycleEventPublisher;
import com.tencent.thumbplayer.utils.TPThreadPool;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* loaded from: classes14.dex */
public class TPPlayerMgr {
    public static final String BEACON_LOG_HOST_KEY = "beacon_log_host";
    public static final String BEACON_POLICY_HOST_KEY = "beacon_policy_host";
    public static final int EVENT_ID_APP_ENTER_BACKGROUND = 100001;
    public static final int EVENT_ID_APP_ENTER_FOREGROUND = 100002;
    public static final int INVALID_CELLULAR_FLOW = -1;
    public static final int INVALID_SUGGEST_BITRATE = -1;
    public static final String PLYAER_HOST_KEY = "player_host_config";
    public static final String PROPERTY_AB_USER_ID = "PROPERTY_AbUserId";
    public static final String PROPERTY_ENABLE_DATA_REPORT = "PROPERTY_EnableDataReport";
    public static final String PROPERTY_ENABLE_NEW_REPORT = "PROPERTY_EnableNewReport";
    public static final String PROPERTY_ENABLE_PLAYER_REPORT = "PROPERTY_EnablePlayerReport";
    public static final String PROPERTY_MEDIA_DRM_REUSE = "PROPERTY_MediaDrmReuse";
    public static final String PROPERTY_PROXY_MAX_USE_MEMORY_MB = "PROPERTY_ProxyMaxUseMemoryMB";
    public static final String PROPERTY_VIDEO_MEDIACODEC_CO_EXIST_MAX_CNT = "PROPERTY_VideoMediaCodecCoexistMaxCnt";
    public static final String PROPERTY_WIDEVINE_PROVISIONING_SERVER_URL = "PROPERTY_WidevineProvisioningServerUrl";
    public static final String PROXY_HOST_KEY = "httpproxy_config";
    private static final String TAG = "TPThumbPlayer[TPPlayerMgr.java]";
    public static final String TP_DOWNLOAD_PROXY_MODULE_NAME = "DownloadProxy";
    public static final String TP_PLAYERCORE_MODULE_NAME = "TPCore";
    private static Context mAppContext;
    private static final HashMap<String, ITPPropertyHandler<Boolean>> mBooleanPropertyNameToPropertyHandlerTables;
    private static final HashMap<String, ITPPropertyHandler<Integer>> mIntegerPropertyNameToPropertyHandlerTables;
    private static boolean mIsInit;
    private static final HashMap<String, ITPPropertyHandler<Long>> mLongPropertyNameToPropertyHandlerTables;
    private static final HashMap<String, ITPPropertyHandler<String>> mStringPropertyNameToPropertyHandlerTables;
    private static final HashMap<String, Boolean> mBoolPropertyNameToValueCache = new HashMap<>();
    private static final HashMap<String, Integer> mIntegerPropertyNameToValueCache = new HashMap<>();
    private static final HashMap<String, String> mStringPropertyNameToValueCache = new HashMap<>();
    private static final HashMap<String, Long> mLongPropertyNameToValueCache = new HashMap<>();

    /* renamed from: com.tencent.thumbplayer.api.TPPlayerMgr$1 */
    /* loaded from: classes11.dex */
    public class AnonymousClass1 implements ITPNativeLogCallback {
        @Override // com.tencent.thumbplayer.core.common.ITPNativeLogCallback
        public void onPrintLog(int i16, String str, String str2) {
            if (i16 == 0) {
                TPLogUtil.v(str, str2);
                return;
            }
            if (i16 == 1) {
                TPLogUtil.d(str, str2);
                return;
            }
            if (i16 == 2) {
                TPLogUtil.i(str, str2);
            } else if (i16 == 3) {
                TPLogUtil.w(str, str2);
            } else {
                if (i16 != 4) {
                    return;
                }
                TPLogUtil.e(str, str2);
            }
        }
    }

    /* renamed from: com.tencent.thumbplayer.api.TPPlayerMgr$10 */
    public class AnonymousClass10 implements ITPPropertyHandler<String> {
        @Override // com.tencent.thumbplayer.api.TPPlayerMgr.ITPPropertyHandler
        public String getPropertyValue() {
            return TPPlayerConfig.getAbUserId();
        }

        @Override // com.tencent.thumbplayer.api.TPPlayerMgr.ITPPropertyHandler
        public void setPropertyValue(String str) {
            TPPlayerConfig.setAbUserId(str);
        }
    }

    /* renamed from: com.tencent.thumbplayer.api.TPPlayerMgr$11 */
    public class AnonymousClass11 implements ITPPropertyHandler<String> {
        @Override // com.tencent.thumbplayer.api.TPPlayerMgr.ITPPropertyHandler
        public String getPropertyValue() {
            return TPPlayerConfig.getWidevineProvisioningServerUrl();
        }

        @Override // com.tencent.thumbplayer.api.TPPlayerMgr.ITPPropertyHandler
        public void setPropertyValue(String str) {
            TPPlayerConfig.setWidevineProvisioningServerUrl(str);
        }
    }

    /* renamed from: com.tencent.thumbplayer.api.TPPlayerMgr$12 */
    public class AnonymousClass12 implements ITPPropertyHandler<Integer> {
        @Override // com.tencent.thumbplayer.api.TPPlayerMgr.ITPPropertyHandler
        public Integer getPropertyValue() {
            return Integer.valueOf(TPPlayerConfig.getVideoMediaCodecCoexistMaxCnt());
        }

        @Override // com.tencent.thumbplayer.api.TPPlayerMgr.ITPPropertyHandler
        public void setPropertyValue(Integer num) {
            TPPlayerConfig.setVideoMediaCodecCoexistMaxCnt(num.intValue());
        }
    }

    /* renamed from: com.tencent.thumbplayer.api.TPPlayerMgr$13 */
    public class AnonymousClass13 implements ITPPropertyHandler<Long> {
        @Override // com.tencent.thumbplayer.api.TPPlayerMgr.ITPPropertyHandler
        public Long getPropertyValue() {
            return Long.valueOf(TPProxyConfig.getProxyConfig(TPProxyConfig.getDefaultServiceType()).maxUseMemoryMB);
        }

        @Override // com.tencent.thumbplayer.api.TPPlayerMgr.ITPPropertyHandler
        public void setPropertyValue(Long l16) {
            TPProxyConfig.setMaxUseMemoryMB(l16.longValue());
            TPProxyGlobalManager.getInstance().updateMaxUseMemoryMB(l16.longValue());
        }
    }

    /* renamed from: com.tencent.thumbplayer.api.TPPlayerMgr$2 */
    public class AnonymousClass2 implements Callable<Boolean> {
        @Override // java.util.concurrent.Callable
        public Boolean call() {
            TPPlayerMgr.initInAsyncThread();
            return Boolean.TRUE;
        }
    }

    /* renamed from: com.tencent.thumbplayer.api.TPPlayerMgr$3 */
    public class AnonymousClass3 implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            TPElapsedTimeStatistics tPElapsedTimeStatistics = new TPElapsedTimeStatistics();
            tPElapsedTimeStatistics.startPoint();
            TPNativeKeyMapUtil.init();
            TPLogUtil.i(TPPlayerMgr.TAG, "Init SDK, initAsyncWithoutWait  nativeKeyMap init, times: " + tPElapsedTimeStatistics.costTimeMsFromLastPoint());
            TPNetworkChangeMonitor.getInstance().init(TPPlayerMgr.mAppContext);
            TPProcessLifeCycleEventPublisher.init();
            new TPDeviceCapabilityReportManager().reportSync();
            TPPlayerMgr.setExternalProperties();
            TPLogUtil.i(TPPlayerMgr.TAG, "Init SDK, initAsyncWithoutWait all times: " + tPElapsedTimeStatistics.costTimeMsFromStartPoint());
        }
    }

    /* renamed from: com.tencent.thumbplayer.api.TPPlayerMgr$4 */
    public class AnonymousClass4 implements ITPNativeLibraryExternalLoader {
        public AnonymousClass4() {
        }

        @Override // com.tencent.thumbplayer.core.common.ITPNativeLibraryExternalLoader
        public boolean loadLib(String str, String str2) {
            ITPModuleLoader iTPModuleLoader = iTPModuleLoader;
            if (iTPModuleLoader == null) {
                return false;
            }
            try {
                iTPModuleLoader.loadLibrary(str, str2);
                return true;
            } catch (Throwable th6) {
                TPLogUtil.e(TPPlayerMgr.TAG, th6);
                return false;
            }
        }
    }

    /* renamed from: com.tencent.thumbplayer.api.TPPlayerMgr$5 */
    public class AnonymousClass5 implements ITPDLProxyNativeLibLoader {
        public AnonymousClass5() {
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPDLProxyNativeLibLoader
        public boolean loadLib(String str, String str2) {
            ITPModuleLoader iTPModuleLoader = iTPModuleLoader;
            if (iTPModuleLoader == null) {
                return false;
            }
            try {
                iTPModuleLoader.loadLibrary(str, str2);
                return true;
            } catch (Throwable th6) {
                TPLogUtil.e(TPPlayerMgr.TAG, th6);
                return false;
            }
        }
    }

    /* renamed from: com.tencent.thumbplayer.api.TPPlayerMgr$6 */
    public class AnonymousClass6 implements ITPPropertyHandler<Boolean> {
        @Override // com.tencent.thumbplayer.api.TPPlayerMgr.ITPPropertyHandler
        public Boolean getPropertyValue() {
            return Boolean.valueOf(TPPlayerConfig.getMediaDrmReuseEnable());
        }

        @Override // com.tencent.thumbplayer.api.TPPlayerMgr.ITPPropertyHandler
        public void setPropertyValue(Boolean bool) {
            TPPlayerConfig.setMediaDrmReuseEnable(bool.booleanValue());
        }
    }

    /* renamed from: com.tencent.thumbplayer.api.TPPlayerMgr$7 */
    public class AnonymousClass7 implements ITPPropertyHandler<Boolean> {
        @Override // com.tencent.thumbplayer.api.TPPlayerMgr.ITPPropertyHandler
        public Boolean getPropertyValue() {
            return Boolean.valueOf(TPPlayerConfig.isDataReportEnable());
        }

        @Override // com.tencent.thumbplayer.api.TPPlayerMgr.ITPPropertyHandler
        public void setPropertyValue(Boolean bool) {
            TPLogUtil.i(TPPlayerMgr.TAG, "set data report enable : " + bool);
            TPPlayerConfig.setDataReportEnable(bool.booleanValue());
            TPProxyGlobalManager.getInstance().updateDataReportEnable(bool.booleanValue());
        }
    }

    /* renamed from: com.tencent.thumbplayer.api.TPPlayerMgr$8 */
    public class AnonymousClass8 implements ITPPropertyHandler<Boolean> {
        @Override // com.tencent.thumbplayer.api.TPPlayerMgr.ITPPropertyHandler
        public Boolean getPropertyValue() {
            return Boolean.valueOf(TPPlayerConfig.isPlayerReportEnable());
        }

        @Override // com.tencent.thumbplayer.api.TPPlayerMgr.ITPPropertyHandler
        public void setPropertyValue(Boolean bool) {
            TPLogUtil.i(TPPlayerMgr.TAG, "set player report enable : " + bool);
            TPPlayerConfig.setPlayerReportEnable(bool.booleanValue());
        }
    }

    /* renamed from: com.tencent.thumbplayer.api.TPPlayerMgr$9 */
    public class AnonymousClass9 implements ITPPropertyHandler<Boolean> {
        @Override // com.tencent.thumbplayer.api.TPPlayerMgr.ITPPropertyHandler
        public Boolean getPropertyValue() {
            return Boolean.valueOf(TPPlayerConfig.getNewReportEnable());
        }

        @Override // com.tencent.thumbplayer.api.TPPlayerMgr.ITPPropertyHandler
        public void setPropertyValue(Boolean bool) {
            TPLogUtil.i(TPPlayerMgr.TAG, "set new report enable : " + bool);
            TPPlayerConfig.setNewReportEnable(bool.booleanValue());
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes11.dex */
    public @interface BooleanProperty {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes11.dex */
    public @interface EventId {
    }

    public interface ITPPropertyHandler<T> {
        T getPropertyValue();

        void setPropertyValue(T t16);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes11.dex */
    public @interface IntegerProperty {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes11.dex */
    public @interface LongProperty {
    }

    /* loaded from: classes11.dex */
    public interface OnLogListener {
        int d(String str, String str2);

        int e(String str, String str2);

        int i(String str, String str2);

        int v(String str, String str2);

        int w(String str, String str2);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes11.dex */
    public @interface StringProperty {
    }

    static {
        HashMap<String, ITPPropertyHandler<Boolean>> map = new HashMap<>();
        mBooleanPropertyNameToPropertyHandlerTables = map;
        map.put(PROPERTY_MEDIA_DRM_REUSE, new ITPPropertyHandler<Boolean>() { // from class: com.tencent.thumbplayer.api.TPPlayerMgr.6
            @Override // com.tencent.thumbplayer.api.TPPlayerMgr.ITPPropertyHandler
            public Boolean getPropertyValue() {
                return Boolean.valueOf(TPPlayerConfig.getMediaDrmReuseEnable());
            }

            @Override // com.tencent.thumbplayer.api.TPPlayerMgr.ITPPropertyHandler
            public void setPropertyValue(Boolean bool) {
                TPPlayerConfig.setMediaDrmReuseEnable(bool.booleanValue());
            }
        });
        map.put(PROPERTY_ENABLE_DATA_REPORT, new ITPPropertyHandler<Boolean>() { // from class: com.tencent.thumbplayer.api.TPPlayerMgr.7
            @Override // com.tencent.thumbplayer.api.TPPlayerMgr.ITPPropertyHandler
            public Boolean getPropertyValue() {
                return Boolean.valueOf(TPPlayerConfig.isDataReportEnable());
            }

            @Override // com.tencent.thumbplayer.api.TPPlayerMgr.ITPPropertyHandler
            public void setPropertyValue(Boolean bool) {
                TPLogUtil.i(TPPlayerMgr.TAG, "set data report enable : " + bool);
                TPPlayerConfig.setDataReportEnable(bool.booleanValue());
                TPProxyGlobalManager.getInstance().updateDataReportEnable(bool.booleanValue());
            }
        });
        map.put(PROPERTY_ENABLE_PLAYER_REPORT, new ITPPropertyHandler<Boolean>() { // from class: com.tencent.thumbplayer.api.TPPlayerMgr.8
            @Override // com.tencent.thumbplayer.api.TPPlayerMgr.ITPPropertyHandler
            public Boolean getPropertyValue() {
                return Boolean.valueOf(TPPlayerConfig.isPlayerReportEnable());
            }

            @Override // com.tencent.thumbplayer.api.TPPlayerMgr.ITPPropertyHandler
            public void setPropertyValue(Boolean bool) {
                TPLogUtil.i(TPPlayerMgr.TAG, "set player report enable : " + bool);
                TPPlayerConfig.setPlayerReportEnable(bool.booleanValue());
            }
        });
        map.put(PROPERTY_ENABLE_NEW_REPORT, new ITPPropertyHandler<Boolean>() { // from class: com.tencent.thumbplayer.api.TPPlayerMgr.9
            @Override // com.tencent.thumbplayer.api.TPPlayerMgr.ITPPropertyHandler
            public Boolean getPropertyValue() {
                return Boolean.valueOf(TPPlayerConfig.getNewReportEnable());
            }

            @Override // com.tencent.thumbplayer.api.TPPlayerMgr.ITPPropertyHandler
            public void setPropertyValue(Boolean bool) {
                TPLogUtil.i(TPPlayerMgr.TAG, "set new report enable : " + bool);
                TPPlayerConfig.setNewReportEnable(bool.booleanValue());
            }
        });
        HashMap<String, ITPPropertyHandler<String>> map2 = new HashMap<>();
        mStringPropertyNameToPropertyHandlerTables = map2;
        map2.put(PROPERTY_AB_USER_ID, new ITPPropertyHandler<String>() { // from class: com.tencent.thumbplayer.api.TPPlayerMgr.10
            @Override // com.tencent.thumbplayer.api.TPPlayerMgr.ITPPropertyHandler
            public String getPropertyValue() {
                return TPPlayerConfig.getAbUserId();
            }

            @Override // com.tencent.thumbplayer.api.TPPlayerMgr.ITPPropertyHandler
            public void setPropertyValue(String str) {
                TPPlayerConfig.setAbUserId(str);
            }
        });
        map2.put(PROPERTY_WIDEVINE_PROVISIONING_SERVER_URL, new ITPPropertyHandler<String>() { // from class: com.tencent.thumbplayer.api.TPPlayerMgr.11
            @Override // com.tencent.thumbplayer.api.TPPlayerMgr.ITPPropertyHandler
            public String getPropertyValue() {
                return TPPlayerConfig.getWidevineProvisioningServerUrl();
            }

            @Override // com.tencent.thumbplayer.api.TPPlayerMgr.ITPPropertyHandler
            public void setPropertyValue(String str) {
                TPPlayerConfig.setWidevineProvisioningServerUrl(str);
            }
        });
        HashMap<String, ITPPropertyHandler<Integer>> map3 = new HashMap<>();
        mIntegerPropertyNameToPropertyHandlerTables = map3;
        map3.put(PROPERTY_VIDEO_MEDIACODEC_CO_EXIST_MAX_CNT, new ITPPropertyHandler<Integer>() { // from class: com.tencent.thumbplayer.api.TPPlayerMgr.12
            @Override // com.tencent.thumbplayer.api.TPPlayerMgr.ITPPropertyHandler
            public Integer getPropertyValue() {
                return Integer.valueOf(TPPlayerConfig.getVideoMediaCodecCoexistMaxCnt());
            }

            @Override // com.tencent.thumbplayer.api.TPPlayerMgr.ITPPropertyHandler
            public void setPropertyValue(Integer num) {
                TPPlayerConfig.setVideoMediaCodecCoexistMaxCnt(num.intValue());
            }
        });
        HashMap<String, ITPPropertyHandler<Long>> map4 = new HashMap<>();
        mLongPropertyNameToPropertyHandlerTables = map4;
        map4.put(PROPERTY_PROXY_MAX_USE_MEMORY_MB, new ITPPropertyHandler<Long>() { // from class: com.tencent.thumbplayer.api.TPPlayerMgr.13
            @Override // com.tencent.thumbplayer.api.TPPlayerMgr.ITPPropertyHandler
            public Long getPropertyValue() {
                return Long.valueOf(TPProxyConfig.getProxyConfig(TPProxyConfig.getDefaultServiceType()).maxUseMemoryMB);
            }

            @Override // com.tencent.thumbplayer.api.TPPlayerMgr.ITPPropertyHandler
            public void setPropertyValue(Long l16) {
                TPProxyConfig.setMaxUseMemoryMB(l16.longValue());
                TPProxyGlobalManager.getInstance().updateMaxUseMemoryMB(l16.longValue());
            }
        });
    }

    private static void dumpStackTrace() {
        TPLogUtil.i(TAG, "Current stack trace: ");
        for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
            TPLogUtil.i(TAG, stackTraceElement.toString());
        }
    }

    public static Context getAppContext() {
        return mAppContext;
    }

    public static int getCellularDataCost() {
        ITPDownloadProxy downloadProxy;
        ITPProxyManagerAdapter playerProxy = TPProxyGlobalManager.getInstance().getPlayerProxy(TPPlayerConfig.getProxyServiceType());
        if (playerProxy == null || (downloadProxy = playerProxy.getDownloadProxy()) == null) {
            return -1;
        }
        return TPCommonUtils.optInt(downloadProxy.getNativeInfo(2), -1);
    }

    public static String getLibVersion(String str) {
        if (!mIsInit) {
            throw new IllegalStateException("player not initialized");
        }
        if (!TextUtils.isEmpty(str)) {
            if (str.equals("DownloadProxy")) {
                return TPDownloadProxyHelper.getNativeLibVersion();
            }
            if (str.equals(TP_PLAYERCORE_MODULE_NAME)) {
                return TPNativeLibraryLoader.getLibVersion();
            }
        }
        throw new IllegalArgumentException("libName:" + str);
    }

    public static int getOfflineRecordDurationMs(String str, String str2) {
        return TPDownloadProxyHelper.getRecordDuration(str, str2);
    }

    public static String getOfflineRecordVinfo(String str, String str2) {
        return TPDownloadProxyHelper.checkVideoStatus(str, str2);
    }

    public static synchronized boolean getPropertyBoolean(String str, boolean z16) {
        Boolean bool = mBoolPropertyNameToValueCache.get(str);
        if (bool != null) {
            z16 = bool.booleanValue();
        }
        return z16;
    }

    public static synchronized int getPropertyInteger(String str, int i16) {
        Integer num = mIntegerPropertyNameToValueCache.get(str);
        if (num != null) {
            i16 = num.intValue();
        }
        return i16;
    }

    public static synchronized long getPropertyLong(String str, long j16) {
        Long l16 = mLongPropertyNameToValueCache.get(str);
        if (l16 != null) {
            j16 = l16.longValue();
        }
        return j16;
    }

    public static synchronized String getPropertyString(String str, String str2) {
        String str3 = mStringPropertyNameToValueCache.get(str);
        if (str3 != null) {
            str2 = str3;
        }
        return str2;
    }

    public static int getSuggestedBitrate() {
        ITPDownloadProxy downloadProxy;
        ITPProxyManagerAdapter playerProxy = TPProxyGlobalManager.getInstance().getPlayerProxy(TPPlayerConfig.getProxyServiceType());
        if (playerProxy == null || (downloadProxy = playerProxy.getDownloadProxy()) == null) {
            return -1;
        }
        return TPCommonUtils.optInt(downloadProxy.getNativeInfo(0), -1);
    }

    public static String getThumbPlayerVersion() {
        return TPPlayerConfig.VERSION;
    }

    private static Future<Boolean> initAsyncWithWait() {
        return TPThreadPool.getInstance().obtainSingleThreadExecutor().submit(new Callable<Boolean>() { // from class: com.tencent.thumbplayer.api.TPPlayerMgr.2
            @Override // java.util.concurrent.Callable
            public Boolean call() {
                TPPlayerMgr.initInAsyncThread();
                return Boolean.TRUE;
            }
        });
    }

    private static void initAsyncWithoutWait() {
        TPThreadPool.getInstance().obtainThreadExecutor().execute(new Runnable() { // from class: com.tencent.thumbplayer.api.TPPlayerMgr.3
            @Override // java.lang.Runnable
            public void run() {
                TPElapsedTimeStatistics tPElapsedTimeStatistics = new TPElapsedTimeStatistics();
                tPElapsedTimeStatistics.startPoint();
                TPNativeKeyMapUtil.init();
                TPLogUtil.i(TPPlayerMgr.TAG, "Init SDK, initAsyncWithoutWait  nativeKeyMap init, times: " + tPElapsedTimeStatistics.costTimeMsFromLastPoint());
                TPNetworkChangeMonitor.getInstance().init(TPPlayerMgr.mAppContext);
                TPProcessLifeCycleEventPublisher.init();
                new TPDeviceCapabilityReportManager().reportSync();
                TPPlayerMgr.setExternalProperties();
                TPLogUtil.i(TPPlayerMgr.TAG, "Init SDK, initAsyncWithoutWait all times: " + tPElapsedTimeStatistics.costTimeMsFromStartPoint());
            }
        });
    }

    public static void initInAsyncThread() {
        TPElapsedTimeStatistics tPElapsedTimeStatistics = new TPElapsedTimeStatistics();
        tPElapsedTimeStatistics.startPoint();
        TPBeaconReportWrapper.init(mAppContext.getApplicationContext());
        TPLogUtil.i(TAG, "Init SDK, initAsyncWithWait  TPBeaconReportWrapper init, times: " + tPElapsedTimeStatistics.costTimeMsFromLastPointAndPoint());
        TPDrmCapability.init(mAppContext);
        TPLogUtil.i(TAG, "Init SDK, initAsyncWithWait  TPDrmCapability init, times: " + tPElapsedTimeStatistics.costTimeMsFromLastPointAndPoint());
        TPThumbplayerCapabilityHelper.init(mAppContext, true);
        TPLogUtil.i(TAG, "Init SDK, initAsyncWithWait all times: " + tPElapsedTimeStatistics.costTimeMsFromStartPoint());
    }

    public static synchronized void initSdk(Context context, String str, int i16) {
        dumpStackTrace();
        if (mIsInit) {
            TPLogUtil.i(TAG, "Init SDK, has init sdk");
            return;
        }
        mIsInit = true;
        TPElapsedTimeStatistics tPElapsedTimeStatistics = new TPElapsedTimeStatistics();
        tPElapsedTimeStatistics.startPoint();
        preInitSync(context, str, i16);
        Future<Boolean> futureInitAsyncWithWait = initAsyncWithWait();
        initSync();
        initAsyncWithoutWait();
        tPElapsedTimeStatistics.point();
        try {
            try {
                if (futureInitAsyncWithWait.get().booleanValue()) {
                    TPLogUtil.i(TAG, "Init SDK, TPPlayer  wait initSync finish, times: " + tPElapsedTimeStatistics.costTimeMsFromLastPoint());
                }
            } catch (InterruptedException unused) {
                TPLogUtil.e(TAG, "Init SDK, TPPlayer wait initSync InterruptedException, times: " + tPElapsedTimeStatistics.costTimeMsFromLastPoint());
            }
        } catch (ExecutionException unused2) {
            TPLogUtil.e(TAG, "Init SDK, TPPlayer wait initSync ExecutionException, times: " + tPElapsedTimeStatistics.costTimeMsFromLastPoint());
        }
        TPLogUtil.i(TAG, "Init SDK, TPPlayer all times: " + tPElapsedTimeStatistics.costTimeMsFromStartPoint());
    }

    private static void initSync() {
        TPElapsedTimeStatistics tPElapsedTimeStatistics = new TPElapsedTimeStatistics();
        tPElapsedTimeStatistics.startPoint();
        try {
            TPNativeLibraryLoader.loadLibIfNeeded(mAppContext);
        } catch (UnsupportedOperationException e16) {
            TPLogUtil.e(TAG, e16);
        }
        TPLogUtil.i(TAG, "Init SDK, initSync so load times: " + tPElapsedTimeStatistics.costTimeMsFromStartPoint());
    }

    public static boolean isProxyEnable() {
        return TPProxyConfig.isProxyEnable() && TPDownloadProxyHelper.isReadyForPlay();
    }

    public static boolean isThumbPlayerEnable() {
        return TPNativeLibraryLoader.isLibLoadedAndTryToLoad();
    }

    public static void postEvent(int i16, int i17, int i18, Object obj) {
        TPGlobalEventNofication.postGlobalEvent(i16, i17, i18, obj);
    }

    private static void preInitSync(Context context, String str, int i16) {
        TPElapsedTimeStatistics tPElapsedTimeStatistics = new TPElapsedTimeStatistics();
        tPElapsedTimeStatistics.startPoint();
        mAppContext = context.getApplicationContext();
        TPPlayerConfig.setGuid(str);
        TPPlayerConfig.setPlatform(i16);
        TPProxyConfig.setDefaultServiceType(i16);
        TPNativeLog.setLogCallback(new ITPNativeLogCallback() { // from class: com.tencent.thumbplayer.api.TPPlayerMgr.1
            @Override // com.tencent.thumbplayer.core.common.ITPNativeLogCallback
            public void onPrintLog(int i162, String str2, String str22) {
                if (i162 == 0) {
                    TPLogUtil.v(str2, str22);
                    return;
                }
                if (i162 == 1) {
                    TPLogUtil.d(str2, str22);
                    return;
                }
                if (i162 == 2) {
                    TPLogUtil.i(str2, str22);
                } else if (i162 == 3) {
                    TPLogUtil.w(str2, str22);
                } else {
                    if (i162 != 4) {
                        return;
                    }
                    TPLogUtil.e(str2, str22);
                }
            }
        });
        TPLogUtil.i(TAG, "Init SDK, preInitSync all times: " + tPElapsedTimeStatistics.costTimeMsFromStartPoint());
    }

    public static void setDebugEnable(boolean z16) {
        TPPlayerConfig.setDebugEnable(z16);
    }

    public static synchronized void setExternalProperties() {
        for (Map.Entry<String, Boolean> entry : mBoolPropertyNameToValueCache.entrySet()) {
            ITPPropertyHandler<Boolean> iTPPropertyHandler = mBooleanPropertyNameToPropertyHandlerTables.get(entry.getKey());
            if (iTPPropertyHandler != null) {
                iTPPropertyHandler.setPropertyValue(entry.getValue());
            }
        }
        for (Map.Entry<String, Integer> entry2 : mIntegerPropertyNameToValueCache.entrySet()) {
            ITPPropertyHandler<Integer> iTPPropertyHandler2 = mIntegerPropertyNameToPropertyHandlerTables.get(entry2.getKey());
            if (iTPPropertyHandler2 != null) {
                iTPPropertyHandler2.setPropertyValue(entry2.getValue());
            }
        }
        for (Map.Entry<String, String> entry3 : mStringPropertyNameToValueCache.entrySet()) {
            ITPPropertyHandler<String> iTPPropertyHandler3 = mStringPropertyNameToPropertyHandlerTables.get(entry3.getKey());
            if (iTPPropertyHandler3 != null) {
                iTPPropertyHandler3.setPropertyValue(entry3.getValue());
            }
        }
        for (Map.Entry<String, Long> entry4 : mLongPropertyNameToValueCache.entrySet()) {
            ITPPropertyHandler<Long> iTPPropertyHandler4 = mLongPropertyNameToPropertyHandlerTables.get(entry4.getKey());
            if (iTPPropertyHandler4 != null) {
                iTPPropertyHandler4.setPropertyValue(entry4.getValue());
            }
        }
    }

    public static void setHost(String str) {
        TPPlayerConfig.parseHostConfig(str);
    }

    public static void setLibLoader(ITPModuleLoader iTPModuleLoader) {
        if (mIsInit) {
            throw new IllegalStateException("player has init");
        }
        TPNativeLibraryLoader.setLibLoader(new ITPNativeLibraryExternalLoader() { // from class: com.tencent.thumbplayer.api.TPPlayerMgr.4
            public AnonymousClass4() {
            }

            @Override // com.tencent.thumbplayer.core.common.ITPNativeLibraryExternalLoader
            public boolean loadLib(String str, String str2) {
                ITPModuleLoader iTPModuleLoader2 = iTPModuleLoader;
                if (iTPModuleLoader2 == null) {
                    return false;
                }
                try {
                    iTPModuleLoader2.loadLibrary(str, str2);
                    return true;
                } catch (Throwable th6) {
                    TPLogUtil.e(TPPlayerMgr.TAG, th6);
                    return false;
                }
            }
        });
        TPDownloadProxyHelper.setNativeLibLoader(new ITPDLProxyNativeLibLoader() { // from class: com.tencent.thumbplayer.api.TPPlayerMgr.5
            public AnonymousClass5() {
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPDLProxyNativeLibLoader
            public boolean loadLib(String str, String str2) {
                ITPModuleLoader iTPModuleLoader2 = iTPModuleLoader;
                if (iTPModuleLoader2 == null) {
                    return false;
                }
                try {
                    iTPModuleLoader2.loadLibrary(str, str2);
                    return true;
                } catch (Throwable th6) {
                    TPLogUtil.e(TPPlayerMgr.TAG, th6);
                    return false;
                }
            }
        });
    }

    public static void setOnLogListener(OnLogListener onLogListener) {
        TPLogUtil.setOnLogListener(onLogListener);
    }

    public static void setOutNetIP(String str) {
        TPPlayerConfig.setOutNetIp(str);
    }

    public static synchronized void setPropertyBool(String str, boolean z16) {
        if (!mIsInit) {
            mBoolPropertyNameToValueCache.put(str, Boolean.valueOf(z16));
            return;
        }
        ITPPropertyHandler<Boolean> iTPPropertyHandler = mBooleanPropertyNameToPropertyHandlerTables.get(str);
        if (iTPPropertyHandler != null) {
            iTPPropertyHandler.setPropertyValue(Boolean.valueOf(z16));
            mBoolPropertyNameToValueCache.put(str, Boolean.valueOf(z16));
        } else {
            TPLogUtil.w(TAG, "not found handler of property, propertyName:" + str);
        }
    }

    public static synchronized void setPropertyInteger(String str, int i16) {
        if (!mIsInit) {
            mIntegerPropertyNameToValueCache.put(str, Integer.valueOf(i16));
            return;
        }
        ITPPropertyHandler<Integer> iTPPropertyHandler = mIntegerPropertyNameToPropertyHandlerTables.get(str);
        if (iTPPropertyHandler != null) {
            iTPPropertyHandler.setPropertyValue(Integer.valueOf(i16));
            mIntegerPropertyNameToValueCache.put(str, Integer.valueOf(i16));
        } else {
            TPLogUtil.w(TAG, "not found handler of property, propertyName:" + str);
        }
    }

    public static synchronized void setPropertyLong(String str, long j16) {
        if (!mIsInit) {
            mLongPropertyNameToValueCache.put(str, Long.valueOf(j16));
            return;
        }
        ITPPropertyHandler<Long> iTPPropertyHandler = mLongPropertyNameToPropertyHandlerTables.get(str);
        if (iTPPropertyHandler != null) {
            iTPPropertyHandler.setPropertyValue(Long.valueOf(j16));
            mLongPropertyNameToValueCache.put(str, Long.valueOf(j16));
        } else {
            TPLogUtil.w(TAG, "not found handler of property, propertyName:" + str);
        }
    }

    public static synchronized void setPropertyString(String str, String str2) {
        if (!mIsInit) {
            mStringPropertyNameToValueCache.put(str, str2);
            return;
        }
        ITPPropertyHandler<String> iTPPropertyHandler = mStringPropertyNameToPropertyHandlerTables.get(str);
        if (iTPPropertyHandler != null) {
            iTPPropertyHandler.setPropertyValue(str2);
            mStringPropertyNameToValueCache.put(str, str2);
        } else {
            TPLogUtil.w(TAG, "not found handler of property, propertyName:" + str);
        }
    }

    public static void setProxyConfig(int i16, String str, String str2) {
        TPProxyConfig.setProxyConfig(i16, str, str2);
    }

    public static void setProxyEnable(boolean z16) {
        TPProxyConfig.setProxyEnable(z16);
    }

    public static void setProxyMaxStorageSizeMB(long j16) {
        TPLogUtil.i(TAG, "setProxyMaxStorageSize: " + j16 + " MB.");
        TPProxyConfig.setMaxUseStorageMB(j16);
        TPProxyGlobalManager.getInstance().updateMaxStorageSizeMB(j16);
    }

    public static void setProxyServiceType(int i16) {
        TPProxyConfig.setDefaultServiceType(i16);
    }

    public static void setProxyVodCachedEnable(int i16, boolean z16) {
        TPProxyConfig.setVodCachedEnable(i16, z16);
        TPProxyGlobalManager.getInstance().updateVodCachedEnable(i16, z16);
    }

    public static void setTPProxyAdapter(ITPProxyAdapter iTPProxyAdapter) {
        TPDownloadProxyHelper.setTPProxyAdapter(iTPProxyAdapter);
    }

    public static void setUpcInfo(String str, int i16) {
        TPPlayerConfig.setUserUpc(str);
        TPPlayerConfig.setUserUpcState(i16);
        TPGlobalEventNofication.postGlobalEvent(TPGlobalEventNofication.EVENT_ID_UPC_CHANGED, i16, 0, str);
    }

    public static void setUserInfo(String str, boolean z16) {
        TPPlayerConfig.setUserUin(str);
        TPPlayerConfig.setUserIsVip(z16);
    }

    @Deprecated
    public static synchronized boolean getPropertyBoolean(String str) {
        return getPropertyBoolean(str, false);
    }

    @Deprecated
    public static synchronized int getPropertyInteger(String str) {
        return getPropertyInteger(str, 0);
    }

    @Deprecated
    public static long getPropertyLong(String str) {
        return getPropertyLong(str, 0L);
    }

    @Deprecated
    public static String getPropertyString(String str) {
        return getPropertyString(str, "");
    }

    public static void setProxyMaxStorageSizeMB(int i16, long j16) {
        TPProxyConfig.setMaxUseStorageMB(i16, j16);
        TPProxyGlobalManager.getInstance().updateMaxStorageSizeMB(i16, j16);
    }

    public static void initSdk(Context context, TPInitParams tPInitParams) {
        TPSystemInfo.setDeviceName(tPInitParams.getDeviceName());
        initSdk(context, tPInitParams.getGuid(), tPInitParams.getPlatform());
    }
}
