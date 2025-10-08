package com.tencent.maas;

import android.content.Context;
import android.opengl.EGLContext;
import android.os.Handler;
import android.util.ArrayMap;
import com.facebook.jni.HybridData;
import com.tencent.maas.analytics.MJAnalyticsEvent;
import com.tencent.maas.camstudio.MJCDNBridgeService;
import com.tencent.maas.camstudio.MJCamResourceManager;
import com.tencent.maas.camstudio.MJCamSession;
import com.tencent.maas.camstudio.MJCamoSession;
import com.tencent.maas.export.MJExportProject;
import com.tencent.maas.export.MJMovieExporter;
import com.tencent.maas.flutter.TextureProviderHolder;
import com.tencent.maas.instamovie.MJMaasCoreCallback;
import com.tencent.maas.instamovie.MJMoviePlayer;
import com.tencent.maas.instamovie.MJMovieSession;
import com.tencent.maas.instamovie.MJPublisherSessionMetrics;
import com.tencent.maas.instamovie.MJResourcePreloader;
import com.tencent.maas.instamovie.base.MJError;
import com.tencent.maas.instamovie.base.asset.MJAssetInfo;
import com.tencent.maas.internal.NativeCallbackManager;
import com.tencent.maas.material.MJMaterialManager;
import com.tencent.maas.model.MJModelInfo;
import com.tencent.maas.model.MJTemplateMetadata;
import com.tencent.maas.moviecomposing.ProjectManager;
import com.tencent.maas.speech.MJSpeechManager;
import io.clipworks.corekit.HarmonyOSChecker;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes6.dex */
public class MJMaasCore {

    /* renamed from: a */
    public final NativeCallbackManager f29255a;

    /* renamed from: b */
    public AnalyticsListener f29256b;

    /* renamed from: c */
    public final Map f29257c = new ArrayMap();
    private final HybridData mHybridData;

    /* renamed from: com.tencent.maas.MJMaasCore$1 */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f29258a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f29259b;

