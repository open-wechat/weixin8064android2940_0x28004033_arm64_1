package aj;

import com.tencent.mm.plugin.appbrand.jsapi.t;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class c implements fx0.a {

    /* renamed from: a */
    public final /* synthetic */ d f3732a;

    /* renamed from: b */
    public final /* synthetic */ t f3733b;

    public c(d dVar, t tVar) {
        this.f3732a = dVar;
        this.f3733b = tVar;
    }

    @Override // fx0.a
    public void b(int i16, String status, String extra) {
        o.g(status, "status");
        o.g(extra, "extra");
        String strP = this.f3732a.P(i16, status);
        m2.j("MicroMsg.MagicPlayable.JsApiInsertMiniProgramPlayableView", "playableService callback result:".concat(strP), null);
        t tVar = this.f3733b;
        o.e(tVar, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.page.AppBrandPageView");
        t8 t8VarC1 = ((p5) tVar).c1();
        if (t8VarC1 != null) {
            e eVar = new e();
            eVar.f76779f = strP;
            eVar.p(t8VarC1);
            eVar.m();
        }
    }
}
