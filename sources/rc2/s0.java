package rc2;

import wq4.dj1;
import wq4.jo1;

/* loaded from: classes3.dex */
public final class s0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f344292d;

    public s0(e1 e1Var) {
        this.f344292d = e1Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        dj1 dj1Var = (dj1) obj;
        if ((dj1Var != null ? dj1Var.getInteger(4) : 0) == 0) {
            e1.k(this.f344292d, dj1Var != null ? (jo1) dj1Var.getCustom(0) : null, false);
        }
    }
}
