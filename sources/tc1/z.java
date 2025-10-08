package tc1;

import android.view.MenuItem;
import tw4.t4;

/* loaded from: classes4.dex */
public final class z implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f363584d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t0 f363585e;

    public z(k0 k0Var, t0 t0Var) {
        this.f363584d = k0Var;
        this.f363585e = t0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        t0 t0Var = this.f363585e;
        k0 k0Var = this.f363584d;
        k0.v(k0Var, menuItem, new y(k0Var, t0Var));
    }
}
