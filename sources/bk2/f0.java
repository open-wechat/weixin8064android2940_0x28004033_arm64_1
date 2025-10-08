package bk2;

import android.view.MenuItem;
import tw4.t4;

/* loaded from: classes.dex */
public final class f0 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ h0 f16689d;

    public f0(h0 h0Var) {
        this.f16689d = h0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 8) {
            this.f16689d.a(false, true);
        }
    }
}
