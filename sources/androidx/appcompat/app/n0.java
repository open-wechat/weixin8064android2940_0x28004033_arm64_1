package androidx.appcompat.app;

import android.view.Window;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.z2;

/* loaded from: classes12.dex */
public final class n0 implements l0.f0 {

    /* renamed from: d */
    public boolean f5050d;

    /* renamed from: e */
    public final /* synthetic */ q0 f5051e;

    public n0(q0 q0Var) {
        this.f5051e = q0Var;
    }

    @Override // l0.f0
    public void a(l0.r rVar, boolean z16) {
        androidx.appcompat.widget.q qVar;
        if (this.f5050d) {
            return;
        }
        this.f5050d = true;
        q0 q0Var = this.f5051e;
        ActionMenuView actionMenuView = ((z2) q0Var.f5057a).f5606a.f5337d;
        if (actionMenuView != null && (qVar = actionMenuView.f5193z) != null) {
            qVar.l();
            androidx.appcompat.widget.i iVar = qVar.B;
            if (iVar != null && iVar.b()) {
                iVar.f294877j.dismiss();
            }
        }
        Window.Callback callback = q0Var.f5059c;
        if (callback != null) {
            ((k0.m) callback).onPanelClosed(108, rVar);
        }
        this.f5050d = false;
    }

    @Override // l0.f0
    public boolean d(l0.r rVar) {
        Window.Callback callback = this.f5051e.f5059c;
        if (callback == null) {
            return false;
        }
        ((k0.m) callback).onMenuOpened(108, rVar);
        return true;
    }
}
