package nd2;

import android.view.MenuItem;
import nt0.kc;
import wq4.wb1;

/* loaded from: classes.dex */
public final class v1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e2 f310245d;

    public v1(e2 e2Var) {
        this.f310245d = e2Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        wb1 wb1Var = new wb1();
        wb1Var.set(0, Integer.valueOf(kc.e()));
        wb1Var.set(1, "\u592a\u597d\u542c\u4e86");
        wb1Var.set(2, 3);
        wb1Var.set(3, 1);
        wb1Var.set(4, 3);
        e2.a(this.f310245d, wb1Var);
        return true;
    }
}
