package cz4;

import android.view.MenuItem;
import com.tencent.mm.storage.i8;
import tw4.t4;

/* loaded from: classes7.dex */
public final class x0 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ yy4.f f207279d;

    /* renamed from: e */
    public final /* synthetic */ a1 f207280e;

    public x0(yy4.f fVar, a1 a1Var) {
        this.f207279d = fVar;
        this.f207280e = a1Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        sn0.f0 f0Var = sn0.g0.U0;
        yy4.f fVar = this.f207279d;
        i8 i8VarN = f0Var.n(fVar.f440597i, fVar.f440592d);
        if (i8VarN != null) {
            int itemId = menuItem.getItemId();
            a1 a1Var = this.f207280e;
            a1Var.F3(itemId, i8VarN, a1Var.f207066o);
        }
    }
}
