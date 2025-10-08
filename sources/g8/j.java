package g8;

import com.tencent.mapsdk.internal.km;
import com.tencent.mm.plugin.appbrand.jsapi.nfc.r;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import com.tencent.wcdb.FileUtils;
import com.tencent.wxmm.v2helper;

/* loaded from: classes15.dex */
public final class j {

    /* renamed from: h, reason: collision with root package name */
    public static final String[] f236661h = {MimeTypes.AUDIO_MPEG_L1, MimeTypes.AUDIO_MPEG_L2, MimeTypes.AUDIO_MPEG};

    /* renamed from: i, reason: collision with root package name */
    public static final int[] f236662i = {44100, 48000, 32000};

    /* renamed from: j, reason: collision with root package name */
    public static final int[] f236663j = {32, 64, 96, 128, 160, 192, 224, 256, 288, km.f31538e, r.CTRL_INDEX, 384, v2helper.EMethodEhanceHeadsetEC, FileUtils.S_IRWXU};

    /* renamed from: k, reason: collision with root package name */
    public static final int[] f236664k = {32, 48, 56, 64, 80, 96, 112, 128, 144, 160, 176, 192, 224, 256};

    /* renamed from: l, reason: collision with root package name */
    public static final int[] f236665l = {32, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, km.f31538e, 384};

    /* renamed from: m, reason: collision with root package name */
    public static final int[] f236666m = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, km.f31538e};

    /* renamed from: n, reason: collision with root package name */
    public static final int[] f236667n = {8, 16, 24, 32, 40, 48, 56, 64, 80, 96, 112, 128, 144, 160};

    /* renamed from: a, reason: collision with root package name */
    public int f236668a;

    /* renamed from: b, reason: collision with root package name */
    public String f236669b;

    /* renamed from: c, reason: collision with root package name */
    public int f236670c;

    /* renamed from: d, reason: collision with root package name */
    public int f236671d;

    /* renamed from: e, reason: collision with root package name */
    public int f236672e;

    /* renamed from: f, reason: collision with root package name */
    public int f236673f;

    /* renamed from: g, reason: collision with root package name */
    public int f236674g;

    public static int a(int i16) {
        int i17;
        int i18;
        int i19;
        int i26;
        if ((i16 & (-2097152)) != -2097152 || (i17 = (i16 >>> 19) & 3) == 1 || (i18 = (i16 >>> 17) & 3) == 0 || (i19 = (i16 >>> 12) & 15) == 0 || i19 == 15 || (i26 = (i16 >>> 10) & 3) == 3) {
            return -1;
        }
        int i27 = f236662i[i26];
        if (i17 == 2) {
            i27 /= 2;
        } else if (i17 == 0) {
            i27 /= 4;
        }
        int i28 = (i16 >>> 9) & 1;
        if (i18 == 3) {
            return ((((i17 == 3 ? f236663j[i19 - 1] : f236664k[i19 - 1]) * 12000) / i27) + i28) * 4;
        }
        int i29 = i17 == 3 ? i18 == 2 ? f236665l[i19 - 1] : f236666m[i19 - 1] : f236667n[i19 - 1];
        if (i17 == 3) {
            return ((i29 * 144000) / i27) + i28;
        }
        return (((i18 == 1 ? 72000 : 144000) * i29) / i27) + i28;
    }

    public static boolean b(int i16, j jVar) {
        int i17;
        int i18;
        int i19;
        int i26;
        int i27;
        int i28;
        int i29;
        int i36;
        if ((i16 & (-2097152)) != -2097152 || (i17 = (i16 >>> 19) & 3) == 1 || (i18 = (i16 >>> 17) & 3) == 0 || (i19 = (i16 >>> 12) & 15) == 0 || i19 == 15 || (i26 = (i16 >>> 10) & 3) == 3) {
            return false;
        }
        int i37 = f236662i[i26];
        if (i17 == 2) {
            i37 /= 2;
        } else if (i17 == 0) {
            i37 /= 4;
        }
        int i38 = (i16 >>> 9) & 1;
        if (i18 == 3) {
            i27 = i17 == 3 ? f236663j[i19 - 1] : f236664k[i19 - 1];
            i29 = (((i27 * 12000) / i37) + i38) * 4;
            i36 = 384;
        } else {
            int i39 = a51.e.CTRL_INDEX;
            if (i17 == 3) {
                i27 = i18 == 2 ? f236665l[i19 - 1] : f236666m[i19 - 1];
                i28 = (144000 * i27) / i37;
            } else {
                i27 = f236667n[i19 - 1];
                if (i18 == 1) {
                    i39 = 576;
                }
                i28 = ((i18 == 1 ? 72000 : 144000) * i27) / i37;
            }
            i29 = i28 + i38;
            i36 = i39;
        }
        String str = f236661h[3 - i18];
        int i46 = ((i16 >> 6) & 3) == 3 ? 1 : 2;
        jVar.f236668a = i17;
        jVar.f236669b = str;
        jVar.f236670c = i29;
        jVar.f236671d = i37;
        jVar.f236672e = i46;
        jVar.f236673f = i27 * 1000;
        jVar.f236674g = i36;
        return true;
    }
}
