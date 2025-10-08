package cz4;

import android.view.MenuItem;
import com.tencent.mm.storage.i8;
import tw4.t4;

/* loaded from: classes7.dex */
public final class m1 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yy4.f f207191d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p1 f207192e;

    public m1(yy4.f fVar, p1 p1Var) {
        this.f207191d = fVar;
        this.f207192e = p1Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        sn0.f0 f0Var = sn0.g0.U0;
        yy4.f fVar = this.f207191d;
        i8 i8VarN = f0Var.n(fVar.f440597i, fVar.f440592d);
        if (i8VarN != null) {
            int itemId = menuItem.getItemId();
            p1 p1Var = this.f207192e;
            p1Var.F3(itemId, i8VarN, p1Var.f207066o);
        }
    }
}
