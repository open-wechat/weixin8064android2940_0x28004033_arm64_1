package v0;

import j1.p4;

/* loaded from: classes12.dex */
public final class r2 implements j1.z1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k2 f377600a;

    public r2(k2 k2Var) {
        this.f377600a = k2Var;
    }

    @Override // j1.z1
    public void dispose() {
        k2 k2Var = this.f377600a;
        ((p4) k2Var.f377497f).setValue(Long.MIN_VALUE);
        Object objD = k2Var.d();
        d1 d1Var = k2Var.f377492a;
        ((p4) d1Var.f377413a).setValue(objD);
        ((p4) k2Var.f377496e).setValue(0L);
        ((p4) d1Var.f377414b).setValue(Boolean.FALSE);
    }
}
