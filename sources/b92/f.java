package b92;

import wq4.dj1;
import wq4.jo1;

/* loaded from: classes3.dex */
public final class f implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wa2.m0 f13275d;

    public f(wa2.m0 m0Var) {
        this.f13275d = m0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        String string;
        r82.r rVar;
        jo1 jo1Var = (jo1) ((dj1) obj).getCustom(0);
        if (jo1Var == null || (string = jo1Var.getString(0)) == null || (rVar = (r82.r) this.f13275d.l(r82.r.class)) == null) {
            return;
        }
        rVar.f343297m = string;
    }
}
