package u81;

import bf.e2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes8.dex */
public final class c0 implements v21.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f371315a;

    public c0(c1 c1Var) {
        this.f371315a = c1Var;
    }

    @Override // v21.a
    public void a(w21.e eVar) {
        m2.j("MicroMsg.VideoCast.VideoCastController", "getMediaInfo fail", null);
        this.f371315a.f371330o = true;
    }

    @Override // v21.a
    public void b(w21.e eVar) {
        Map map;
        w21.a aVar;
        c1 c1Var = this.f371315a;
        if (c1Var.f371330o) {
            return;
        }
        String strValueOf = String.valueOf((eVar == null || (map = eVar.f388636b) == null || (aVar = (w21.a) map.get("CurrentURI")) == null) ? null : aVar.f388628a);
        m2.j("MicroMsg.VideoCast.VideoCastController", "getMediaInfo: currentUrl = ".concat(strValueOf), null);
        if (wk5.n0.K(wk5.n0.q0(strValueOf).toString()) || kotlin.jvm.internal.o.b(strValueOf, "null") || kotlin.jvm.internal.o.b(strValueOf, c1Var.f371318c.f362329e)) {
            return;
        }
        t81.g gVar = (t81.g) c1Var.f371317b;
        gVar.getClass();
        try {
            gVar.a(new e2(), gVar.b());
        } catch (JSONException e16) {
            m2.e("MicroMsg.SameLayer.AppBrandVideoCastEventHandler", "onXWebCastingInterrupt fail", e16);
        }
    }
}
