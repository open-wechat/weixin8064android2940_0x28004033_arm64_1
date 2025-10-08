package bf;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;

/* loaded from: classes8.dex */
public final class t implements v21.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0 f14985a;

    public t(o0 o0Var) {
        this.f14985a = o0Var;
    }

    @Override // v21.a
    public void a(w21.e eVar) {
        m2.j("MicroMsg.MediaCastController", "getMediaInfo fail", null);
        this.f14985a.f14947g = true;
    }

    @Override // v21.a
    public void b(w21.e eVar) {
        Map map;
        w21.a aVar;
        o0 o0Var = this.f14985a;
        if (o0Var.f14947g) {
            return;
        }
        String strValueOf = String.valueOf((eVar == null || (map = eVar.f388636b) == null || (aVar = (w21.a) map.get("CurrentURI")) == null) ? null : aVar.f388628a);
        m2.j("MicroMsg.MediaCastController", "getMediaInfo: currentUrl = ".concat(strValueOf), null);
        if (wk5.n0.K(wk5.n0.q0(strValueOf).toString()) || kotlin.jvm.internal.o.b(strValueOf, "null") || kotlin.jvm.internal.o.b(strValueOf, ((o1) o0Var.f14941a).f14959h)) {
            return;
        }
        o0Var.f14942b.i();
    }
}
