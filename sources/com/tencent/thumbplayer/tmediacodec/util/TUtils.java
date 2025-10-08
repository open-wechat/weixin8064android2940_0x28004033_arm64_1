package com.tencent.thumbplayer.tmediacodec.util;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.view.Surface;
import com.tencent.thumbplayer.tmediacodec.codec.FormatWrapper;
import com.tencent.thumbplayer.tmediacodec.codec.ReuseCodecWrapper;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes13.dex */
public final class TUtils {
    public static final String CSD_0 = "csd-0";
    public static final String CSD_1 = "csd-1";
    public static final String CSD_2 = "csd-2";
    public static final String[] CSD_INDEX_ARRAY = {CSD_0, CSD_1, CSD_2};
    public static final String TAG = "TUtils";
    private static final Set<String> sBlackDevices;
    private static boolean sDeviceNeedsSetOutputSurfaceWorkaround;
    private static boolean sEvaluatedDeviceNeedsSetOutputSurfaceWorkaround;

    static {
        HashSet hashSet = new HashSet();
        sBlackDevices = hashSet;
        hashSet.add("1601");
        hashSet.add("1713");
        hashSet.add("1714");
        hashSet.add("A10-70F");
        hashSet.add("A10-70L");
        hashSet.add("A1601");
        hashSet.add("A2016a40");
        hashSet.add("A7000-a");
        hashSet.add("A7000plus");
        hashSet.add("A7010a48");
        hashSet.add("A7020a48");
        hashSet.add("AquaPowerM");
        hashSet.add("ASUS_X00AD_2");
        hashSet.add("Aura_Note_2");
        hashSet.add("BLACK-1X");
        hashSet.add("BRAVIA_ATV2");
        hashSet.add("BRAVIA_ATV3_4K");
        hashSet.add("C1");
        hashSet.add("ComioS1");
        hashSet.add("CP8676_I02");
        hashSet.add("CPH1609");
        hashSet.add("CPY83_I00");
        hashSet.add("cv1");
        hashSet.add("cv3");
        hashSet.add("deb");
        hashSet.add("E5643");
        hashSet.add("ELUGA_A3_Pro");
        hashSet.add("ELUGA_Note");
        hashSet.add("ELUGA_Prim");
        hashSet.add("ELUGA_Ray_X");
        hashSet.add("EverStar_S");
        hashSet.add("F3111");
        hashSet.add("F3113");
        hashSet.add("F3116");
        hashSet.add("F3211");
        hashSet.add("F3213");
        hashSet.add("F3215");
        hashSet.add("F3311");
        hashSet.add("flo");
        hashSet.add("fugu");
        hashSet.add("GiONEE_CBL7513");
        hashSet.add("GiONEE_GBL7319");
        hashSet.add("GIONEE_GBL7360");
        hashSet.add("GIONEE_SWW1609");
        hashSet.add("GIONEE_SWW1627");
        hashSet.add("GIONEE_SWW1631");
        hashSet.add("GIONEE_WBL5708");
        hashSet.add("GIONEE_WBL7365");
        hashSet.add("GIONEE_WBL7519");
        hashSet.add("griffin");
        hashSet.add("htc_e56ml_dtul");
        hashSet.add("hwALE-H");
        hashSet.add("HWBLN-H");
        hashSet.add("HWCAM-H");
        hashSet.add("HWVNS-H");
        hashSet.add("HWWAS-H");
        hashSet.add("i9031");
        hashSet.add("iball8735_9806");
        hashSet.add("Infinix-X572");
        hashSet.add("iris60");
        hashSet.add("itel_S41");
        hashSet.add("j2xlteins");
        hashSet.add("JGZ");
        hashSet.add("K50a40");
        hashSet.add("kate");
        hashSet.add("l5460");
        hashSet.add("le_x6");
        hashSet.add("LS-5017");
        hashSet.add("M5c");
        hashSet.add("manning");
        hashSet.add("marino_f");
        hashSet.add("MEIZU_M5");
        hashSet.add("mh");
        hashSet.add("mido");
        hashSet.add("c");
        hashSet.add("namath");
        hashSet.add("nicklaus_f");
        hashSet.add("NX541J");
        hashSet.add("NX573J");
        hashSet.add("OnePlus5T");
        hashSet.add("p212");
        hashSet.add("P681");
        hashSet.add("P85");
        hashSet.add("panell_d");
        hashSet.add("panell_dl");
        hashSet.add("panell_ds");
        hashSet.add("panell_dt");
        hashSet.add("PB2-670M");
        hashSet.add("PGN528");
        hashSet.add("PGN610");
        hashSet.add("PGN611");
        hashSet.add("Phantom6");
        hashSet.add("Pixi4-7_3G");
        hashSet.add("Pixi5-10_4G");
        hashSet.add("PLE");
        hashSet.add("PRO7S");
        hashSet.add("Q350");
        hashSet.add("Q4260");
        hashSet.add("Q427");
        hashSet.add("Q4310");
        hashSet.add("Q5");
        hashSet.add("QM16XE_U");
        hashSet.add("QX1");
        hashSet.add("santoni");
        hashSet.add("Slate_Pro");
        hashSet.add("SVP-DTV15");
        hashSet.add("s905x018");
        hashSet.add("taido_row");
        hashSet.add("TB3-730F");
        hashSet.add("TB3-730X");
        hashSet.add("TB3-850F");
        hashSet.add("TB3-850M");
        hashSet.add("tcl_eu");
        hashSet.add("V1");
        hashSet.add("V23GB");
        hashSet.add("V5");
        hashSet.add("vernee_M5");
        hashSet.add("watson");
        hashSet.add("whyred");
        hashSet.add("woods_f");
        hashSet.add("woods_fn");
        hashSet.add("X3_HK");
        hashSet.add("XE2X");
        hashSet.add("XT1663");
        hashSet.add("Z12_PRO");
        hashSet.add("Z80");
    }

