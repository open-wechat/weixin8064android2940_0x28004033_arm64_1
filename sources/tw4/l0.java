package tw4;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public class l0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d1 f367715d;

    public l0(d1 d1Var) {
        this.f367715d = d1Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        d1 d1Var = this.f367715d;
        if (d1Var != null) {
            d1Var.a(i16, menuItem.getItemId());
        }
    }
}
