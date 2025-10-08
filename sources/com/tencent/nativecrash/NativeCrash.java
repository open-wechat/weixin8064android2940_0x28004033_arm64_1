package com.tencent.nativecrash;

import android.os.ParcelFileDescriptor;
import com.tencent.mapsdk.internal.rv;
import com.tencent.midas.data.APMidasPluginInfo;
import ie0.a;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes11.dex */
public final class NativeCrash {
    public static final int DEFAULT_FULL_FLAGS = -1;
    public static final int DEFAULT_SHORT_FLAGS = 1867;
    public static final int DUMP_ABORT_MESSAGE = 1024;
    public static final int DUMP_FILE_DESCRIPTORS = 2048;
    public static final int DUMP_JAVA_STACK = 64;
    public static final int DUMP_MAPPINGS = 32;
    public static final int DUMP_OTHER_THREADS = 128;
    public static final int DUMP_PRESET_CUSTOM = 256;
    public static final int DUMP_PROCESS = 1;
    public static final int DUMP_REALTIME_CUSTOM = 512;
    public static final int DUMP_REGISTER = 4;
    public static final int DUMP_SIGNAL = 2;
    public static final int DUMP_STACK = 8;
    public static final int DUMP_STACK_MEMORY = 16;
    private static final String TAG = "NativeCrash";
    private static final Charset UTF8 = Charset.forName(rv.f32703b);
    private static ANRCallback mANRCallback;
    private static CrashCallback mCrashCallback;
    private byte _hellAccFlag_;

    public interface ANRCallback {
        boolean onANRDumped(int i16, String str);
    }

    public interface CrashCallback {
        boolean onCrashDumped(int i16, String str, String str2);
    }

    private NativeCrash() {
    }

    public static ANRCallback anrCallback() {
        return mANRCallback;
    }

    public static CrashCallback crashCallback() {
        return mCrashCallback;
    }

    public static void customInfo(String str) {
        if (str == null) {
            return;
        }
        nativeCustomInfo((!str.endsWith("\n") ? str.concat("\n\u0000") : str.concat("\u0000")).getBytes(UTF8));
    }

    public static void init(String str, int i16, int i17) {
        init(str, i16, i17, false);
    }

    private static native void nativeCustomInfo(byte[] bArr);

    private static native void nativeInit(String str, int i16, int i17, boolean z16);

    private static native void nativeInitFd(int[] iArr, int i16, int i17);

    private static native void nativeReserveMemory();

    private static native void nativeResetCustomInfo();

    private static boolean onANRDumped(int i16, String str) {
        ANRCallback aNRCallback = mANRCallback;
        return aNRCallback != null && aNRCallback.onANRDumped(i16, str);
    }

    private static boolean onCrashDumped(int i16, String str, String str2) {
        CrashCallback crashCallback = mCrashCallback;
        return crashCallback != null && crashCallback.onCrashDumped(i16, str, str2);
    }

    public static void reserveMemory() {
        nativeReserveMemory();
    }

    public static void resetCustomInfo() {
        nativeResetCustomInfo();
    }

    public static ANRCallback anrCallback(ANRCallback aNRCallback) {
        ANRCallback aNRCallback2 = mANRCallback;
        mANRCallback = aNRCallback;
        return aNRCallback2;
    }

    public static CrashCallback crashCallback(CrashCallback crashCallback) {
        CrashCallback crashCallback2 = mCrashCallback;
        mCrashCallback = crashCallback;
        return crashCallback2;
    }

    public static void init(String str, int i16, int i17, boolean z16) {
        if (!InitializationProbe.libLoaded) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("wechatcrash");
            Object obj = new Object();
            Collections.reverse(arrayList);
            a.d(obj, arrayList.toArray(), "com/tencent/nativecrash/NativeCrash", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "(Ljava/lang/String;IIZ)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            System.loadLibrary((String) arrayList.get(0));
            a.f(obj, "com/tencent/nativecrash/NativeCrash", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "(Ljava/lang/String;IIZ)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        }
        nativeInit(str, i16, i17, z16);
    }

    public static void init(ParcelFileDescriptor[] parcelFileDescriptorArr, int i16, int i17) {
        if (!InitializationProbe.libLoaded) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("wechatcrash");
            Object obj = new Object();
            Collections.reverse(arrayList);
            a.d(obj, arrayList.toArray(), "com/tencent/nativecrash/NativeCrash", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "([Landroid/os/ParcelFileDescriptor;II)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            System.loadLibrary((String) arrayList.get(0));
            a.f(obj, "com/tencent/nativecrash/NativeCrash", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "([Landroid/os/ParcelFileDescriptor;II)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        }
        int[] iArr = new int[parcelFileDescriptorArr.length];
        for (int i18 = 0; i18 < parcelFileDescriptorArr.length; i18++) {
            ParcelFileDescriptor parcelFileDescriptor = parcelFileDescriptorArr[i18];
            iArr[i18] = parcelFileDescriptor == null ? -1 : parcelFileDescriptor.getFd();
        }
        nativeInitFd(iArr, i16, i17);
    }
}
