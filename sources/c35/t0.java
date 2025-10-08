package c35;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.k80;

/* loaded from: classes.dex */
public final class t0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k80 f19443a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e1 f19444b;

    public t0(k80 k80Var, e1 e1Var) {
        this.f19443a = k80Var;
        this.f19444b = e1Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar == null) {
            return null;
        }
        int i16 = fVar.f66520a;
        e1 e1Var = this.f19444b;
        if (i16 != 0 || fVar.f66521b != 0) {
            e1Var.J3();
            return fVar;
        }
        if (kz2.r.aa().e(this.f19443a.f402962d)) {
            e1Var.K3();
            return fVar;
        }
        m2.s("MicroMsg.Mvvm.SelectLabelActionBarUIC", "cpan[doDeleteContactLabel] fail.", null);
        e1Var.J3();
        return fVar;
    }
}
