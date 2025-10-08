package com.qcloud.qvb;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import lb.a;

/* loaded from: classes11.dex */
public final class XNet {
    private static String SDK_VERSION = null;
    static final String TAG = "[TencentXP2P][XNet]";
    private static WeakReference<Context> appCtx = null;
    private static String archCpuAbi = "";
    private static String cacheDir;
    private static String filesDir;
    private static boolean sIsSoLoaded;
    private byte _hellAccFlag_;

    private static native void _alias(String str, String str2);

    private static native long _construct(String str, String str2, String str3, String str4, Context context);

    private static native void _destroy();

    private static native void _disableDebug();

    private static native void _enableDebug();

    private static native String _host();

    private static native void _resume();

    private static native void _setInfo(String str, String str2, String str3);

    private static native void _setLogger();

    private static native String _targetArchABI();

    private static native String _version();

    public static void alias(String str, String str2) {
        if (sIsSoLoaded) {
            _alias(str, str2);
        }
    }

    public static int create(Context context, String str, String str2, String str3, String str4) throws Exception {
        if (context == null || str == null || str2 == null || str3 == null || str4 == null) {
            throw new NullPointerException("context or appId or appKey or appSecretKey or requestToken can't be null when init p2p live stream!");
        }
        appCtx = new WeakReference<>(context);
        loadLibrary(context);
        int i_construct = (int) _construct(str, str2, str3, str4, ((ContextWrapper) context).getBaseContext());
        SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences("BuglySdkInfos", 0).edit();
        editorEdit.putString("e30245116c", getVersion());
        editorEdit.apply();
        return i_construct;
    }

    public static void destroy() {
        if (sIsSoLoaded) {
            _destroy();
        }
    }

    public static void disableDebug() {
        if (sIsSoLoaded) {
            _disableDebug();
        }
    }

    public static void enableDebug() {
        if (sIsSoLoaded) {
            _enableDebug();
        }
    }

    private static String getArchABI() {
        if (archCpuAbi.isEmpty() && sIsSoLoaded) {
            archCpuAbi = _targetArchABI();
        }
        return isArchValid(archCpuAbi) ? archCpuAbi : "";
    }

    private static String getCacheDir() {
        String str = cacheDir;
        if (str != null) {
            return str;
        }
        Context context = appCtx.get();
        return context != null ? context.getCacheDir().getAbsolutePath() : "/";
    }

    private static String getDiskDir() {
        String str = filesDir;
        if (str != null) {
            return str;
        }
        Context context = appCtx.get();
        return context != null ? context.getFilesDir().getAbsolutePath() : "/";
    }

    public static String getHost() {
        return sIsSoLoaded ? _host() : "";
    }

    public static String getVersion() {
        if (sIsSoLoaded && SDK_VERSION == null) {
            SDK_VERSION = _version();
        }
        return SDK_VERSION;
    }

    private static boolean isArchValid(String str) {
        return Arrays.asList(a.f297068a).contains(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005e A[PHI: r9
  0x005e: PHI (r9v2 'e' java.lang.Throwable) = (r9v1 'e' java.lang.Throwable), (r9v4 'e' java.lang.Throwable) binds: [B:6:0x004d, B:10:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0066 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void loadLibrary(android.content.Context r9) throws java.lang.Exception {
        /*
            java.lang.String r9 = "AdvanceP2P"
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.UnsatisfiedLinkError -> L44 java.lang.Exception -> L50
            r0.<init>()     // Catch: java.lang.UnsatisfiedLinkError -> L44 java.lang.Exception -> L50
            r0.add(r9)     // Catch: java.lang.UnsatisfiedLinkError -> L44 java.lang.Exception -> L50
            java.lang.Object r9 = new java.lang.Object     // Catch: java.lang.UnsatisfiedLinkError -> L44 java.lang.Exception -> L50
            r9.<init>()     // Catch: java.lang.UnsatisfiedLinkError -> L44 java.lang.Exception -> L50
            java.util.Collections.reverse(r0)     // Catch: java.lang.UnsatisfiedLinkError -> L44 java.lang.Exception -> L50
            java.lang.Object[] r2 = r0.toArray()     // Catch: java.lang.UnsatisfiedLinkError -> L44 java.lang.Exception -> L50
            java.lang.String r3 = "com/qcloud/qvb/XNet"
            java.lang.String r4 = "loadLibrary"
            java.lang.String r5 = "(Landroid/content/Context;)V"
            java.lang.String r6 = "java/lang/System_EXEC_"
            java.lang.String r7 = "loadLibrary"
            java.lang.String r8 = "(Ljava/lang/String;)V"
            r1 = r9
            ie0.a.d(r1, r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.UnsatisfiedLinkError -> L44 java.lang.Exception -> L50
            r1 = 0
            java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.UnsatisfiedLinkError -> L44 java.lang.Exception -> L50
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.UnsatisfiedLinkError -> L44 java.lang.Exception -> L50
            com.tencent.cso.CsoLoader.e(r0)     // Catch: java.lang.UnsatisfiedLinkError -> L44 java.lang.Exception -> L50
            java.lang.String r2 = "com/qcloud/qvb/XNet"
            java.lang.String r3 = "loadLibrary"
            java.lang.String r4 = "(Landroid/content/Context;)V"
            java.lang.String r5 = "java/lang/System_EXEC_"
            java.lang.String r6 = "loadLibrary"
            java.lang.String r7 = "(Ljava/lang/String;)V"
            r1 = r9
            ie0.a.f(r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.UnsatisfiedLinkError -> L44 java.lang.Exception -> L50
            r9 = 1
            com.qcloud.qvb.XNet.sIsSoLoaded = r9     // Catch: java.lang.UnsatisfiedLinkError -> L44 java.lang.Exception -> L50
            goto L5b
        L44:
            r9 = move-exception
            java.lang.String r0 = r9.getMessage()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L5e
            goto L5b
        L50:
            r9 = move-exception
            java.lang.String r0 = r9.getMessage()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L5e
        L5b:
            java.lang.String r9 = "load library failed."
            goto L62
        L5e:
            java.lang.String r9 = r9.getMessage()
        L62:
            boolean r0 = com.qcloud.qvb.XNet.sIsSoLoaded
            if (r0 == 0) goto L67
            return
        L67:
            java.lang.Exception r0 = new java.lang.Exception
            r0.<init>(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qcloud.qvb.XNet.loadLibrary(android.content.Context):void");
    }

    private static boolean loadSoFromSdcard(a aVar) {
        try {
            throw null;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String proxyOf(String str) {
        String host = getHost();
        if (host.isEmpty()) {
            return "";
        }
        return host + "/" + str + "/";
    }

    public static boolean resume() {
        if (!sIsSoLoaded) {
            return false;
        }
        _resume();
        return true;
    }

    public static void setCacheDir(String str) {
        cacheDir = str;
    }

    public static void setFilesDir(String str) {
        filesDir = str;
    }

    public static void setInfo(String str, String str2, String str3) {
        if (str == null || str2 == null || str3 == null) {
            throw new NullPointerException("appId or appKey or appSecretKey can't be null!");
        }
        if (sIsSoLoaded) {
            _setInfo(str, str2, str3);
        }
    }

    public static void setLoggerCallback(LoggerCallback loggerCallback) {
        LoggerCallback.setLoggerCallback(loggerCallback);
        if (sIsSoLoaded) {
            _setLogger();
        }
    }

    public void onEvent(int i16, String str) {
    }
}
