package tw4;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public class n0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f367731d;

    public n0(c1 c1Var) {
        this.f367731d = c1Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        c1 c1Var = this.f367731d;
        if (c1Var != null) {
            c1Var.l(menuItem.getItemId());
        }
    }
}
