package nd2;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class e implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f310139d;

    public e(h hVar) {
        this.f310139d = hVar;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        h hVar = this.f310139d;
        ((h62.t) hVar.f310161b.a(h62.t.class)).f259302g.postValue(h.a(hVar));
        return true;
    }
}
