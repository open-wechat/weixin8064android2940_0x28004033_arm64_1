package cz4;

import android.view.MenuItem;
import com.tencent.mm.storage.i8;
import tw4.t4;

/* loaded from: classes7.dex */
public final class r1 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yy4.f f207227d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u1 f207228e;

    public r1(yy4.f fVar, u1 u1Var) {
        this.f207227d = fVar;
        this.f207228e = u1Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        sn0.f0 f0Var = sn0.g0.U0;
        yy4.f fVar = this.f207227d;
        i8 i8VarN = f0Var.n(fVar.f440597i, fVar.f440592d);
        if (i8VarN != null) {
            int itemId = menuItem.getItemId();
            u1 u1Var = this.f207228e;
            u1Var.F3(itemId, i8VarN, u1Var.f207066o);
        }
    }
}
