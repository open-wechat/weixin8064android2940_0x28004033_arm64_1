package com.tencent.thumbplayer.core.downloadproxy.jni;

import android.content.Context;
import com.tencent.cso.CsoLoader;
import com.tencent.thumbplayer.core.downloadproxy.api.ITPDLProxyLogListener;
import com.tencent.thumbplayer.core.downloadproxy.api.ITPDLProxyNativeLibLoader;
import com.tencent.thumbplayer.core.downloadproxy.apiinner.TPListenerManager;
import com.tencent.thumbplayer.core.downloadproxy.utils.TPDLProxyLog;
import com.tencent.thumbplayer.core.downloadproxy.utils.TPDLProxyUtils;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes14.dex */
public class TPDownloadProxyNative {
    private static final String FILE_NAME = "TPDownloadProxyNative";
    private static Context appContext;
    private static boolean isLoadDownloadProxySucceed;
    private byte _hellAccFlag_;
    private ITPDLProxyNativeLibLoader mLibLoader;

    public static class SingletonHolder {
        private static final TPDownloadProxyNative INSTANCE = new TPDownloadProxyNative();

        private SingletonHolder() {
        }
    }

    private TPDownloadProxyNative() {
    }

    public static TPDownloadProxyNative getInstance() {
        return SingletonHolder.INSTANCE;
    }

    private static int nativeIntMessageCallback(int i16, int i17, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return TPListenerManager.getInstance().handleIntCallbackMessage(i16, i17, obj, obj2, obj3, obj4, obj5);
    }

    private static void nativeLogCallback(int i16, byte[] bArr, int i17, byte[] bArr2, byte[] bArr3) {
        if (i16 == 6) {
            TPDLProxyLog.e(TPDLProxyUtils.byteArrayToString(bArr), i17, TPDLProxyUtils.byteArrayToString(bArr2), TPDLProxyUtils.byteArrayToString(bArr3));
            return;
        }
        if (i16 == 5) {
            TPDLProxyLog.w(TPDLProxyUtils.byteArrayToString(bArr), i17, TPDLProxyUtils.byteArrayToString(bArr2), TPDLProxyUtils.byteArrayToString(bArr3));
            return;
        }
        if (i16 == 4) {
            TPDLProxyLog.i(TPDLProxyUtils.byteArrayToString(bArr), i17, TPDLProxyUtils.byteArrayToString(bArr2), TPDLProxyUtils.byteArrayToString(bArr3));
        } else if (i16 == 3) {
            TPDLProxyLog.d(TPDLProxyUtils.byteArrayToString(bArr), i17, TPDLProxyUtils.byteArrayToString(bArr2), TPDLProxyUtils.byteArrayToString(bArr3));
        } else {
            TPDLProxyLog.i(TPDLProxyUtils.byteArrayToString(bArr), i17, TPDLProxyUtils.byteArrayToString(bArr2), TPDLProxyUtils.byteArrayToString(bArr3));
        }
    }

    private static void nativeMessageCallback(int i16, int i17, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        TPListenerManager.getInstance().handleCallbackMessage(i16, i17, obj, obj2, obj3, obj4, obj5);
    }

    private static String nativeStringMessageCallback(int i16, int i17, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return TPListenerManager.getInstance().handleStringCallbackMessage(i16, i17, obj, obj2, obj3, obj4, obj5);
    }

    public native int checkResourceStatus(String str, String str2, int i16);

    public native int clearCache(String str, String str2, int i16);

    public native int createDownloadTask(int i16, String str, int i17, int i18);

    public native int deInitService(int i16);

    public native int deleteCache(String str, String str2);

    public Context getAppContext() {
        return appContext;
    }

    public native byte[] getClipPlayUrl(int i16, int i17, int i18);

    public native byte[] getErrorCodeStr(int i16);

    public native byte[] getHLSOfflineExttag(String str, String str2, int i16, long j16);

    public native byte[] getNativeInfo(int i16);

    public String getNativeVersion() {
        String strByteArrayToString = isLoadDownloadProxySucceed ? TPDLProxyUtils.byteArrayToString(getVersion()) : "2.20.0.00016";
        TPDLProxyLog.i(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "get native version:" + strByteArrayToString);
        return strByteArrayToString;
    }

    public native long getResourceSize(String str, String str2);

    public native byte[] getVersion();

    public native int initService(int i16, String str, String str2, String str3);

    public boolean isNativeLoaded() {
        if (!isLoadDownloadProxySucceed) {
            try {
                ITPDLProxyNativeLibLoader iTPDLProxyNativeLibLoader = this.mLibLoader;
                if (iTPDLProxyNativeLibLoader != null) {
                    boolean zLoadLib = iTPDLProxyNativeLibLoader.loadLib("DownloadProxy", getNativeVersion());
                    isLoadDownloadProxySucceed = zLoadLib;
                    TPDLProxyLog.i(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "third module so load ret:".concat(zLoadLib ? "0" : "1"));
                }
            } catch (Throwable th6) {
                isLoadDownloadProxySucceed = false;
                TPDLProxyLog.e(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "third module so load failed, error:" + th6.toString());
            }
            try {
                if (!isLoadDownloadProxySucceed) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("DownloadProxy");
                    Object obj = new Object();
                    Collections.reverse(arrayList);
                    a.d(obj, arrayList.toArray(), "com/tencent/thumbplayer/core/downloadproxy/jni/TPDownloadProxyNative", "isNativeLoaded", "()Z", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
                    CsoLoader.e((String) arrayList.get(0));
                    a.f(obj, "com/tencent/thumbplayer/core/downloadproxy/jni/TPDownloadProxyNative", "isNativeLoaded", "()Z", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
                    isLoadDownloadProxySucceed = true;
                    TPDLProxyLog.i(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "system so load success!");
                }
            } catch (Throwable th7) {
                isLoadDownloadProxySucceed = false;
                TPDLProxyLog.e(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "system so load failed, error:" + th7.toString());
            }
        }
        return isLoadDownloadProxySucceed;
    }

    public native boolean isNativeReadyForWork();

    public boolean isReadyForWork() {
        if (isLoadDownloadProxySucceed) {
            return isNativeReadyForWork();
        }
        return false;
    }

    public native int pauseDownload(int i16);

    public native void pushEvent(int i16);

    public native int resumeDownload(int i16);

    public void setAppContext(Context context) {
        if (context != null) {
            appContext = context.getApplicationContext();
        }
    }

    public native int setClipInfo(int i16, int i17, String str, int i18, String str2, String str3, String str4);

    public void setLibLoader(ITPDLProxyNativeLibLoader iTPDLProxyNativeLibLoader) {
        TPDLProxyLog.i(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "set third module so loader!!!");
        this.mLibLoader = iTPDLProxyNativeLibLoader;
    }

    public native int setMaxStorageSizeMB(int i16, long j16);

    public native void setPlayerState(int i16, int i17);

    public native void setServiceConfig(int i16, String str);

    public native void setUserData(String str, String str2);

    public native int startDownload(int i16);

    public native int stopAllDownload(int i16);

    public native int stopDownload(int i16);

    public native void updatePlayerPlayMsg(int i16, int i17, int i18, int i19);

    public native int updateStoragePath(int i16, String str);

    public native void updateTaskInfo(int i16, String str, String str2);

    public native long verifyOfflineCacheSync(String str, int i16, String str2, String str3);
}
