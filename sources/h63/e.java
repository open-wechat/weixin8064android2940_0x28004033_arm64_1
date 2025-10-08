package h63;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public abstract class e {

    /* renamed from: a */
    public static final String[] f259332a = {"OMX.qcom.", "OMX.Exynos.", "OMX.hisi"};

    public static boolean a(String str) {
        String str2;
        try {
            MediaCodecInfo[] codecInfos = new MediaCodecList(1).getCodecInfos();
            int length = codecInfos.length;
            ArrayList arrayList = new ArrayList();
            for (int i16 = 0; i16 < length; i16++) {
                String[] supportedTypes = codecInfos[i16].getSupportedTypes();
                int i17 = 0;
                while (true) {
                    if (i17 >= supportedTypes.length) {
                        str2 = "";
                        break;
                    }
                    str2 = supportedTypes[i17];
                    if (!x8.K0(str2) && str2.contains(str)) {
                        break;
                    }
                    i17++;
                }
                if (!x8.K0(str2)) {
                    arrayList.add(Integer.valueOf(i16));
                }
            }
            return !arrayList.isEmpty();
        } catch (Exception e16) {
            m2.n("MicroMsg.MediaCodecUtil", e16, "isSupportHevc error", new Object[0]);
            return false;
        }
    }

    public static String b(MediaCodecInfo mediaCodecInfo) {
        for (String str : mediaCodecInfo.getSupportedTypes()) {
            if (!x8.K0(str) && str.contains("hevc")) {
                return str;
            }
        }
        return "";
    }

    public static String c() {
        try {
            boolean z16 = x8.f182599a;
            System.currentTimeMillis();
            return eo.h.c(21) ? d() : e();
        } catch (Exception e16) {
            m2.n("MicroMsg.MediaCodecUtil", e16, "report hevc info error %s", e16.toString());
            return "";
        } catch (Throwable th6) {
            m2.n("MicroMsg.MediaCodecUtil", th6, "report hevc info error %s", th6.toString());
            return "";
        }
    }

    public static String d() {
        ArrayList arrayList;
        int i16;
        long j16;
        int i17;
        int i18;
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        MediaCodecInfo[] codecInfos = new MediaCodecList(1).getCodecInfos();
        int length = codecInfos.length;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i19 = 0;
        for (int i26 = 0; i26 < length; i26++) {
            String strB = b(codecInfos[i26]);
            if (!x8.K0(strB)) {
                arrayList2.add(Integer.valueOf(i26));
                arrayList3.add(strB);
            }
        }
        if (arrayList2.isEmpty()) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        StringBuilder sb7 = new StringBuilder();
        boolean z17 = false;
        boolean zIsEncoder = false;
        boolean z18 = false;
        boolean z19 = false;
        int iMax = 0;
        int iMax2 = 0;
        int iMax3 = 0;
        int i27 = 0;
        int i28 = 0;
        int iMax4 = 0;
        int iMax5 = 0;
        int iMax6 = 0;
        while (i19 < arrayList2.size()) {
            int iIntValue = ((Integer) arrayList2.get(i19)).intValue();
            String str = (String) arrayList3.get(i19);
            zIsEncoder = codecInfos[iIntValue].isEncoder();
            boolean z26 = !codecInfos[iIntValue].isEncoder();
            ArrayList arrayList4 = arrayList2;
            MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfos[iIntValue].getCapabilitiesForType(str);
            if (capabilitiesForType != null) {
                MediaCodecInfo.VideoCapabilities videoCapabilities = capabilitiesForType.getVideoCapabilities();
                if (videoCapabilities != null) {
                    iMax = Math.max(((Integer) videoCapabilities.getBitrateRange().getLower()).intValue(), iMax);
                    iMax2 = Math.max(((Integer) videoCapabilities.getBitrateRange().getUpper()).intValue(), iMax2);
                    iMax3 = Math.max(((Integer) videoCapabilities.getSupportedFrameRates().getLower()).intValue(), iMax3);
                    arrayList = arrayList3;
                    int iMax7 = Math.max(((Integer) videoCapabilities.getSupportedFrameRates().getUpper()).intValue(), i27);
                    int iMax8 = Math.max(((Integer) videoCapabilities.getSupportedWidths().getLower()).intValue(), i28);
                    iMax4 = Math.max(((Integer) videoCapabilities.getSupportedWidths().getUpper()).intValue(), iMax4);
                    iMax5 = Math.max(((Integer) videoCapabilities.getSupportedHeights().getLower()).intValue(), iMax5);
                    iMax6 = Math.max(((Integer) videoCapabilities.getSupportedHeights().getUpper()).intValue(), iMax6);
                    i16 = iMax7;
                    i18 = iMax8;
                    j16 = jElapsedRealtime;
                } else {
                    arrayList = arrayList3;
                    i16 = i27;
                    i18 = i28;
                    j16 = jElapsedRealtime;
                }
                sb6.append(codecInfos[iIntValue].getName());
                sb6.append("|");
                i17 = i18;
                z18 = true;
            } else {
                arrayList = arrayList3;
                i16 = i27;
                j16 = jElapsedRealtime;
                sb7.append(codecInfos[iIntValue].getName());
                sb7.append("|");
                i17 = i28;
                z19 = true;
            }
            i19++;
            z17 = z26;
            arrayList2 = arrayList4;
            long j17 = j16;
            i28 = i17;
            i27 = i16;
            jElapsedRealtime = j17;
            arrayList3 = arrayList;
        }
        int i29 = i27;
        int i36 = i28;
        int i37 = iMax4;
        long j18 = jElapsedRealtime;
        int i38 = iMax6;
        StringBuilder sb8 = new StringBuilder("1,");
        if (z17 && zIsEncoder) {
            sb8.append("3,");
        } else if (zIsEncoder) {
            sb8.append("2,");
        } else {
            sb8.append("1,");
        }
        if (z18 && z19) {
            sb8.append("3,");
        } else if (z19) {
            sb8.append("2,");
        } else {
            sb8.append("1,");
        }
        sb8.append(sb6.toString());
        sb8.append(",");
        sb8.append(sb7.toString());
        sb8.append(",");
        sb8.append(iMax);
        sb8.append(",");
        sb8.append(iMax2);
        sb8.append(",");
        sb8.append(iMax3);
        sb8.append(",");
        sb8.append(i29);
        sb8.append(",");
        sb8.append(i36);
        sb8.append(",");
        sb8.append(i37);
        sb8.append(",");
        sb8.append(iMax5);
        sb8.append(",");
        sb8.append(i38);
        String string = sb8.toString();
        m2.j("MicroMsg.MediaCodecUtil", "high api 21 cost[%d] hevc info %s", Long.valueOf(SystemClock.elapsedRealtime() - j18), string);
        return string;
    }

    public static String e() {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int codecCount = MediaCodecList.getCodecCount();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i16 = 0;
        for (int i17 = 0; i17 < codecCount; i17++) {
            String strB = b(MediaCodecList.getCodecInfoAt(i17));
            if (!x8.K0(strB)) {
                arrayList.add(Integer.valueOf(i17));
                arrayList2.add(strB);
            }
        }
        if (arrayList.isEmpty()) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        StringBuilder sb7 = new StringBuilder();
        boolean z17 = false;
        boolean z18 = false;
        boolean z19 = false;
        boolean z26 = false;
        while (i16 < arrayList.size()) {
            int iIntValue = ((Integer) arrayList.get(i16)).intValue();
            String str = (String) arrayList2.get(i16);
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(iIntValue);
            boolean zIsEncoder = codecInfoAt.isEncoder();
            boolean z27 = !codecInfoAt.isEncoder();
            if (codecInfoAt.getCapabilitiesForType(str) != null) {
                sb6.append(codecInfoAt.getName());
                sb6.append("|");
                z19 = true;
            } else {
                sb7.append(codecInfoAt.getName());
                sb7.append("|");
                z26 = true;
            }
            i16++;
            z18 = zIsEncoder;
            z17 = z27;
        }
        StringBuilder sb8 = new StringBuilder("1,");
        if (z17 && z18) {
            sb8.append("3,");
        } else if (z18) {
            sb8.append("2,");
        } else {
            sb8.append("1,");
        }
        if (z19 && z26) {
            sb8.append("3,");
        } else if (z26) {
            sb8.append("2,");
        } else {
            sb8.append("1,");
        }
        sb8.append(sb6.toString());
        sb8.append(",");
        sb8.append(sb7.toString());
        String string = sb8.toString();
        m2.j("MicroMsg.MediaCodecUtil", "below api 21 cost[%d] hevc info %s", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), string);
        return string;
    }

    public static boolean f() {
        try {
            if (!eo.h.c(21)) {
                return false;
            }
            MediaCodecInfo[] codecInfos = new MediaCodecList(1).getCodecInfos();
            int length = codecInfos.length;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i16 = 0; i16 < length; i16++) {
                MediaCodecInfo mediaCodecInfo = codecInfos[i16];
                if (!mediaCodecInfo.isEncoder()) {
                    MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType("video/dolby-vision");
                    String str = "";
                    if (capabilitiesForType != null && !capabilitiesForType.isFeatureRequired("secure-playback") && !capabilitiesForType.isFeatureRequired("tunneled-playback")) {
                        String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                        int i17 = 0;
                        while (true) {
                            if (i17 >= supportedTypes.length) {
                                break;
                            }
                            String str2 = supportedTypes[i17];
                            if (!x8.K0(str2) && str2.contains("dolby")) {
                                str = str2;
                                break;
                            }
                            i17++;
                        }
                    }
                    if (!x8.K0(str)) {
                        arrayList.add(Integer.valueOf(i16));
                        arrayList2.add(str);
                    }
                }
            }
            return !arrayList.isEmpty();
        } catch (Exception e16) {
            m2.n("MicroMsg.MediaCodecUtil", e16, "isSupportHevc error", new Object[0]);
            return false;
        }
    }

    public static boolean g() {
        try {
            if (!eo.h.c(21)) {
                return false;
            }
            MediaCodecInfo[] codecInfos = new MediaCodecList(1).getCodecInfos();
            int length = codecInfos.length;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i16 = 0; i16 < length; i16++) {
                String strB = b(codecInfos[i16]);
                if (!x8.K0(strB)) {
                    arrayList.add(Integer.valueOf(i16));
                    arrayList2.add(strB);
                }
            }
            return !arrayList.isEmpty();
        } catch (Exception e16) {
            m2.n("MicroMsg.MediaCodecUtil", e16, "isSupportHevc error", new Object[0]);
            return false;
        }
    }
}
