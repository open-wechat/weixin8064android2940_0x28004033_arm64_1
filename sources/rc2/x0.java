package rc2;

import android.view.View;

/* loaded from: classes3.dex */
public final class x0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f344329d;

    public x0(e1 e1Var) {
        this.f344329d = e1Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Integer num = (Integer) obj;
        int iHashCode = num.hashCode();
        e1 e1Var = this.f344329d;
        boolean z16 = iHashCode == ((View) ((oh5.n) e1Var.f344181i).getValue()).hashCode();
        com.tencent.mm.sdk.platformtools.m2.j(e1Var.f344179g, "view = " + num + ", match = " + z16, null);
        if (z16) {
            e1Var.f344185p = false;
            e1Var.f344186q = false;
            e1Var.o(true);
        }
    }
}
