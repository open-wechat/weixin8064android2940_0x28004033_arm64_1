package cz4;

import android.view.MenuItem;
import com.tencent.mm.storage.i8;
import tw4.t4;

/* loaded from: classes7.dex */
public final class p0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yy4.f f207211d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s0 f207212e;

    public p0(yy4.f fVar, s0 s0Var) {
        this.f207211d = fVar;
        this.f207212e = s0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        sn0.f0 f0Var = sn0.g0.U0;
        yy4.f fVar = this.f207211d;
        i8 i8VarN = f0Var.n(fVar.f440597i, fVar.f440592d);
        if (i8VarN != null) {
            int itemId = menuItem.getItemId();
            s0 s0Var = this.f207212e;
            s0Var.F3(itemId, i8VarN, s0Var.f207066o);
        }
    }
}
