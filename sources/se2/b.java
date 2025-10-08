package se2;

import qe2.z2;
import wq4.mm1;
import wq4.tr1;

/* loaded from: classes3.dex */
public final class b implements rb2.r0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f354994a;

    public b(n nVar) {
        this.f354994a = nVar;
    }

    @Override // rb2.r0
    public void a(int i16, int i17, String str, mm1 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        n nVar = this.f354994a;
        if (i16 == 0 && i17 == 0) {
            ((z2) nVar.P0(z2.class)).U3((tr1) resp.getCustom(1));
            ((z2) nVar.P0(z2.class)).L3(resp);
            ah0.v.V(new k(nVar, true));
        }
        nVar.getClass();
        ah0.v.V(new m(nVar, 8));
        nVar.Z = false;
    }
}
