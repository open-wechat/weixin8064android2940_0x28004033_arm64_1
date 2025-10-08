package nd2;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class f implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f310149d;

    public f(h hVar) {
        this.f310149d = hVar;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        h hVar = this.f310149d;
        ((zd2.v0) hVar.f310161b.a(zd2.v0.class)).W2 = h.a(hVar);
        return true;
    }
}
