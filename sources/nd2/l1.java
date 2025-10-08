package nd2;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public final class l1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s1 f310195d;

    public l1(s1 s1Var) {
        this.f310195d = s1Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        s1 s1Var = this.f310195d;
        s1Var.f310231c.offerLast(s1Var.a(h3.f310167f, 2));
        e1.f310141a.a(s1Var.f310231c, false);
        return true;
    }
}