    public static int ceilDivide(int i16, int i17) {
        return ((i16 + i17) - 1) / i17;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0070 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0075 A[Catch: all -> 0x0096, TryCatch #0 {, blocks: (B:4:0x0005, B:6:0x0009, B:8:0x0014, B:41:0x0077, B:43:0x007d, B:44:0x0090, B:9:0x0018, B:11:0x001e, B:13:0x0026, B:16:0x002c, B:18:0x0034, B:19:0x0036, B:40:0x0075, B:26:0x004f, B:29:0x0059, B:32:0x0063, B:45:0x0092), top: B:51:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean codecNeedsSetOutputSurfaceWorkaround() {
        /*
            java.lang.String r0 = "deviceNeedsSetOutputSurfaceWorkaround:"
            java.lang.Class<com.tencent.thumbplayer.tmediacodec.util.TUtils> r1 = com.tencent.thumbplayer.tmediacodec.util.TUtils.class
            monitor-enter(r1)
            boolean r2 = com.tencent.thumbplayer.tmediacodec.util.TUtils.sEvaluatedDeviceNeedsSetOutputSurfaceWorkaround     // Catch: java.lang.Throwable -> L96
            if (r2 != 0) goto L92
            java.lang.String r2 = "dangal"
            java.lang.String r3 = android.os.Build.DEVICE     // Catch: java.lang.Throwable -> L96
            boolean r2 = r2.equals(r3)     // Catch: java.lang.Throwable -> L96
            r4 = 1
            if (r2 == 0) goto L18
            com.tencent.thumbplayer.tmediacodec.util.TUtils.sDeviceNeedsSetOutputSurfaceWorkaround = r4     // Catch: java.lang.Throwable -> L96
            goto L77
        L18:
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L96
            r5 = 27
            if (r2 > r5) goto L29
            java.lang.String r6 = "HWEML"
            boolean r6 = r6.equals(r3)     // Catch: java.lang.Throwable -> L96
            if (r6 == 0) goto L29
            com.tencent.thumbplayer.tmediacodec.util.TUtils.sDeviceNeedsSetOutputSurfaceWorkaround = r4     // Catch: java.lang.Throwable -> L96
            goto L77
        L29:
            if (r2 < r5) goto L2c
            goto L77
        L2c:
            java.util.Set<java.lang.String> r2 = com.tencent.thumbplayer.tmediacodec.util.TUtils.sBlackDevices     // Catch: java.lang.Throwable -> L96
            boolean r2 = r2.contains(r3)     // Catch: java.lang.Throwable -> L96
            if (r2 == 0) goto L36
            com.tencent.thumbplayer.tmediacodec.util.TUtils.sDeviceNeedsSetOutputSurfaceWorkaround = r4     // Catch: java.lang.Throwable -> L96
        L36:
            java.lang.String r2 = com.tencent.thumbplayer.core.common.TPSystemInfo.getDeviceName()     // Catch: java.lang.Throwable -> L96
            int r3 = r2.hashCode()     // Catch: java.lang.Throwable -> L96
            r5 = -594534941(0xffffffffdc901de3, float:-3.2452206E17)
            r6 = 2
            if (r3 == r5) goto L63
            r5 = 2006354(0x1e9d52, float:2.811501E-39)
            if (r3 == r5) goto L59
            r5 = 2006367(0x1e9d5f, float:2.811519E-39)
            if (r3 == r5) goto L4f
            goto L6d
        L4f:
            java.lang.String r3 = "AFTN"
            boolean r2 = r2.equals(r3)     // Catch: java.lang.Throwable -> L96
            if (r2 == 0) goto L6d
            r2 = r4
            goto L6e
        L59:
            java.lang.String r3 = "AFTA"
            boolean r2 = r2.equals(r3)     // Catch: java.lang.Throwable -> L96
            if (r2 == 0) goto L6d
            r2 = 0
            goto L6e
        L63:
            java.lang.String r3 = "JSN-L21"
            boolean r2 = r2.equals(r3)     // Catch: java.lang.Throwable -> L96
            if (r2 == 0) goto L6d
            r2 = r6
            goto L6e
        L6d:
            r2 = -1
        L6e:
            if (r2 == 0) goto L75
            if (r2 == r4) goto L75
            if (r2 == r6) goto L75
            goto L77
        L75:
            com.tencent.thumbplayer.tmediacodec.util.TUtils.sDeviceNeedsSetOutputSurfaceWorkaround = r4     // Catch: java.lang.Throwable -> L96
        L77:
            boolean r2 = com.tencent.thumbplayer.tmediacodec.util.LogUtils.isLogEnable()     // Catch: java.lang.Throwable -> L96
            if (r2 == 0) goto L90
            java.lang.String r2 = "TUtils"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L96
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L96
            boolean r0 = com.tencent.thumbplayer.tmediacodec.util.TUtils.sDeviceNeedsSetOutputSurfaceWorkaround     // Catch: java.lang.Throwable -> L96
            r3.append(r0)     // Catch: java.lang.Throwable -> L96
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> L96
            com.tencent.thumbplayer.tmediacodec.util.LogUtils.d(r2, r0)     // Catch: java.lang.Throwable -> L96
        L90:
            com.tencent.thumbplayer.tmediacodec.util.TUtils.sEvaluatedDeviceNeedsSetOutputSurfaceWorkaround = r4     // Catch: java.lang.Throwable -> L96
        L92:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L96
            boolean r0 = com.tencent.thumbplayer.tmediacodec.util.TUtils.sDeviceNeedsSetOutputSurfaceWorkaround
            return r0
        L96:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L96
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.thumbplayer.tmediacodec.util.TUtils.codecNeedsSetOutputSurfaceWorkaround():boolean");
    }

    public static String getCodeName(MediaCodec mediaCodec) {
        return mediaCodec.getName();
    }

    public static int getCodecMaxInputSize(String str, int i16, int i17) {
        return getCodecMaxInputSize(str, i16, i17, false);
    }

    public static ArrayList<byte[]> getCsdBuffers(MediaFormat mediaFormat) {
        ArrayList<byte[]> arrayList = new ArrayList<>();
        int i16 = 0;
        while (true) {
            String[] strArr = CSD_INDEX_ARRAY;
            if (i16 >= strArr.length) {
                return arrayList;
            }
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer(strArr[i16]);
            if (byteBuffer != null) {
                arrayList.add(byteBuffer.array());
            }
            i16++;
        }
    }

    public static int getMaxInputSize(ReuseCodecWrapper reuseCodecWrapper, FormatWrapper formatWrapper) {
        if (formatWrapper.maxInputSize == -1) {
            return getCodecMaxInputSize(formatWrapper.sampleMimeType, formatWrapper.width, formatWrapper.height, reuseCodecWrapper.mSecure);
        }
        int length = 0;
        for (int i16 = 0; i16 < formatWrapper.initializationData.size(); i16++) {
            length += formatWrapper.initializationData.get(i16).length;
        }
        return formatWrapper.maxInputSize + length;
    }

    public static String getSurfaceTextureName(Surface surface) {
        try {
            Field field = ReflectUtils.getField(Surface.class, "mName");
            field.setAccessible(true);
            return String.valueOf(field.get(surface));
        } catch (Throwable th6) {
            LogUtils.e(TAG, "getSurfaceTextureName failed", th6);
            return "";
        }
    }

    public static boolean isAdaptive(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return isAdaptiveV19(codecCapabilities);
    }

    private static boolean isAdaptiveV19(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    public static boolean isSecure(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return isSecureV21(codecCapabilities);
    }

    private static boolean isSecureV21(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    public static boolean isVideo(String str) {
        return str.contains("video");
    }

    public static void setCsdBuffers(MediaFormat mediaFormat, List list) {
        for (int i16 = 0; i16 < list.size(); i16++) {
            mediaFormat.setByteBuffer("csd-" + i16, ByteBuffer.wrap((byte[]) list.get(i16)));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int getCodecMaxInputSize(java.lang.String r5, int r6, int r7, boolean r8) {
        /*
            r0 = -1
            if (r6 == r0) goto Lab
            if (r7 != r0) goto L7
            goto Lab
        L7:
            r5.getClass()
            int r1 = r5.hashCode()
            r2 = 4
            r3 = 3
            r4 = 2
            switch(r1) {
                case -1664118616: goto L52;
                case -1662541442: goto L46;
                case 1187890754: goto L3a;
                case 1331836730: goto L2e;
                case 1599127256: goto L22;
                case 1599127257: goto L16;
                default: goto L14;
            }
        L14:
            r5 = r0
            goto L5d
        L16:
            java.lang.String r1 = "video/x-vnd.on2.vp9"
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L20
            goto L14
        L20:
            r5 = 5
            goto L5d
        L22:
            java.lang.String r1 = "video/x-vnd.on2.vp8"
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L2c
            goto L14
        L2c:
            r5 = r2
            goto L5d
        L2e:
            java.lang.String r1 = "video/avc"
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L38
            goto L14
        L38:
            r5 = r3
            goto L5d
        L3a:
            java.lang.String r1 = "video/mp4v-es"
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L44
            goto L14
        L44:
            r5 = r4
            goto L5d
        L46:
            java.lang.String r1 = "video/hevc"
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L50
            goto L14
        L50:
            r5 = 1
            goto L5d
        L52:
            java.lang.String r1 = "video/3gpp"
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L5c
            goto L14
        L5c:
            r5 = 0
        L5d:
            switch(r5) {
                case 0: goto La5;
                case 1: goto La3;
                case 2: goto La5;
                case 3: goto L61;
                case 4: goto La5;
                case 5: goto La3;
                default: goto L60;
            }
        L60:
            return r0
        L61:
            java.lang.String r5 = "BRAVIA 4K 2015"
            java.lang.String r1 = com.tencent.thumbplayer.core.common.TPSystemInfo.getDeviceName()
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto La2
            java.lang.String r5 = "Amazon"
            java.lang.String r1 = com.tencent.thumbplayer.core.common.TPSystemInfo.getDeviceManufacturer()
            boolean r5 = r5.equals(r1)
            if (r5 == 0) goto L94
            java.lang.String r5 = "KFSOWI"
            java.lang.String r1 = com.tencent.thumbplayer.core.common.TPSystemInfo.getDeviceName()
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto La2
            java.lang.String r5 = "AFTS"
            java.lang.String r1 = com.tencent.thumbplayer.core.common.TPSystemInfo.getDeviceName()
            boolean r5 = r5.equals(r1)
            if (r5 == 0) goto L94
            if (r8 == 0) goto L94
            goto La2
        L94:
            r5 = 16
            int r6 = ceilDivide(r6, r5)
            int r7 = ceilDivide(r7, r5)
            int r6 = r6 * r7
            int r6 = r6 * r5
            int r6 = r6 * r5
            goto La6
        La2:
            return r0
        La3:
            int r6 = r6 * r7
            goto La7
        La5:
            int r6 = r6 * r7
        La6:
            r2 = r4
        La7:
            int r6 = r6 * r3
            int r2 = r2 * r4
            int r6 = r6 / r2
            return r6
        Lab:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.thumbplayer.tmediacodec.util.TUtils.getCodecMaxInputSize(java.lang.String, int, int, boolean):int");
    }

    public static boolean isVideo(MediaFormat mediaFormat) {
        return isVideo(mediaFormat.getString("mime"));
    }
}
