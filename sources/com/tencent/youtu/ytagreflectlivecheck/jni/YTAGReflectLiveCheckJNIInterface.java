package com.tencent.youtu.ytagreflectlivecheck.jni;

import android.content.Context;
import android.graphics.Bitmap;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.youtu.ytagreflectlivecheck.jni.cppDefine.FullPack;
import com.tencent.youtu.ytagreflectlivecheck.jni.cppDefine.RawYuvData;
import com.tencent.youtu.ytagreflectlivecheck.jni.cppDefine.Timeval;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes13.dex */
public class YTAGReflectLiveCheckJNIInterface {
    public static int TIME_REGULATION_LOOSE = 1;
    public static int TIME_REGULATION_STRICT;
    private static YTAGReflectLiveCheckJNIInterface instance;
    private static Lock instanceLock = new ReentrantLock();
    private static IYtLoggerListener loggerListener;
    private long FRnativePtr;
    public Context context = null;

    public interface IYtLoggerListener {
        void log(String str, String str2);
    }

    private YTAGReflectLiveCheckJNIInterface() {
        FRNativeConstructor();
    }

    public static native String Checksum(String str);

    public static native String ChecksumPose(String str, String str2, String str3);

    public static native String FRGenConfigData(int i16, String str);

    public static native String FRVersion();

    public static native void SetActStr(String str);

    public static native void SetPipelineVersion(String str);

    public static synchronized void clearInstance() {
        try {
            instanceLock.lock();
            YTAGReflectLiveCheckJNIInterface yTAGReflectLiveCheckJNIInterface = instance;
            if (yTAGReflectLiveCheckJNIInterface != null) {
                yTAGReflectLiveCheckJNIInterface.FRNativeDestructor();
                instance = null;
            }
        } finally {
            instanceLock.unlock();
        }
    }

    public static void compressTest(Bitmap bitmap, int i16) throws IOException {
        try {
            File file = new File("/sdcard/reflect/");
            if (!file.exists()) {
                file.mkdirs();
            }
            String str = "/sdcard/reflect/" + i16 + "/";
            File file2 = new File(str);
            if (!file2.exists()) {
                file2.mkdirs();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(new File(str, "mytestInJava_" + System.currentTimeMillis() + ResourcesUtils.JPG));
            bitmap.compress(Bitmap.CompressFormat.JPEG, i16, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (Exception unused) {
        }
    }

    public static native void configNativeLog(boolean z16);

    public static byte[] encodeJpeg(Bitmap bitmap, int i16) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, i16, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static synchronized YTAGReflectLiveCheckJNIInterface getInstance() {
        try {
            instanceLock.lock();
            if (instance == null) {
                instance = new YTAGReflectLiveCheckJNIInterface();
            }
            instanceLock.unlock();
        } catch (Throwable th6) {
            instanceLock.unlock();
            throw th6;
        }
        return instance;
    }

    public static String modelVersion() {
        return "";
    }

    public static void nativeLog(String str, String str2) {
        IYtLoggerListener iYtLoggerListener = loggerListener;
        if (iYtLoggerListener != null) {
            iYtLoggerListener.log(str, str2);
        }
    }

    public static String sdkVersion() {
        return "";
    }

    public static void setLoggerListener(IYtLoggerListener iYtLoggerListener) {
        loggerListener = iYtLoggerListener;
    }

    public static native int updateParam(String str, String str2);

    public native int FRDoDetectionYuvs(boolean z16, int i16);

    public native FullPack FRGetAGin();

    public native int FRGetChangePoint();

    public native int FRGetConfigBegin();

    public native int FRGetConfigEnd();

    public native int FRGetISOCaptureTimeVecSize();

    public native double FRGetISObackup();

    public native int FRGetISOchangeFrame();

    public native double FRGetISOmin();

    public native RawYuvData[] FRGetRawYuvDatas();

    public native int FRGetTriggerTime();

    public native int FRInit(boolean z16, String str, int i16, long[] jArr, float f16);

    public native void FRNativeConstructor();

    public native void FRNativeDestructor();

    public native void FRPushCaptureTime(Timeval timeval);

    public native void FRPushISOCaptureTime(Timeval timeval);

    public native void FRPushISOImgYuv(byte[] bArr, int i16, int i17);

    public native void FRPushYuv(byte[] bArr, int i16, int i17, long j16, int i18, float[] fArr);

    public native int FRRelease();

    public native void FRSetBegin(Timeval timeval);

    public native void FRSetChangePointTime(Timeval timeval);

    public native void FRSetDoingDelayCalc(boolean z16);

    public native void FRSetEnd(Timeval timeval);

    public native void FRSetISObackup(double d16);

    public native void FRSetISOchangeFrame(int i16);

    public native void FRSetISOchangeTime(Timeval timeval);

    public native void FRSetSafetyLevel(int i16);

    public static void nativeLog(int i16, String str) {
        IYtLoggerListener iYtLoggerListener = loggerListener;
        if (iYtLoggerListener != null) {
            iYtLoggerListener.log("[YTAGReflectLiveCheckJNIInterface.nativeLog]", str);
        }
    }

    public static byte[] encodeJpeg(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 99, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }
}
