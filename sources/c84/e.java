package c84;

import d74.v;
import rd5.t0;
import z74.d0;
import z74.e0;

/* loaded from: classes9.dex */
public final class e implements v {

    /* renamed from: a */
    public final /* synthetic */ r f20867a;

    public e(r rVar) {
        this.f20867a = rVar;
    }

    @Override // d74.v
    public void a(r64.a aVar, long j16) {
        a84.a aVar2;
        r rVar = this.f20867a;
        if (aVar != null) {
            rVar.f20894b = aVar.f342871g;
        }
        rVar.f20895c = j16;
        if (rVar.f20897e || (aVar2 = rVar.f20893a) == null) {
            return;
        }
        long j17 = rVar.f20894b;
        e0 e0Var = (e0) aVar2;
        ((t0) t0.f344539d).B(new d0(e0Var.f442443a.f442518f, e0Var.f442443a, j16, j17));
    }
}
