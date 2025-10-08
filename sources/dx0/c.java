package dx0;

import com.tencent.mm.plugin.appbrand.jsapi.t;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class c implements fx0.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f216934a;

    public c(t tVar) {
        this.f216934a = tVar;
    }

    @Override // fx0.a
    public void b(int i16, String status, String extra) {
        o.g(status, "status");
        o.g(extra, "extra");
        HashMap map = new HashMap();
        map.put("action", Integer.valueOf(i16));
        map.put("status", status);
        map.put("extra", extra);
        String string = new lf0.g(map).toString();
        o.f(string, "toString(...)");
        m2.j("MicroMsg.MagicNewPlayable.JsApiInsertMiniProgramPlayableView", "playableService callback result:".concat(string), null);
        t tVar = this.f216934a;
        o.e(tVar, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.page.AppBrandPageView");
        t8 t8VarC1 = ((p5) tVar).c1();
        if (t8VarC1 != null) {
            ex0.a aVar = new ex0.a();
            aVar.f76779f = string;
            aVar.p(t8VarC1);
            aVar.m();
        }
    }
}