        static {
            int[] iArr = new int[LogLevel.values().length];
            f29259b = iArr;
            try {
                iArr[LogLevel.ISSUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f29259b[LogLevel.FATAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f29259b[LogLevel.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f29259b[LogLevel.WARN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f29259b[LogLevel.INFO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f29259b[LogLevel.DEBUG.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr2 = new int[LoginParams.LoginType.values().length];
            f29258a = iArr2;
            try {
                iArr2[LoginParams.LoginType.ThirdApp.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f29258a[LoginParams.LoginType.Visitor.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public interface AnalyticsListener {
        void onEvent(MJAnalyticsEvent mJAnalyticsEvent);
    }

    public static class EnvironmentParams {

        /* renamed from: a */
        public final String f29260a;

        /* renamed from: b */
        public final String f29261b;

        /* renamed from: c */
        public final String f29262c;

        /* renamed from: d */
        public final String f29263d;

        /* renamed from: e */
        public final String f29264e;

        /* renamed from: f */
        public final boolean f29265f;

        /* renamed from: g */
        public final String f29266g;

        public EnvironmentParams(String str, String str2, String str3, String str4, boolean z16, String str5) {
            this(str, str2, str3, str4, "", z16, str5);
        }

        public String getCachesDirectory() {
            return this.f29261b;
        }

        public String getClipbundleDirectory() {
            return this.f29264e;
        }

        public String getLocaleID() {
            return this.f29266g;
        }

        public String getPersistentDirectory() {
            return this.f29260a;
        }

        public String getResourcesDirectory() {
            return this.f29263d;
        }

        public String getTemporaryDirectory() {
            return this.f29262c;
        }

        public boolean isCreateDirectoryIfNotExist() {
            return this.f29265f;
        }

        public EnvironmentParams(String str, String str2, String str3, String str4, String str5, boolean z16, String str6) {
            this.f29260a = str;
            this.f29261b = str2;
            this.f29262c = str3;
            this.f29263d = str4;
            this.f29264e = str5;
            this.f29265f = z16;
            this.f29266g = str6;
        }
    }

    public static class ILinkContextParamsSelfManaged {

        /* renamed from: a */
        public final int f29274a;

        /* renamed from: b */
        public final boolean f29275b;

        /* renamed from: c */
        public final String f29276c;

        public ILinkContextParamsSelfManaged(int i16, boolean z16, String str) {
            this.f29274a = i16;
            this.f29275b = z16;
            this.f29276c = str;
        }

        public String getDebugServerIP() {
            return this.f29276c;
        }

        public int getSessionModuleType() {
            return this.f29274a;
        }

        public boolean isUseDebugServer() {
            return this.f29275b;
        }
    }

    public enum LogLevel {
        ISSUE,
        FATAL,
        ERROR,
        WARN,
        INFO,
        DEBUG;

        public static LogLevel fromInt(int i16) {
            return i16 != 0 ? i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? DEBUG : INFO : WARN : ERROR : FATAL : ISSUE;
        }

        public int getValue() {
            int i16 = AnonymousClass1.f29259b[ordinal()];
            if (i16 == 1) {
                return 0;
            }
            if (i16 == 2) {
                return 1;
            }
            if (i16 == 3) {
                return 2;
            }
            if (i16 != 4) {
                return i16 != 5 ? 5 : 4;
            }
            return 3;
        }
    }

    public interface LoggingListener {
        void onLog(LogLevel logLevel, String str, String str2);
    }

    public static class LoginParams {

        /* renamed from: a */
        public final String f29289a;

        /* renamed from: b */
        public final String f29290b;

        /* renamed from: c */
        public final LoginType f29291c;

        public enum LoginType {
            ThirdApp,
            Visitor
        }

        public LoginParams(String str, String str2, LoginType loginType) {
            this.f29289a = str;
            this.f29290b = str2;
            this.f29291c = loginType;
        }

        public String getAuthCode() {
            return this.f29289a;
        }

        public String getClientInfo() {
            return this.f29290b;
        }

        public int getLoginType() {
            return AnonymousClass1.f29258a[this.f29291c.ordinal()] != 2 ? 0 : 1;
        }
    }

    public interface LoginParamsCallback {
        LoginParams onGetLoginParams();
    }

    public interface OnBoolComplete {
        void onComplete(boolean z16);
    }

    public interface OnComplete {
        void onComplete(MJError mJError);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes4.dex */
    public @interface SettingKey {
    }

    public interface SettingsListener {
        String getSettingForKey(String str);
    }

    public interface TemplateServiceProvider {
        MJTemplateMetadata onRequestTemplateMetadata(String str);
    }

    public static class WarmupParams {

        /* renamed from: a */
        public final String f29304a;

        /* renamed from: b */
        public final String f29305b;

        /* renamed from: c */
        public final boolean f29306c;

        public WarmupParams(String str, String str2, boolean z16) {
            this.f29304a = str;
            this.f29305b = str2;
            this.f29306c = z16;
        }

        public String getCamFunDirectory() {
            return this.f29305b;
        }

        public String getInstaMovieDirectory() {
            return this.f29304a;
        }

        public boolean overwriteExisting() {
            return this.f29306c;
        }
    }

    public MJMaasCore(Handler handler) {
        NativeCallbackManager nativeCallbackManager = new NativeCallbackManager(handler.getLooper());
        this.f29255a = nativeCallbackManager;
        this.mHybridData = initHybrid(handler, nativeCallbackManager);
    }

    public static void e(String str, AnalyticsListener analyticsListener) {
        if (analyticsListener != null) {
            d dVar = d.f29504b;
            synchronized (dVar) {
                if (dVar.f29505a == null) {
                    dVar.f29505a = analyticsListener;
                }
            }
        }
        nativeInitMetricsReporting(str, analyticsListener);
    }

    private native HybridData initHybrid(Handler handler, NativeCallbackManager nativeCallbackManager);

    public static MJPublisherSessionMetrics l(Handler handler, String str, int i16, int i17, Map map, String str2) {
        return nativeNewPublisherSessionMetrics(handler, str, i16, i17, map, str2);
    }

    private native void nativeCleanupAssetCachesExcludAssetInfos(Set<MJAssetInfo> set, int i16);

    private native void nativeCleanupREResourceCaches(int i16);

    private native void nativeCleanupResourceCaches(ResourceCacheCleanupOptions resourceCacheCleanupOptions, int i16);

    private native void nativeCleanupSDFCaches(int i16);

    private native void nativeDestroyResourcePreloader();

    private static native void nativeDisableLogging();

    private static native void nativeEnableLogging(LoggingParams loggingParams);

    private native Object nativeGetMaasService(String str);

    private native EGLContext nativeGetSDKSharableEGL14EGLContext();

    private static native void nativeInitMetricsReporting(String str, AnalyticsListener analyticsListener);

    private native MJCamResourceManager nativeNewCamResourceManager(Handler handler);

    private native MJCamSession nativeNewCamSession(Handler handler, List<MJModelInfo> list);

    private native MJCamoSession nativeNewCamoSession(Handler handler, List<MJModelInfo> list);

    private native MJServiceManager nativeNewMJServiceManager(Handler handler);

    private native MJMaterialManager nativeNewMaterialManager(Handler handler);

    private native MJMovieExporter nativeNewMovieExporter(Handler handler, MJExportProject mJExportProject);

    private native MJMoviePlayer nativeNewMoviePlayer(Handler handler);

    private native MJMovieSession nativeNewMovieSession(Handler handler, List<MJModelInfo> list, Map<String, String> map);

    private native ProjectManager nativeNewProjectManager(Handler handler);

    private static native MJPublisherSessionMetrics nativeNewPublisherSessionMetrics(Handler handler, String str, int i16, int i17, Map<String, String> map, String str2);

    private native MJResourcePreloader nativeNewResourcePreloader(Handler handler);

    private native MJSpeechManager nativeNewSpeechManager(Handler handler);

    private native MJError nativeQueryCamFunTemplateResourcesStatus(String str, long j16, int i16);

    private native MJError nativeQueryInstaMovieTemplateResourcesStatus(String str, long j16, int i16);

    private native MJError nativeRegisterAIModelInfos(List<MJModelInfo> list);

    private native void nativeRegisterTextureProvider(TextureProviderHolder textureProviderHolder);

    private native void nativeSetAnalyticsListener(AnalyticsListener analyticsListener);

    private static native void nativeSetLogLevel(int i16);

    private native void nativeSetSettingForKey(String str, String str2);

    private native void nativeSetSettingsListener(SettingsListener settingsListener);

    private native MJError nativeStartup(Context context, ILinkParams iLinkParams, EnvironmentParams environmentParams, LoggingParams loggingParams, WarmupParams warmupParams, TemplateServiceParams templateServiceParams, RenderingParams renderingParams, int i16, int i17);

    private native MJError nativeTeardown(int i16);

    private native void nativeUnregisterTextureProvider();

    public void a(ResourceCacheCleanupOptions resourceCacheCleanupOptions, OnComplete onComplete) {
        int iRegisterCallback;
        if (onComplete != null) {
            iRegisterCallback = this.f29255a.registerCallback(new MJMaasCoreCallback.CompleteCallback(this, onComplete));
        } else {
            iRegisterCallback = -1;
        }
        nativeCleanupResourceCaches(resourceCacheCleanupOptions, iRegisterCallback);
    }

    public void b() {
        nativeDestroyResourcePreloader();
    }

    public Object c(String str) {
        synchronized (this.f29257c) {
            Object obj = ((ArrayMap) this.f29257c).get(str);
            if (obj != null) {
                return obj;
            }
            Object objNativeGetMaasService = nativeGetMaasService(str);
            if (objNativeGetMaasService == null) {
                return null;
            }
            ((ArrayMap) this.f29257c).put(str, objNativeGetMaasService);
            return objNativeGetMaasService;
        }
    }

    public EGLContext d() {
        return nativeGetSDKSharableEGL14EGLContext();
    }

    public MJCamResourceManager f(Handler handler) {
        return nativeNewCamResourceManager(handler);
    }

    public MJCamSession g(Handler handler, List list) {
        return nativeNewCamSession(handler, list);
    }

    public MJCamoSession h(Handler handler, List list) {
        return nativeNewCamoSession(handler, list);
    }

    public MJMaterialManager i(Handler handler) {
        return nativeNewMaterialManager(handler);
    }

    public MJMoviePlayer j(Handler handler) {
        return nativeNewMoviePlayer(handler);
    }

    public MJMovieSession k(Handler handler, List list, Map map) {
        return nativeNewMovieSession(handler, list, map);
    }

    public MJResourcePreloader m(Handler handler) {
        return nativeNewResourcePreloader(handler);
    }

    public MJSpeechManager n(Handler handler) {
        return nativeNewSpeechManager(handler);
    }

    public MJError o(String str, long j16, OnBoolComplete onBoolComplete) {
        int iRegisterCallback;
        if (onBoolComplete != null) {
            iRegisterCallback = this.f29255a.registerCallback(new MJMaasCoreCallback.BoolCompleteCallback(this, onBoolComplete));
        } else {
            iRegisterCallback = -1;
        }
        return nativeQueryInstaMovieTemplateResourcesStatus(str, j16, iRegisterCallback);
    }

    public void p(AnalyticsListener analyticsListener) {
        this.f29256b = analyticsListener;
        nativeSetAnalyticsListener(analyticsListener);
    }

    public void q(String str, String str2) {
        nativeSetSettingForKey(str, str2);
    }

    public MJError r(Context context, ILinkParams iLinkParams, EnvironmentParams environmentParams, LoggingParams loggingParams, WarmupParams warmupParams, TemplateServiceParams templateServiceParams, RenderingParams renderingParams, OnComplete onComplete) {
        HarmonyOSChecker.init();
        int iRegisterCallbackWithReturnValue = iLinkParams.getLoginParamsCallback() != null ? this.f29255a.registerCallbackWithReturnValue(new MJMaasCoreCallback.ILinkLoginParamCallback(this, iLinkParams.getLoginParamsCallback())) : -1;
        int iRegisterCallback = onComplete != null ? this.f29255a.registerCallback(new MJMaasCoreCallback.CompleteCallback(this, onComplete)) : -1;
        if (loggingParams.f29287b != null) {
            a aVar = a.f29307b;
            LoggingListener loggingListener = loggingParams.f29287b;
            synchronized (aVar) {
                aVar.f29308a = loggingListener;
            }
        }
        return nativeStartup(context, iLinkParams, environmentParams, loggingParams, warmupParams, templateServiceParams, renderingParams, iRegisterCallback, iRegisterCallbackWithReturnValue);
    }

    public MJError s(OnComplete onComplete) {
        synchronized (this.f29257c) {
            ((ArrayMap) this.f29257c).clear();
        }
        return nativeTeardown(onComplete != null ? this.f29255a.registerCallback(new MJMaasCoreCallback.CompleteCallback(this, onComplete)) : -1);
    }

    public static class ILinkContextParams {

        /* renamed from: a */
        public final ILinkContextParamsSelfManaged f29271a;

        /* renamed from: b */
        public final ILinkContextParamsExternalManaged f29272b;

        public ILinkContextParams(ILinkContextParamsSelfManaged iLinkContextParamsSelfManaged) {
            this.f29271a = iLinkContextParamsSelfManaged;
        }

        public ILinkContextParamsExternalManaged getParamsExternalManaged() {
            return this.f29272b;
        }

        public ILinkContextParamsSelfManaged getParamsSelfManaged() {
            return this.f29271a;
        }

        public ILinkContextParams(ILinkContextParamsExternalManaged iLinkContextParamsExternalManaged) {
            this.f29272b = iLinkContextParamsExternalManaged;
        }
    }

    public static class ILinkContextParamsExternalManaged {

        /* renamed from: a */
        public final boolean f29273a;

        public ILinkContextParamsExternalManaged(boolean z16) {
            this.f29273a = z16;
        }

        public boolean isUseCloudClient() {
            return this.f29273a;
        }

        public ILinkContextParamsExternalManaged() {
            this(true);
        }
    }

    public static class ResourceCacheCleanupOptions {

        /* renamed from: a */
        public final int f29299a;

        /* renamed from: b */
        public final int f29300b;

        public ResourceCacheCleanupOptions(int i16) {
            this.f29299a = i16;
            this.f29300b = 102400;
        }

        public int getCacheSizeLimit() {
            return this.f29299a;
        }

        public int getCleanupThreshold() {
            return this.f29300b;
        }

        public ResourceCacheCleanupOptions(int i16, int i17) {
            this.f29299a = i16;
            this.f29300b = i17;
        }
    }

    public static class TemplateServiceParams {

        /* renamed from: a */
        public final TemplateServiceProvider f29301a;

        /* renamed from: b */
        public final TemplateServiceProvider f29302b;

        /* renamed from: c */
        public final MJCDNBridgeService f29303c;

        public TemplateServiceParams(TemplateServiceProvider templateServiceProvider, TemplateServiceProvider templateServiceProvider2) {
            this.f29301a = templateServiceProvider;
            this.f29302b = templateServiceProvider2;
        }

        public TemplateServiceProvider getCamFunServiceProvider() {
            return this.f29302b;
        }

        public TemplateServiceProvider getInstaMovieServiceProvider() {
            return this.f29301a;
        }

        public MJCDNBridgeService getMJCDNBridgeService() {
            return this.f29303c;
        }

        public boolean hasCamFunServiceProvider() {
            return this.f29302b != null;
        }

        public boolean hasCdnBridgeService() {
            return this.f29303c != null;
        }

        public boolean hasInstaMovieServiceProvider() {
            return this.f29301a != null;
        }

        public MJTemplateMetadata requestCamFunTemplateMetadata(String str) {
            TemplateServiceProvider templateServiceProvider = this.f29302b;
            if (templateServiceProvider == null) {
                return null;
            }
            return templateServiceProvider.onRequestTemplateMetadata(str);
        }

        public MJTemplateMetadata requestInstaMovieTemplateMetadata(String str) {
            TemplateServiceProvider templateServiceProvider = this.f29301a;
            if (templateServiceProvider == null) {
                return null;
            }
            return templateServiceProvider.onRequestTemplateMetadata(str);
        }

        public TemplateServiceParams(TemplateServiceProvider templateServiceProvider, TemplateServiceProvider templateServiceProvider2, MJCDNBridgeService mJCDNBridgeService) {
            this.f29301a = templateServiceProvider;
            this.f29302b = templateServiceProvider2;
            this.f29303c = mJCDNBridgeService;
        }
    }

    public static class ILinkParams {

        /* renamed from: a */
        public final ILinkContextParams f29277a;

        /* renamed from: b */
        public final ILinkAppClientParams f29278b;

        public ILinkParams(String str, String str2, String str3, LoginParamsCallback loginParamsCallback) {
            this.f29277a = new ILinkContextParams(new ILinkContextParamsExternalManaged());
            this.f29278b = new ILinkAppClientParams(str, str2, str3, loginParamsCallback);
        }

        public ILinkAppClientParams getAppClientParams() {
            return this.f29278b;
        }

        public String getAppID() {
            return null;
        }

        public String getAuthCode() {
            return null;
        }

        public String getClientInfo() {
            return null;
        }

        public ILinkContextParams getContextParams() {
            return this.f29277a;
        }

        public LoginParamsCallback getLoginParamsCallback() {
            return this.f29278b.getLoginParamsCallback();
        }

        public ILinkParams(ILinkContextParams iLinkContextParams, String str, String str2, String str3, LoginParamsCallback loginParamsCallback) {
            this.f29277a = iLinkContextParams;
            this.f29278b = new ILinkAppClientParams(str, str2, str3, loginParamsCallback);
        }

        public ILinkParams(ILinkContextParamsSelfManaged iLinkContextParamsSelfManaged, String str, String str2, String str3, LoginParamsCallback loginParamsCallback) {
            this.f29277a = new ILinkContextParams(iLinkContextParamsSelfManaged);
            this.f29278b = new ILinkAppClientParams(str, str2, str3, loginParamsCallback);
        }

        public ILinkParams(ILinkContextParamsExternalManaged iLinkContextParamsExternalManaged, String str, String str2, String str3, LoginParamsCallback loginParamsCallback) {
            this.f29277a = new ILinkContextParams(iLinkContextParamsExternalManaged);
            this.f29278b = new ILinkAppClientParams(str, str2, str3, loginParamsCallback);
        }
    }

    public static class ILinkAppClientParams {

        /* renamed from: a */
        public final String f29267a;

        /* renamed from: b */
        public final String f29268b;

        /* renamed from: c */
        public final String f29269c;

        /* renamed from: d */
        public final LoginParamsCallback f29270d;

        public ILinkAppClientParams(String str, String str2, String str3, LoginParamsCallback loginParamsCallback) {
            this.f29267a = str;
            this.f29268b = str2;
            this.f29269c = str3;
            this.f29270d = loginParamsCallback;
        }

        public String getAppID() {
            return this.f29267a;
        }

        public String getAuthCode() {
            return this.f29268b;
        }

        public String getClientInfo() {
            return this.f29269c;
        }

        public LoginParamsCallback getLoginParamsCallback() {
            return this.f29270d;
        }

        public ILinkAppClientParams(String str, LoginParamsCallback loginParamsCallback) {
            this.f29267a = str;
            this.f29270d = loginParamsCallback;
        }

        public ILinkAppClientParams(String str, String str2, String str3) {
            this.f29267a = str;
            this.f29268b = str2;
            this.f29269c = str3;
        }
    }

    public static class LoggingParams {

        /* renamed from: a */
        public volatile long f29286a;

        /* renamed from: b */
        public final LoggingListener f29287b;

        /* renamed from: c */
        public final LogLevel f29288c;

        public LoggingParams(long j16, LogLevel logLevel) {
            this.f29286a = 0L;
            this.f29287b = null;
            this.f29288c = LogLevel.INFO;
            this.f29286a = j16;
            this.f29288c = logLevel;
        }

        public long getLogFuncPointer() {
            return this.f29286a;
        }

        public LoggingListener getLoggingListener() {
            return this.f29287b;
        }

        public LogLevel getMaxLogLevel() {
            return this.f29288c;
        }

        public int getMaxLogLevelValue() {
            return this.f29288c.getValue();
        }

        public LoggingParams(LoggingListener loggingListener, LogLevel logLevel) {
            this.f29286a = 0L;
            this.f29287b = null;
            this.f29288c = LogLevel.INFO;
            this.f29287b = loggingListener;
            this.f29288c = logLevel;
        }
    }

    public static class RenderingParams {

        /* renamed from: a */
        public final boolean f29295a;

        /* renamed from: b */
        public final boolean f29296b;

        /* renamed from: c */
        public final EGLContext f29297c;

        /* renamed from: d */
        public final String f29298d;

        public RenderingParams(boolean z16, boolean z17, String str, EGLContext eGLContext) {
            this.f29297c = null;
            this.f29295a = z16;
            this.f29296b = z17;
            this.f29297c = eGLContext;
            this.f29298d = str;
        }

        public String GetP3To709LUTFilePath() {
            return this.f29298d;
        }

        public EGLContext getExternalContext() {
            return this.f29297c;
        }

        public boolean isEnableHDR() {
            return this.f29295a;
        }

        public boolean isEnablePrefetchSeqGen() {
            return this.f29296b;
        }

        public RenderingParams(boolean z16, boolean z17, String str) {
            this.f29297c = null;
            this.f29295a = z16;
            this.f29296b = z17;
            this.f29298d = str;
        }

        public RenderingParams(boolean z16, boolean z17) {
            this.f29297c = null;
            this.f29295a = z16;
            this.f29296b = z17;
            this.f29298d = "";
        }

        public RenderingParams(boolean z16) {
            this.f29297c = null;
            this.f29295a = false;
            this.f29296b = z16;
            this.f29298d = "";
        }
    }
}
