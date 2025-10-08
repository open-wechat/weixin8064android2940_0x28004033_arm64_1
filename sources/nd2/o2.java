package nd2;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class o2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x2 f310208d;

    public o2(x2 x2Var) {
        this.f310208d = x2Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        ((h62.t) this.f310208d.f310257b.a(h62.t.class)).f259306n.postValue(null);
        return true;
    }
}
