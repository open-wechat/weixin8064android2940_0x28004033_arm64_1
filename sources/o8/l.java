package o8;

import android.media.MediaCodecInfo;
import android.util.SparseIntArray;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import com.tencent.tmassistantsdk.downloadservice.Downloads;
import j9.d0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes13.dex */
public abstract class l {

    /* renamed from: d, reason: collision with root package name */
    public static final SparseIntArray f317286d;

    /* renamed from: e, reason: collision with root package name */
    public static final SparseIntArray f317287e;

    /* renamed from: f, reason: collision with root package name */
    public static final Map f317288f;

    /* renamed from: a, reason: collision with root package name */
    public static final a f317283a = new a("OMX.google.raw.decoder", null, null, false, false);

    /* renamed from: b, reason: collision with root package name */
    public static final Pattern f317284b = Pattern.compile("^\\D?(\\d+)$");

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f317285c = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public static int f317289g = -1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f317286d = sparseIntArray;
        sparseIntArray.put(66, 1);
        sparseIntArray.put(77, 2);
        sparseIntArray.put(88, 4);
        sparseIntArray.put(100, 8);
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        f317287e = sparseIntArray2;
        sparseIntArray2.put(10, 1);
        sparseIntArray2.put(11, 4);
        sparseIntArray2.put(12, 8);
        sparseIntArray2.put(13, 16);
        sparseIntArray2.put(20, 32);
        sparseIntArray2.put(21, 64);
        sparseIntArray2.put(22, 128);
        sparseIntArray2.put(30, 256);
        sparseIntArray2.put(31, 512);
        sparseIntArray2.put(32, 1024);
        sparseIntArray2.put(40, 2048);
        sparseIntArray2.put(41, 4096);
        sparseIntArray2.put(42, 8192);
        sparseIntArray2.put(50, 16384);
        sparseIntArray2.put(51, 32768);
        sparseIntArray2.put(52, 65536);
        HashMap map = new HashMap();
        f317288f = map;
        map.put("L30", 1);
        map.put("L60", 4);
        map.put("L63", 16);
        map.put("L90", 64);
        map.put("L93", 256);
        map.put("L120", 1024);
        map.put("L123", 4096);
        map.put("L150", 16384);
        map.put("L153", 65536);
        map.put("L156", 262144);
        map.put("L180", 1048576);
        map.put("L183", 4194304);
        map.put("L186", Integer.valueOf(TPMediaCodecProfileLevel.HEVCMainTierLevel62));
        map.put("H30", 2);
        map.put("H60", 8);
        map.put("H63", 32);
        map.put("H90", 128);
        map.put("H93", 512);
        map.put("H120", 2048);
        map.put("H123", 8192);
        map.put("H150", 32768);
        map.put("H153", 131072);
        map.put("H156", 524288);
        map.put("H180", 2097152);
        map.put("H183", 8388608);
        map.put("H186", Integer.valueOf(TPMediaCodecProfileLevel.HEVCHighTierLevel62));
    }

    public static void a(List list) {
        if (d0.f278579a < 26) {
            if (list.size() <= 1 || !"OMX.MTK.AUDIO.DECODER.RAW".equals(((a) list.get(0)).f317255a)) {
                return;
            }
            for (int i16 = 1; i16 < list.size(); i16++) {
                a aVar = (a) list.get(i16);
                if ("OMX.google.raw.decoder".equals(aVar.f317255a)) {
                    list.remove(i16);
                    list.add(0, aVar);
                    return;
                }
            }
        }
    }

    public static a b(String str, boolean z16) {
        List listUnmodifiableList;
        synchronized (l.class) {
            g gVar = new g(str, z16);
            HashMap map = f317285c;
            listUnmodifiableList = (List) map.get(gVar);
            if (listUnmodifiableList == null) {
                int i16 = d0.f278579a;
                List listC = c(gVar, i16 >= 21 ? new k(z16) : new j(null));
                if (z16 && ((ArrayList) listC).isEmpty() && 21 <= i16 && i16 <= 23) {
                    listC = c(gVar, new j(null));
                    ArrayList arrayList = (ArrayList) listC;
                    if (!arrayList.isEmpty()) {
                        String str2 = ((a) arrayList.get(0)).f317255a;
                    }
                }
                a(listC);
                listUnmodifiableList = Collections.unmodifiableList(listC);
                map.put(gVar, listUnmodifiableList);
            }
        }
        if (listUnmodifiableList.isEmpty()) {
            return null;
        }
        return (a) listUnmodifiableList.get(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List c(o8.g r20, o8.i r21) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 257
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o8.l.c(o8.g, o8.i):java.util.List");
    }

    public static boolean d(MediaCodecInfo mediaCodecInfo, String str, boolean z16) {
        if (mediaCodecInfo.isEncoder() || (!z16 && str.endsWith(".secure"))) {
            return false;
        }
        int i16 = d0.f278579a;
        if (i16 < 21 && ("CIPAACDecoder".equals(str) || "CIPMP3Decoder".equals(str) || "CIPVorbisDecoder".equals(str) || "CIPAMRNBDecoder".equals(str) || "AACDecoder".equals(str) || "MP3Decoder".equals(str))) {
            return false;
        }
        if (i16 < 18 && "OMX.SEC.MP3.Decoder".equals(str)) {
            return false;
        }
        if (i16 < 18 && "OMX.MTK.AUDIO.DECODER.AAC".equals(str)) {
            String str2 = d0.f278580b;
            if ("a70".equals(str2) || ("Xiaomi".equals(d0.f278581c) && str2.startsWith("HM"))) {
                return false;
            }
        }
        if (i16 == 16 && "OMX.qcom.audio.decoder.mp3".equals(str)) {
            String str3 = d0.f278580b;
            if ("dlxu".equals(str3) || "protou".equals(str3) || "ville".equals(str3) || "villeplus".equals(str3) || "villec2".equals(str3) || str3.startsWith("gee") || "C6602".equals(str3) || "C6603".equals(str3) || "C6606".equals(str3) || "C6616".equals(str3) || "L36h".equals(str3) || "SO-02E".equals(str3)) {
                return false;
            }
        }
        if (i16 == 16 && "OMX.qcom.audio.decoder.aac".equals(str)) {
            String str4 = d0.f278580b;
            if ("C1504".equals(str4) || "C1505".equals(str4) || "C1604".equals(str4) || "C1605".equals(str4)) {
                return false;
            }
        }
        if (i16 < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && d0.f278581c.equals("samsung"))) {
            String str5 = d0.f278580b;
            if (str5.startsWith("zeroflte") || str5.startsWith("zerolte") || str5.startsWith("zenlte") || str5.equals("SC-05G") || str5.equals("marinelteatt") || str5.equals("404SC") || str5.equals("SC-04G") || str5.equals("SCV31")) {
                return false;
            }
        }
        if (i16 <= 19 && "OMX.SEC.vp8.dec".equals(str) && "samsung".equals(d0.f278581c)) {
            String str6 = d0.f278580b;
            if (str6.startsWith("d2") || str6.startsWith("serrano") || str6.startsWith("jflte") || str6.startsWith("santos") || str6.startsWith("t0")) {
                return false;
            }
        }
        return (i16 <= 19 && d0.f278580b.startsWith("jflte") && "OMX.qcom.video.decoder.vp8".equals(str)) ? false : true;
    }

    public static int e() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        int i16;
        if (f317289g == -1) {
            int iMax = 0;
            a aVarB = b("video/avc", false);
            if (aVarB != null) {
                MediaCodecInfo.CodecCapabilities codecCapabilities = aVarB.f317260f;
                if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                    codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                }
                int length = codecProfileLevelArr.length;
                int iMax2 = 0;
                while (iMax < length) {
                    int i17 = codecProfileLevelArr[iMax].level;
                    if (i17 != 1 && i17 != 2) {
                        switch (i17) {
                            case 8:
                            case 16:
                            case 32:
                                i16 = 101376;
                                break;
                            case 64:
                                i16 = 202752;
                                break;
                            case 128:
                            case 256:
                                i16 = 414720;
                                break;
                            case 512:
                                i16 = Downloads.SPLIT_RANGE_SIZE_NET;
                                break;
                            case 1024:
                                i16 = 1310720;
                                break;
                            case 2048:
                            case 4096:
                                i16 = 2097152;
                                break;
                            case 8192:
                                i16 = 2228224;
                                break;
                            case 16384:
                                i16 = 5652480;
                                break;
                            case 32768:
                            case 65536:
                                i16 = 9437184;
                                break;
                            default:
                                i16 = -1;
                                break;
                        }
                    } else {
                        i16 = 25344;
                    }
                    iMax2 = Math.max(i16, iMax2);
                    iMax++;
                }
                iMax = Math.max(iMax2, d0.f278579a >= 21 ? 345600 : 172800);
            }
            f317289g = iMax;
        }
        return f317289g;
    }
}
