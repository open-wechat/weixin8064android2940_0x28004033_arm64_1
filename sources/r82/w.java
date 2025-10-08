package r82;

import android.view.MenuItem;
import tw4.t4;
import wq4.sq1;

/* loaded from: classes3.dex */
public final class w implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2 f343331d;

    public w(o2 o2Var) {
        this.f343331d = o2Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 0) {
            o2 o2Var = this.f343331d;
            sq1 sq1VarD3 = o2Var.e4().D3();
            if (sq1VarD3 != null) {
                o2Var.S3(sq1VarD3, new z(o2Var));
            }
        }
    }
}
