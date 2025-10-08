package nd2;

import android.view.MenuItem;
import nt0.kc;
import wq4.wb1;

/* loaded from: classes.dex */
public final class c2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e2 f310129d;

    public c2(e2 e2Var) {
        this.f310129d = e2Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        wb1 wb1Var = new wb1();
        wb1Var.set(0, Integer.valueOf(kc.e()));
        wb1Var.set(1, "\u592a\u597d\u542c\u4e86");
        wb1Var.set(2, 1);
        wb1Var.set(3, 1);
        wb1Var.set(4, 100);
        e2 e2Var = this.f310129d;
        e2.a(e2Var, wb1Var);
        ah0.v.T(1000L, new b2(e2Var));
        return true;
    }
}
