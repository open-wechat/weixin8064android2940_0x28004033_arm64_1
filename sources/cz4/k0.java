package cz4;

import android.view.MenuItem;
import com.tencent.mm.storage.i8;
import tw4.t4;

/* loaded from: classes7.dex */
public final class k0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yy4.f f207164d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n0 f207165e;

    public k0(yy4.f fVar, n0 n0Var) {
        this.f207164d = fVar;
        this.f207165e = n0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        sn0.f0 f0Var = sn0.g0.U0;
        yy4.f fVar = this.f207164d;
        i8 i8VarN = f0Var.n(fVar.f440597i, fVar.f440592d);
        if (i8VarN != null) {
            int itemId = menuItem.getItemId();
            n0 n0Var = this.f207165e;
            n0Var.F3(itemId, i8VarN, n0Var.f207066o);
        }
    }
}
