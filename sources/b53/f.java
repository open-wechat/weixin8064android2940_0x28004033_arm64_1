package b53;

import kotlin.jvm.internal.o;
import l43.k;
import l43.r;
import p43.j;
import p43.n;

/* loaded from: classes3.dex */
public final class f implements h {

    /* renamed from: a */
    public final /* synthetic */ g f12675a;

    public f(g gVar) {
        this.f12675a = gVar;
    }

    public void a(String path) {
        n nVar;
        r rVar;
        k kVar;
        o.g(path, "path");
        g gVar = this.f12675a;
        gVar.M();
        j jVar = (j) gVar.f12676o.a(j.class);
        if (jVar != null && (rVar = (nVar = (n) jVar).f295706m) != null && (kVar = rVar.f295711a) != null) {
            nVar.K("applyTranslateResult, path: ".concat(path), new Object[0]);
            q43.e eVar = (q43.e) nVar.D(q43.e.class);
            if (eVar != null) {
                eVar.g2(kVar, path, nVar);
            }
        }
        p43.b bVar = (p43.b) gVar.f12676o.a(p43.b.class);
        if (bVar != null) {
            bVar.g();
        }
    }
}
