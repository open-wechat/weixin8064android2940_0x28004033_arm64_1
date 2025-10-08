package mk5;

import java.util.Collection;
import kotlin.jvm.internal.o;
import ph5.p0;
import ti5.f0;
import ti5.g0;
import ti5.m0;
import ti5.n0;
import ti5.t0;
import ti5.v1;
import ti5.x1;
import wi5.j0;
import wi5.j1;

/* loaded from: classes14.dex */
public final class d extends j1 {
    /* JADX WARN: Illegal instructions before constructor call */
    public d(ti5.g containingDeclaration) {
        o.g(containingDeclaration, "containingDeclaration");
        int i16 = ui5.k.Z0;
        ui5.k kVar = ui5.i.f373303a;
        b[] bVarArr = b.f305697d;
        super(containingDeclaration, null, kVar, sj5.g.m("<Error function>"), ti5.c.DECLARATION, x1.f364928a);
        p0 p0Var = p0.f327427d;
        x0(null, null, p0Var, p0Var, p0Var, m.c(l.f305726h, new String[0]), t0.f364911g, f0.f364869e);
    }

    @Override // wi5.j1
    /* renamed from: D0 */
    public v1 l0(ti5.m newOwner, t0 modality, g0 visibility, ti5.c kind, boolean z16) {
        o.g(newOwner, "newOwner");
        o.g(modality, "modality");
        o.g(visibility, "visibility");
        o.g(kind, "kind");
        return this;
    }

    @Override // wi5.j0, ti5.d
    public void K(Collection overriddenDescriptors) {
        o.g(overriddenDescriptors, "overriddenDescriptors");
    }

    @Override // wi5.j1, wi5.j0, ti5.n0
    public m0 M() {
        return new c(this);
    }

    @Override // wi5.j0, ti5.n0
    public boolean isSuspend() {
        return false;
    }

    @Override // wi5.j1, ti5.d
    public /* bridge */ /* synthetic */ ti5.d l0(ti5.m mVar, t0 t0Var, g0 g0Var, ti5.c cVar, boolean z16) {
        l0(mVar, t0Var, g0Var, cVar, z16);
        return this;
    }

    @Override // wi5.j1, wi5.j0
    public j0 u0(ti5.m newOwner, n0 n0Var, ti5.c kind, sj5.g gVar, ui5.k annotations, x1 source) {
        o.g(newOwner, "newOwner");
        o.g(kind, "kind");
        o.g(annotations, "annotations");
        o.g(source, "source");
        return this;
    }

    @Override // wi5.j0, ti5.b
    public Object w(ti5.a key) {
        o.g(key, "key");
        return null;
    }
}
