package pi3;

import vj.k6;

/* loaded from: classes3.dex */
public final class h2 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q2 f327593d;

    public h2(q2 q2Var) {
        this.f327593d = q2Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        qe0.e eVar = ((qe0.g) obj).f335873a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoPreviewPlugin", "doddleState >> doodleType: " + eVar.f335863a + ", ", null);
        int iOrdinal = eVar.f335863a.ordinal();
        k6 k6Var = k6.DOODLE;
        q2 q2Var = this.f327593d;
        if (iOrdinal == 1) {
            qq4.q qVar = q2Var.f327655p;
            if (qVar != null) {
                new qq4.a((qq4.n) qVar).a(k6Var);
            }
            qq4.q qVar2 = q2Var.f327655p;
            if (qVar2 != null) {
                new qq4.a((qq4.n) qVar2).b(k6Var, eVar.f335865c, Boolean.TRUE);
                return;
            }
            return;
        }
        if (iOrdinal != 2) {
            q2Var.F();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoPreviewPlugin", "unSelect all brush", null);
            return;
        }
        qq4.q qVar3 = q2Var.f327655p;
        if (qVar3 != null) {
            new qq4.a((qq4.n) qVar3).a(k6Var);
        }
        qq4.q qVar4 = q2Var.f327655p;
        if (qVar4 != null) {
            new qq4.a((qq4.n) qVar4).b(k6Var, -3, null);
        }
    }
}
