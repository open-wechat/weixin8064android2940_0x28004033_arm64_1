package mp0;

import gq0.d0;
import iq0.r;
import kotlin.jvm.internal.o;
import ph5.n0;

/* loaded from: classes6.dex */
public final class i implements d0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f306110d;

    public i(n nVar) {
        this.f306110d = nVar;
    }

    @Override // gq0.d0
    public void P0() {
        n nVar = this.f306110d;
        dq0.e eVar = (dq0.e) nVar.e4().f271982n.getValue();
        if (eVar == null) {
            return;
        }
        dq0.d dVar = (dq0.d) n0.Y(eVar.f215432a, eVar.f215433b.f215441b);
        if (dVar == null) {
            return;
        }
        r rVarE4 = nVar.e4();
        dq0.b bVar = nVar.f306119z;
        rVarE4.l(dVar, bVar != null ? bVar.f215422c : null, true);
    }

    @Override // gq0.d0
    public void S0(dq0.d data) {
        o.g(data, "data");
    }

    @Override // gq0.d0
    public void S2() {
        n nVar = this.f306110d;
        kotlinx.coroutines.l.d(nVar.getMainScope(), null, null, new h(nVar, null), 3, null);
    }

    @Override // gq0.d0
    public void V() {
    }

    @Override // gq0.d0
    public void Y0(dq0.d data) {
        o.g(data, "data");
        this.f306110d.e4().v(data);
    }

    @Override // gq0.d0
    public void n0(dq0.d data) {
        o.g(data, "data");
        this.f306110d.e4().u(data);
    }

    @Override // gq0.d0
    public void t(dq0.d data) {
        o.g(data, "data");
        n nVar = this.f306110d;
        r rVarE4 = nVar.e4();
        dq0.b bVar = nVar.f306119z;
        rVarE4.w(data, bVar != null ? bVar.f215422c : null);
    }
}
