package rc2;

import android.view.MenuItem;
import tw4.t4;
import wq4.kx1;

/* loaded from: classes.dex */
public final class q implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f344277d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kx1 f344278e;

    public q(f0 f0Var, kx1 kx1Var) {
        this.f344277d = f0Var;
        this.f344278e = kx1Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        f0 f0Var = this.f344277d;
        if (itemId == f0Var.Z) {
            yk2.a aVar = f0Var.I;
            if (aVar != null) {
                yk2.a.b3(aVar, this.f344278e, null, 2, null);
            } else {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
        }
    }
}
