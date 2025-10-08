package xm2;

import android.os.Build;
import com.tencent.mm.plugin.finder.storage.a20;
import java.util.Locale;

/* loaded from: classes9.dex */
public final class e5 {

    /* renamed from: a */
    public static final e5 f424882a = new e5();

    /* renamed from: b */
    public static Boolean f424883b;

    /* renamed from: c */
    public static Boolean f424884c;

    /* renamed from: d */
    public static Boolean f424885d;

    /* renamed from: e */
    public static Boolean f424886e;

    /* renamed from: f */
    public static Boolean f424887f;

    /* renamed from: g */
    public static Integer f424888g;

    /* renamed from: h */
    public static int f424889h;

    public final void a() {
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_finder_video_enable_h266_download, false);
        int iA = vn.r.a();
        int i16 = (iA >> 12) & 15;
        int i17 = iA & 255;
        int i18 = Build.VERSION.SDK_INT;
        long j16 = 1024;
        long jG = (vi.d.g(com.tencent.mm.sdk.platformtools.a3.f181960a) / j16) / j16;
        int iF = um0.n.f374270d.f();
        f424889h = iF;
        boolean z16 = i16 >= 4;
        boolean z17 = i17 >= 70;
        boolean z18 = jG >= 4096;
        a20 a20Var = a20.f118939a;
        boolean z19 = iF >= ((Number) ((o32.g) ((oh5.n) a20.P2).getValue()).p()).intValue();
        boolean z26 = com.tencent.mm.sdk.platformtools.z.f182626k;
        boolean z27 = z16 && z17 && z18 && z19 && z26;
        com.tencent.mm.sdk.platformtools.m2.j("ThumbPlayer.MMTPPlayerH266Ability", "checkDeviceSupportH266LocalAbility, cpuFlags:%s, nCores:%s, nFreq:%s, gpuScore %s sdkInt:%s, totalMemMB:%s, coreNumCheck:%s, freqCheck:%s, sdkIntCheck:%s, totalMemMBCheck:%s gpucheck:%s isARM64:%s", Integer.valueOf(iA), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(f424889h), Integer.valueOf(i18), Long.valueOf(jG), Boolean.valueOf(z16), Boolean.valueOf(z17), true, Boolean.valueOf(z18), Boolean.valueOf(z19), Boolean.valueOf(z26));
        if (!z27) {
            zNa = false;
        }
        String strM = vn.w0.m();
        Locale locale = Locale.getDefault();
        kotlin.jvm.internal.o.f(locale, "getDefault(...)");
        String lowerCase = strM.toLowerCase(locale);
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        String strFa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_finder_video_disable_h266_download, "", true);
        kotlin.jvm.internal.o.f(strFa, "getExpt(...)");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strFa) && wk5.n0.y(strFa, lowerCase, false)) {
            com.tencent.mm.sdk.platformtools.m2.j("ThumbPlayer.MMTPPlayerH266Ability", "h266 switch model %s is hit, expt:%s", lowerCase, strFa);
            zNa = false;
        }
        boolean z28 = ((Number) ((o32.g) ((oh5.n) a20.O2).getValue()).p()).intValue() > 0;
        f424883b = Boolean.valueOf(zNa || z28);
        com.tencent.mm.sdk.platformtools.m2.j("ThumbPlayer.MMTPPlayerH266Ability", "h266 switch configResult: %s debugH266Switch:%s deviceAbility: %s ", Boolean.valueOf(zNa), Boolean.valueOf(z28), Boolean.valueOf(z27));
    }

    public final void b() {
        int iF = um0.n.f374270d.f();
        a20 a20Var = a20.f118939a;
        int iIntValue = ((Number) ((o32.g) ((oh5.n) a20.Q2).getValue()).p()).intValue();
        f424884c = Boolean.valueOf(iF >= iIntValue);
        com.tencent.mm.sdk.platformtools.m2.j("ThumbPlayer.MMTPPlayerH266Ability", "1080p gpu scroe %s gpuThreshold: %s ", Integer.valueOf(iF), Integer.valueOf(iIntValue));
    }

    public final void c() {
        int iF = um0.n.f374270d.f();
        a20 a20Var = a20.f118939a;
        int iIntValue = ((Number) ((o32.g) ((oh5.n) a20.R2).getValue()).p()).intValue();
        f424885d = Boolean.valueOf(iF >= iIntValue);
        com.tencent.mm.sdk.platformtools.m2.j("ThumbPlayer.MMTPPlayerH266Ability", "720p gpu scroe %s gpuThreshold: %s ", Integer.valueOf(iF), Integer.valueOf(iIntValue));
    }

    public final void d() {
        a20 a20Var = a20.f118939a;
        Boolean boolValueOf = Boolean.valueOf(((Number) ((o32.g) ((oh5.n) a20.S2).getValue()).p()).intValue() > 0);
        f424886e = boolValueOf;
        com.tencent.mm.sdk.platformtools.m2.j("ThumbPlayer.MMTPPlayerH266Ability", "check level order is suppor: %s ", boolValueOf);
    }

    public final boolean e() {
        if (f424883b == null) {
            a();
        }
        Boolean bool = f424883b;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
