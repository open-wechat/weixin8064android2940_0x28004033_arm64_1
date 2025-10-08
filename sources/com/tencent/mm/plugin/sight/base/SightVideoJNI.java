package com.tencent.mm.plugin.sight.base;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.SystemClock;
import android.view.Surface;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r7;
import com.tencent.mm.vfs.w6;
import fj1.w0;
import java.io.File;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import mu0.n;
import rd5.t0;
import rj.w;

/* loaded from: classes13.dex */
public class SightVideoJNI {
    public static final int MMSIGHT_YUV420P = 2;
    public static final int MMSIGHT_YUV420SP = 1;
    private static final Object MMSightLock = new Object();
    private static final String TAG = "MicroMsg.SightVideoJNI";
    public static final int TYPE_BITMAP = 1;
    public static final int TYPE_SURFACE = 0;

    /* renamed from: com.tencent.mm.plugin.sight.base.SightVideoJNI$1 */
    /* loaded from: classes10.dex */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ String val$sourceFilePath;

        public AnonymousClass1(String str) {
            str = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            mt4.c.h(a3.f181960a, str);
        }
    }

    /* loaded from: classes6.dex */
    public static class VideoTSRange {
        public double beginTs;
        public long dataOffset;
        public long dataSize;
        public double endTs;
    }

    static {
        w0.aa();
    }

    @Deprecated
    public static native void NV21ToYUV420XXAndScaleRotate(byte[] bArr, byte[] bArr2, int i16, int i17, int i18, int i19, int i26, int i27, int i28, boolean z16, boolean z17);

    public static void addReportArrayMetadata(String str, int[] iArr, int i16, int i17) {
        if (i16 != 1 && i16 != 2) {
            m2.j(TAG, "ABA: array method aba switch is closed", null);
            return;
        }
        byte[] bArr = {1, 0, 0, 0};
        if (iArr != null) {
            bArr[2] = (byte) iArr[3];
        }
        bArr[3] = 68;
        String str2 = "wxmmca" + ((iArr == null || iArr[3] <= 0) ? (iArr == null || iArr[4] <= 0) ? "br00" : "br22" : "br11") + ((iArr == null || iArr[35] <= 0) ? "dr0" : "dr1") + ((iArr == null || iArr[20] != 1) ? (iArr == null || iArr[20] != 2) ? "0" : "2" : "1") + "00";
        m2.j(TAG, "ABA: array method add the metadata filename: [%s] cprt [%s]", str, str2);
        tagMP4CprtChpl(str, str2, bArr, true);
        optimizeMP4VFS(str);
    }

    public static void addReportMetadata(String str, ABAPrams aBAPrams, int i16, int i17) {
        if (i16 != 1 && i16 != 2) {
            m2.j(TAG, "ABA: aba switch is closed", null);
            return;
        }
        byte[] bArr = {1, 0, 0, 0};
        if (aBAPrams != null) {
            bArr[2] = (byte) aBAPrams.bitrateAdaptiveUP;
        }
        bArr[3] = 68;
        String str2 = "wxmmca" + ((aBAPrams == null || aBAPrams.bitrateAdaptiveUP <= 0) ? (aBAPrams == null || aBAPrams.bitrateAdaptiveDown <= 0) ? "br00" : "br22" : "br11") + ((aBAPrams == null || aBAPrams.skipVideoCompress <= 0) ? "dr0" : "dr1") + ((aBAPrams == null || aBAPrams.isEnableHEVC != 1) ? (aBAPrams == null || aBAPrams.isEnableHEVC != 2) ? "0" : "2" : "1") + "00";
        m2.j(TAG, "ABA: add the metadata filename: [%s] cprt [%s]", str, str2);
        tagMP4CprtChpl(str, str2, bArr, true);
        optimizeMP4VFS(str);
    }

    @Deprecated
    public static native void blendYuvFrame(byte[] bArr, byte[] bArr2, int i16, int i17);

    public static void checkAIGCMetaData(String str, String str2) {
        r7 r7Var = q7.f199827a;
        vj0.b.i0("media").H();
        String str3 = vj0.b.i0("media").t() + File.separator + System.currentTimeMillis() + "_remove_metadata_temp";
        w6.e(str3);
        boolean zCheckAIGCMetaData = checkAIGCMetaData(w6.i(str, false), w6.i(str2, false), w6.i(str3, true));
        m2.j(TAG, "checkAIGCMetaData, result:%s, input:%s, output:%s", Boolean.valueOf(zCheckAIGCMetaData), str2, str3);
        if (zCheckAIGCMetaData) {
            w6.x(str3, str2);
        }
        w6.h(str3);
    }

    private static native boolean checkAIGCMetaData(String str, String str2, String str3);

    @Deprecated
    public static native void cropCameraData(byte[] bArr, byte[] bArr2, int i16, int i17, int i18);

    @Deprecated
    public static native void cropCameraDataLongEdge(byte[] bArr, byte[] bArr2, int i16, int i17, int i18);

    @Deprecated
    public static native void cropCameraDataLongEdgeCenterCrop(byte[] bArr, byte[] bArr2, int i16, int i17, int i18);

    public static native int drawFrame(int i16, Bitmap bitmap, int i17, Bitmap bitmap2, boolean z16, boolean z17);

    public static native int drawScaledFrame(int i16, Bitmap bitmap, int i17, int i18);

    public static native int drawSurfaceColor(Surface surface, int i16);

    public static native int drawSurfaceFrame(int i16, Surface surface, int i17, Bitmap bitmap, boolean z16);

    public static native int drawSurfaceThumb(Surface surface, Bitmap bitmap, Bitmap bitmap2);

    public static native void finishVideoEncode(int i16);

    public static native int freeAll();

    public static native int freeObj(int i16);

    public static native byte[] getAACADTSHeaderData(int i16, long j16, int i17, int i18, int i19);

    @Deprecated
    public static native int getHeight(int i16);

    private static native byte[] getMP4Chpl(String str);

    private static native byte[] getMP4Cprt(String str);

    public static String getMP4CprtH(String str) {
        byte[] mP4Cprt;
        if (!x8.K0(str) && (mP4Cprt = getMP4Cprt(w.a(str, false))) != null && mP4Cprt.length > 0) {
            int i16 = 0;
            while (true) {
                if (i16 >= mP4Cprt.length) {
                    i16 = 0;
                    break;
                }
                if (mP4Cprt[i16] == -57) {
                    break;
                }
                i16++;
            }
            m2.j(TAG, "tagMP4Cprt, index: %s", Integer.valueOf(i16));
            int i17 = i16 + 1;
            if (i17 < mP4Cprt.length) {
                try {
                    int length = mP4Cprt.length - i17;
                    byte[] bArr = new byte[length];
                    System.arraycopy(mP4Cprt, i17, bArr, 0, length);
                    return new String(bArr);
                } catch (Exception unused) {
                }
            }
        }
        return null;
    }

    private static native byte[] getMP4RecordInfo(String str);

    public static String getMp4RecordInfo(String str) {
        byte[] mP4RecordInfo;
        if (!x8.K0(str) && (mP4RecordInfo = getMP4RecordInfo(w.a(str, false))) != null && mP4RecordInfo.length > 0) {
            int i16 = 0;
            while (true) {
                if (i16 >= mP4RecordInfo.length) {
                    i16 = 0;
                    break;
                }
                if (mP4RecordInfo[i16] == -60) {
                    break;
                }
                i16++;
            }
            m2.j(TAG, "getMp4RecordInfo, index: %s", Integer.valueOf(i16));
            int i17 = i16 + 1;
            if (i17 < mP4RecordInfo.length) {
                try {
                    int length = mP4RecordInfo.length - i17;
                    byte[] bArr = new byte[length];
                    System.arraycopy(mP4RecordInfo, i17, bArr, 0, length);
                    return new String(bArr);
                } catch (Exception unused) {
                }
            }
        }
        return null;
    }

    private static native int getMp4Rotate(String str);

    public static int getMp4RotateVFS(String str) {
        return getMp4Rotate(w.a(str, false));
    }

    public static native String getMuxerTempVideoPath(int i16);

    private static native String getSimpleMp4Info(String str, boolean z16);

    public static String getSimpleMp4InfoVFS(String str) {
        return getSimpleMp4Info(w.a(str, false), n.a());
    }

    public static native long[] getSoftEncodeDtsArray(int i16);

    public static native long[] getSoftEncodePtsArray(int i16);

    public static native double getVideoDuration(int i16);

    public static native int getVideoHeight(int i16);

    public static native String getVideoInfo(int i16);

    public static native String getVideoMetaData(String str);

    public static native double getVideoPlayTime(int i16);

    public static native double getVideoRate(int i16);

    public static native double getVideoStartTime(int i16);

    public static native int getVideoWidth(int i16);

    @Deprecated
    public static native int getWidth(int i16);

    public static native int handleThumb(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3);

    public static native int initDataBufferForCapture(int i16, int i17, boolean z16, int i18, float f16, int i19, int i26, int i27, float f17, int i28, boolean z17, boolean z18, boolean z19, String str);

    public static native int initDataBufferForHardRemux(String str, boolean z16, boolean z17, boolean z18);

    @Deprecated
    public static native int initDataBufferForMMSight(int i16, int i17, int i18, int i19, int i26, float f16, int i27, int i28, int i29, int i36, float f17, int i37, boolean z16, boolean z17, int i38, boolean z18, String str, boolean z19, boolean z26, boolean z27);

    @Deprecated
    public static int initDataBufferForMMSightLock(int i16, int i17, int i18, int i19, int i26, float f16, int i27, int i28, int i29, int i36, float f17, int i37, boolean z16, boolean z17, int i38, boolean z18, boolean z19, boolean z26) {
        int iInitDataBufferForMMSight;
        synchronized (MMSightLock) {
            iInitDataBufferForMMSight = initDataBufferForMMSight(i16, i17, i18, i19, i26, f16, i27, i28, i29, i36, f17, i37, z16, z17, i38, z18, c.b(), z26, true, z19);
        }
        return iInitDataBufferForMMSight;
    }

    public static native int initDataBufferForSoftRemux(int i16, int i17, int i18, float f16, boolean z16, int i19, int i26, int i27, float f17, int i28, boolean z17, int i29, int i36, int i37, boolean z18, String str);

    @Deprecated
    public static native void initScaleAndRoateBuffer(int i16);

    private static native boolean isH265Video(String str);

    public static boolean isH265VideoVFS(String str) {
        return isH265Video(w.a(str, false));
    }

    private static native int isSightOk(String str, int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int i16);

    public static int isSightOkVFS(String str, int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int i16) {
        return isSightOk(w.a(str, false), iArr, iArr2, iArr3, iArr4, iArr5, i16);
    }

    public static native byte[] loadAACData(int i16);

    @Deprecated
    public static native void mirrorCameraData(byte[] bArr, int i16, int i17, boolean z16);

    public static native int muxVideo(int i16, String str, int i17, float f16, boolean z16, int i18, int i19);

    @Deprecated
    private static native int muxing(int i16, String str, int i17, int i18, int i19, int i26, long j16, String str2, float f16, int i27, int i28, int i29, int i36, int i37, float f17, int i38, byte[] bArr, int i39, boolean z16, boolean z17, boolean z18, boolean z19);

    @Deprecated
    public static int muxingLock(int i16, String str, int i17, int i18, float f16, int i19, int i26, boolean z16, boolean z17) {
        return muxingLock(i16, null, i17, 1024, 2, i18, 0L, str, f16, i19, i26, d.f152654a, 8, 2, 23.0f, 0, null, 0, false, z16, false, false, z17);
    }

    public static native void nativeBufferCopy(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int i16, int i17, int i18);

    public static native String nativeCalcAllVideoRangeTs(String str, double d16, long j16);

    public static native VideoTSRange nativeCalcVideoRangeForTime(String str, double d16, double d17);

    private static native int openFile(String str, int i16, int i17, boolean z16);

    public static int openFileVFS(String str, int i16, int i17, boolean z16) {
        return openFile(w.a(str, false), i16, i17, z16);
    }

    private static native boolean optimizeMP4(String str, String str2);

    public static boolean optimizeMP4VFS(String str) {
        String strA = w.a(str, true);
        String str2 = strA + ".tmp";
        boolean zOptimizeMP4 = optimizeMP4(strA, str2);
        if (zOptimizeMP4) {
            w6.x(str2, strA);
            if (Build.VERSION.SDK_INT >= 30) {
                if (!strA.contains("/" + a3.f181960a.getPackageName()) && !new File(new File(strA).getParent(), ".nomedia").exists()) {
                    ((t0) t0.f344539d).j(new Runnable() { // from class: com.tencent.mm.plugin.sight.base.SightVideoJNI.1
                        final /* synthetic */ String val$sourceFilePath;

                        public AnonymousClass1(String strA2) {
                            str = strA2;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            mt4.c.h(a3.f181960a, str);
                        }
                    }, 800L);
                }
            }
        } else {
            m2.e(TAG, "optimizeMP4VFS error", null);
            w6.h(str2);
            g0.INSTANCE.B(986L, 147L, 1L);
        }
        return zOptimizeMP4;
    }

    @Deprecated
    public static native void paddingYuvData16(byte[] bArr, byte[] bArr2, int i16, int i17, int i18);

    public static native void registerALL();

    public static native void releaseBigSightDataBuffer(int i16);

    @Deprecated
    public static void releaseBigSightDataBufferLock(int i16) {
        synchronized (MMSightLock) {
            releaseBigSightDataBuffer(i16);
        }
    }

    @Deprecated
    public static native int releaseRecorderBuffer();

    @Deprecated
    public static void releaseRecorderBufferRef(String str) {
        releaseRecorderBuffer();
    }

    @Deprecated
    public static void releaseRecorderBufferRefLock(String str) {
        synchronized (MMSightLock) {
            releaseRecorderBuffer();
        }
    }

    @Deprecated
    public static native void releaseScaleAndRoateBuffer(int i16);

    public static void removeVideoMetadata(String str, boolean z16, boolean z17) {
        r7 r7Var = q7.f199827a;
        vj0.b.i0("media").H();
        String str2 = vj0.b.i0("media").t() + File.separator + System.currentTimeMillis() + "_remove_metadata_temp";
        w6.e(str2);
        boolean zRemoveVideoMetadata = removeVideoMetadata(w6.i(str, false), w6.i(str2, true), z16, z17);
        m2.j(TAG, "removeVideoMetadata, removeCreationTime:%s, removeLocation:%s, result:%s, input:%s, output:%s", Boolean.valueOf(z16), Boolean.valueOf(z17), Boolean.valueOf(zRemoveVideoMetadata), str, str2);
        if (zRemoveVideoMetadata) {
            w6.x(str2, str);
        }
        w6.h(str2);
    }

    private static native boolean removeVideoMetadata(String str, String str2, boolean z16, boolean z17);

    private static native int remuxing(String str, String str2, int i16, int i17, int i18, int i19, int i26, int i27, float f16, float f17, byte[] bArr, int i28, boolean z16, int i29, int i36, String str3, boolean z17);

    public static int remuxingVFS(String str, String str2, int i16, int i17, int i18, int i19, int i26, int i27, float f16, float f17, byte[] bArr, int i28, boolean z16, int i29, int i36) {
        boolean zD = c.d();
        int iRemuxing = remuxing(w.a(str, false), w.a(str2, true), i16, i17, i18, i19, i26, i27, f16, f17, bArr, i28, z16, i29, i36, c.b(), zD);
        if (zD) {
            c.e(82L, 1L);
            if (iRemuxing < 0) {
                c.e(81L, 1L);
            } else {
                c.e(80L, 1L);
            }
        } else {
            c.e(85L, 1L);
            if (iRemuxing < 0) {
                c.e(84L, 1L);
            } else {
                c.e(83L, 1L);
            }
        }
        return iRemuxing;
    }

    @Deprecated
    public static void reportIDKey(long j16, long j17, long j18) {
        try {
            ql3.f.INSTANCE.idkeyStat(j16, j17, j18, false);
        } catch (Error e16) {
            m2.n(TAG, e16, "reportIDKey jni called error", new Object[0]);
        }
    }

    public static native void rgbaToNV21(int[] iArr, byte[] bArr, int i16, int i17);

    public static native int seekStream(double d16, int i16);

    public static native int seekStreamWithFlag(double d16, int i16, int i17);

    public static native int setCropBorder(int i16, int i17, int i18, int i19, int i26);

    public static native void setEnableVCodecEncode(int i16);

    @Deprecated
    public static native void setI420Format(int i16, boolean z16);

    @Deprecated
    public static native void setRotateForBufId(int i16, int i17);

    public static native void setVideoFormatHeader(int i16, String[] strArr, int[] iArr);

    private static native int shouldRemuxing(String str, int i16, int i17, int i18, double d16, int i19);

    public static int shouldRemuxingVFS(String str, int i16, int i17, int i18, double d16, int i19) {
        return shouldRemuxing(w.a(str, false), i16, i17, i18, d16, i19);
    }

    public static void tagMP4CprtChpl(String str, String str2, byte[] bArr, boolean z16) {
        if (x8.K0(str) || x8.K0(str2)) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        byte[] bytes = str2.getBytes();
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bytes.length + 2);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        byteBufferAllocateDirect.put(new byte[]{21, -57});
        byteBufferAllocateDirect.put(bytes);
        byte[] bArrArray = byteBufferAllocateDirect.array();
        ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(2 + bArr.length);
        byteBufferAllocateDirect2.order(ByteOrder.nativeOrder());
        byteBufferAllocateDirect2.put(new byte[]{85, -60});
        byteBufferAllocateDirect2.put(bArr);
        byte[] bArrArray2 = byteBufferAllocateDirect2.array();
        tagMP4CprtChpl(w.a(str, false), bArrArray, bArrArray.length, bArrArray2, bArrArray2.length, z16);
        m2.j(TAG, "tagMP4CprtInfo used %sms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
    }

    private static native void tagMP4CprtChpl(String str, byte[] bArr, int i16, byte[] bArr2, int i17, boolean z16);

    public static void tagMP4Dscp(String str, byte[] bArr) {
        if (x8.K0(str) || bArr == null) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(2 + bArr.length);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        byteBufferAllocateDirect.put(new byte[]{85, -60});
        byteBufferAllocateDirect.put(bArr);
        byte[] bArrArray = byteBufferAllocateDirect.array();
        tagMP4Dscp(w.a(str, false), bArrArray, bArrArray.length);
        m2.j(TAG, "tagMP4Dscp used %sms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
    }

    private static native void tagMP4Dscp(String str, byte[] bArr, int i16);

    private static native void tagMP4RecordInfo(String str, byte[] bArr, int i16);

    public static void tagMp4RecordInfo(String str, String str2) {
        if (x8.K0(str) || x8.K0(str2)) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        byte[] bytes = str2.getBytes();
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(2 + bytes.length);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        byteBufferAllocateDirect.put(new byte[]{85, -60});
        byteBufferAllocateDirect.put(bytes);
        byte[] bArrArray = byteBufferAllocateDirect.array();
        tagMP4RecordInfo(w.a(str, false), bArrArray, bArrArray.length);
        m2.j(TAG, "tagMP4RecordInfo used %sms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
    }

    private static native int tagRotateVideo(String str, String str2, int i16);

    public static int tagRotateVideoVFS(String str, String str2, int i16) {
        return tagRotateVideo(w.a(str, false), w.a(str2, true), i16);
    }

    @Deprecated
    public static native int triggerEncode(int i16, int i17, boolean z16);

    public static native void writeAACData(int i16, ByteBuffer byteBuffer, int i17, long j16);

    @Deprecated
    public static void writeAACDataLock(int i16, ByteBuffer byteBuffer, int i17, long j16) {
        synchronized (MMSightLock) {
            writeAACData(i16, byteBuffer, i17, j16);
        }
    }

    public static native void writeAACDataWithADTS(int i16, ByteBuffer byteBuffer, int i17, long j16, int i18, int i19, int i26);

    @Deprecated
    public static void writeAACDataWithADTSLock(int i16, ByteBuffer byteBuffer, int i17, long j16, int i18, int i19, int i26) {
        synchronized (MMSightLock) {
            writeAACDataWithADTS(i16, byteBuffer, i17, j16, i18, i19, i26);
        }
    }

    public static native void writeDtsData(int i16, long j16);

    public static native void writeH264Data(int i16, ByteBuffer byteBuffer, int i17, long j16);

    @Deprecated
    public static void writeH264DataLock(int i16, ByteBuffer byteBuffer, int i17, long j16) {
        synchronized (MMSightLock) {
            writeH264Data(i16, byteBuffer, i17, j16);
        }
    }

    public static native void writeRGBDataForMMSight(int i16, Buffer buffer, int i17, int i18, boolean z16, boolean z17, int i19, int i26);

    @Deprecated
    public static native void writeYuvDataForMMSight(int i16, byte[] bArr, int i17, int i18, int i19, boolean z16, boolean z17, int i26, int i27);

    public static native void writeYuvDataForMMSightEncode(int i16, Buffer buffer, int i17, int i18);

    @Deprecated
    public static native void writeYuvDataForMMSightWithBuffer(int i16, Buffer buffer, int i17, int i18, boolean z16, boolean z17, int i19, int i26);

    @Deprecated
    public static int muxingLock(int i16, String str, int i17, int i18, int i19, int i26, long j16, String str2, float f16, int i27, int i28, int i29, int i36, int i37, float f17, int i38, byte[] bArr, int i39, boolean z16, boolean z17, boolean z18, boolean z19, boolean z26) {
        int iMuxing;
        synchronized (MMSightLock) {
            boolean z27 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            iMuxing = muxing(i16, w.a(str, false), i17, i18, i19, i26, j16, w.a(str2, true), f16, i27, i28, i29, i36, i37, f17, i38, bArr, i39, z16, z17, z26, c.g());
            c.f(iMuxing, jElapsedRealtime);
        }
        return iMuxing;
    }

    public static String getSimpleMp4InfoVFS(String str, boolean z16) {
        boolean zA = n.a();
        if (str == null) {
            return null;
        }
        return getSimpleMp4Info(w.a(str, false), zA);
    }

    @Deprecated
    public static int initDataBufferForMMSightLock(int i16, int i17, int i18, int i19, int i26, float f16, int i27, int i28, int i29, int i36, float f17, int i37, boolean z16, boolean z17, int i38, boolean z18) {
        int iInitDataBufferForMMSight;
        synchronized (MMSightLock) {
            iInitDataBufferForMMSight = initDataBufferForMMSight(i16, i17, i18, i19, i26, f16, i27, i28, i29, i36, f17, i37, z16, z17, i38, z18, c.b(), c.c(z17, false), true, false);
        }
        return iInitDataBufferForMMSight;
    }
}
