package cz4;

import android.view.MenuItem;
import com.tencent.mm.storage.i8;
import tw4.t4;

/* loaded from: classes7.dex */
public final class c1 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ yy4.f f207080d;

    /* renamed from: e */
    public final /* synthetic */ f1 f207081e;

    public c1(yy4.f fVar, f1 f1Var) {
        this.f207080d = fVar;
        this.f207081e = f1Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        sn0.f0 f0Var = sn0.g0.U0;
        yy4.f fVar = this.f207080d;
        i8 i8VarN = f0Var.n(fVar.f440597i, fVar.f440592d);
        if (i8VarN != null) {
            int itemId = menuItem.getItemId();
            f1 f1Var = this.f207081e;
            f1Var.F3(itemId, i8VarN, f1Var.f207066o);
        }
    }
}
