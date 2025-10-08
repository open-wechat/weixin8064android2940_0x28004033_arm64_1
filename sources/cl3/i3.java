package cl3;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.RepairerMsgResendUI;
import com.tencent.mm.storage.i8;

/* loaded from: classes.dex */
public final class i3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerMsgResendUI f24849d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i8 f24850e;

    public i3(RepairerMsgResendUI repairerMsgResendUI, i8 i8Var) {
        this.f24849d = repairerMsgResendUI;
        this.f24850e = i8Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        RepairerMsgResendUI repairerMsgResendUI = this.f24849d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) repairerMsgResendUI.getContext(), 0, false);
        i8 i8Var = this.f24850e;
        i1Var.f198461i = new c3(repairerMsgResendUI, i8Var);
        i1Var.f198469q = new h3(repairerMsgResendUI, i8Var);
        i1Var.u();
        return true;
    }
}
