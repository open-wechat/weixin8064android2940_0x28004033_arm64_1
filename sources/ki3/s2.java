package ki3;

import android.os.Bundle;

/* loaded from: classes13.dex */
public final class s2 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z2 f290263d;

    public s2(z2 z2Var) {
        this.f290263d = z2Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        li3.c cVar = (li3.c) obj;
        boolean z16 = cVar.f298294b;
        z2 z2Var = this.f290263d;
        if (!z16) {
            z2Var.f290337g.g(1, 0);
            return;
        }
        Bundle bundle = cVar.f298295c;
        if (bundle != null) {
            z2Var.f290337g.g(3, bundle.getInt("PARAM_1_INT"));
        }
    }
}
