package pg0;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public abstract class d {
    public static void a(String str, c cVar) {
        if (Math.random() > x8.F(qy1.d.g().j("clicfg_android_kara_prophet_report", String.valueOf(1.0E-5d), true, true), 1.0E-5d) || x8.F(qy1.d.g().j("clicfg_android_kara_prophet_report", String.valueOf(1.0E-5d), true, true), 1.0E-5d) < 0.0d) {
            return;
        }
        m2.j("Kara.KaraFullLinkDataReport", "report %s", cVar);
        g0.INSTANCE.c(25581, cVar.f326959a, Integer.valueOf(cVar.f326960b), cVar.f326961c, cVar.f326962d, cVar.f326963e, cVar.f326964f, cVar.f326965g, cVar.f326966h, cVar.f326967i, cVar.f326968j, cVar.f326969k, cVar.f326970l, cVar.f326971m, cVar.f326972n, cVar.f326973o, cVar.f326974p, cVar.f326975q, cVar.f326976r, cVar.f326977s, 0, cVar.f326978t, "");
        b.b(str, 102);
    }
}
