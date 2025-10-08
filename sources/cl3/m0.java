package cl3;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.RepairerFileListUI;

/* loaded from: classes.dex */
public final class m0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerFileListUI f24886d;

    public m0(RepairerFileListUI repairerFileListUI) {
        this.f24886d = repairerFileListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = RepairerFileListUI.g;
        RepairerFileListUI repairerFileListUI = this.f24886d;
        repairerFileListUI.getClass();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) repairerFileListUI.getContext(), 0, false);
        i1Var.f198461i = new n0(repairerFileListUI);
        i1Var.f198463m = new o0(repairerFileListUI);
        i1Var.f198469q = new s0(repairerFileListUI);
        i1Var.f198475t = new z0(repairerFileListUI);
        i1Var.u();
        return false;
    }
}
