package pl3;

import android.content.Context;
import android.view.MenuItem;

/* loaded from: classes.dex */
public final class y implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ d0 f328338d;

    public y(d0 d0Var) {
        this.f328338d = d0Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        d0 d0Var = this.f328338d;
        d0Var.getClass();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) d0Var.getContext(), 0, false);
        i1Var.f198461i = new z(d0Var);
        i1Var.f198469q = new b0(d0Var);
        i1Var.u();
        return false;
    }
}
