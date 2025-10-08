package ew4;

import android.view.Menu;
import android.view.MenuItem;

/* loaded from: classes12.dex */
public class a implements k0.a {

    /* renamed from: a */
    public final k0.a f224403a;

    /* renamed from: b */
    public final /* synthetic */ b f224404b;

    public a(b bVar, k0.a aVar) {
        this.f224404b = bVar;
        this.f224403a = aVar;
    }

    @Override // k0.a
    public boolean a(k0.b bVar, Menu menu) {
        return this.f224403a.a(bVar, menu);
    }

    @Override // k0.a
    public boolean b(k0.b bVar, Menu menu) {
        return this.f224403a.b(bVar, menu);
    }

    @Override // k0.a
    public boolean c(k0.b bVar, MenuItem menuItem) {
        return this.f224403a.c(bVar, menuItem);
    }

    @Override // k0.a
    public void d(k0.b bVar) {
        this.f224403a.d(bVar);
        this.f224404b.f224408g = null;
    }
}
