package wd2;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class o4 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p4 f390992d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f390993e;

    public o4(p4 p4Var, int i16) {
        this.f390992d = p4Var;
        this.f390993e = i16;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        p4 p4Var = this.f390992d;
        d05.e.launchUI$default(p4Var, null, null, new n4(p4Var, this.f390993e, menuItem, null), 3, null);
    }
}
