package q91;

import com.tencent.mm.plugin.report.service.g0;

/* loaded from: classes8.dex */
public class d implements com.tencent.mm.plugin.appbrand.profile.c {

    /* renamed from: a */
    public static final int[] f333873a = {15496, 13536, 14992};

    public void b(int i16, String str) {
        if (ym5.a.a(f333873a, i16)) {
            g0.INSTANCE.kvStat(i16, str);
        } else {
            com.tencent.mm.plugin.appbrand.report.d.f82743a.b(i16, str);
        }
    }

    public void c(int i16, Object... objArr) {
        if (ym5.a.a(f333873a, i16)) {
            g0.INSTANCE.c(i16, objArr);
        } else {
            com.tencent.mm.plugin.appbrand.report.d.f82743a.b(i16, objArr);
        }
    }
}
