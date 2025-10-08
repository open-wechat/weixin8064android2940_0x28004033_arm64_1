package d8;

import com.tencent.mapsdk.internal.km;
import com.tencent.wcdb.FileUtils;

/* loaded from: classes15.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f208689a = {1, 2, 3, 6};

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f208690b = {48000, 44100, 32000};

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f208691c = {24000, 22050, 16000};

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f208692d = {2, 1, 2, 3, 3, 4, 4, 5};

    /* renamed from: e, reason: collision with root package name */
    public static final int[] f208693e = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, km.f31538e, 384, FileUtils.S_IRWXU, 512, 576, 640};

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f208694f = {69, 87, 104, 121, 139, 174, 208, 243, 278, u51.p.CTRL_INDEX, 417, 487, com.tencent.mm.plugin.appbrand.jsapi.lab.d.CTRL_INDEX, 696, 835, 975, 1114, com.tencent.mm.plugin.appbrand.ad.jsapi.e.CTRL_INDEX, 1393};

    public static int a(int i16, int i17) {
        int i18 = i17 / 2;
        if (i16 < 0 || i16 >= 3 || i17 < 0 || i18 >= 19) {
            return -1;
        }
        int i19 = f208690b[i16];
        if (i19 == 44100) {
            return (f208694f[i18] + (i17 % 2)) * 2;
        }
        int i26 = f208693e[i18];
        return i19 == 32000 ? i26 * 6 : i26 * 4;
    }
}
