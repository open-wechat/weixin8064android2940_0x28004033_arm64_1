package nd2;

import android.view.MenuItem;
import nt0.kc;
import wq4.wb1;

/* loaded from: classes.dex */
public final class u1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e2 f310240d;

    public u1(e2 e2Var) {
        this.f310240d = e2Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        wb1 wb1Var = new wb1();
        wb1Var.set(0, Integer.valueOf(kc.e()));
        wb1Var.set(1, "\u592a\u597d\u542c\u4e86\u592a\u597d\u542c\u4e86\u592a\u597d\u542c\u4e86");
        wb1Var.set(2, 1);
        wb1Var.set(3, 1);
        wb1Var.set(4, 1);
        e2.a(this.f310240d, wb1Var);
        return true;
    }
}
