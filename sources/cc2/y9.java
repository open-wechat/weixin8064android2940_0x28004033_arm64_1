package cc2;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class y9 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ z9 f22804d;

    /* renamed from: e */
    public final /* synthetic */ p8 f22805e;

    public y9(z9 z9Var, p8 p8Var) {
        this.f22804d = z9Var;
        this.f22805e = p8Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        p8 p8Var = this.f22805e;
        z9 z9Var = this.f22804d;
        if (itemId == 1) {
            z9Var.A(p8Var);
        } else {
            if (itemId != 2) {
                return;
            }
            z9Var.z(p8Var);
        }
    }
}
