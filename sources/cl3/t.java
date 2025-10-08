package cl3;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.RepairerBlockDetectUI;

/* loaded from: classes.dex */
public final class t implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerBlockDetectUI f24960d;

    public t(RepairerBlockDetectUI repairerBlockDetectUI) {
        this.f24960d = repairerBlockDetectUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = RepairerBlockDetectUI.f;
        RepairerBlockDetectUI repairerBlockDetectUI = this.f24960d;
        repairerBlockDetectUI.getClass();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) repairerBlockDetectUI.getContext(), 0, false);
        i1Var.f198461i = new u(repairerBlockDetectUI);
        i1Var.f198469q = new w(repairerBlockDetectUI);
        i1Var.u();
        return false;
    }
}
