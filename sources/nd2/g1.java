package nd2;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public final class g1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s1 f310156d;

    public g1(s1 s1Var) {
        this.f310156d = s1Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        s1 s1Var = this.f310156d;
        s1Var.f310231c.offerLast(s1.b(s1Var, h3.f310174p, 0, 2, null));
        e1.f310141a.a(s1Var.f310231c, false);
        return true;
    }
}
