package androidx.appcompat.app;

import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.Window;
import java.util.List;

/* loaded from: classes12.dex */
public class z extends k0.m {

    /* renamed from: e */
    public final /* synthetic */ g0 f5116e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(g0 g0Var, Window.Callback callback) {
        super(callback);
        this.f5116e = g0Var;
    }

    @Override // k0.m, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.f5116e.m(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // k0.m, android.view.Window.Callback
    public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        boolean z16;
        if (super.dispatchKeyShortcutEvent(keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        g0 g0Var = this.f5116e;
        g0Var.s();
        b bVar = g0Var.f4967m;
        if (bVar == null || !bVar.t(keyCode, keyEvent)) {
            e0 e0Var = g0Var.K;
            if (e0Var == null || !g0Var.u(e0Var, keyEvent.getKeyCode(), keyEvent, 1)) {
                if (g0Var.K == null) {
                    e0 e0VarQ = g0Var.q(0, true);
                    g0Var.v(e0VarQ, keyEvent);
                    boolean zU = g0Var.u(e0VarQ, keyEvent.getKeyCode(), keyEvent, 1);
                    e0VarQ.f4949k = false;
                    if (zU) {
                    }
                }
                z16 = false;
            } else {
                e0 e0Var2 = g0Var.K;
                if (e0Var2 != null) {
                    e0Var2.f4950l = true;
                }
            }
            z16 = true;
        } else {
            z16 = true;
        }
        return z16;
    }

    @Override // k0.m, android.view.Window.Callback
    public void onContentChanged() {
    }

    @Override // k0.m, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i16, Menu menu) {
        if (i16 != 0 || (menu instanceof l0.r)) {
            return super.onCreatePanelMenu(i16, menu);
        }
        return false;
    }

    @Override // k0.m, android.view.Window.Callback
    public boolean onMenuOpened(int i16, Menu menu) {
        super.onMenuOpened(i16, menu);
        g0 g0Var = this.f5116e;
        if (i16 == 108) {
            g0Var.s();
            b bVar = g0Var.f4967m;
            if (bVar != null) {
                bVar.i(true);
            }
        } else {
            g0Var.getClass();
        }
        return true;
    }

    @Override // k0.m, android.view.Window.Callback
    public void onPanelClosed(int i16, Menu menu) {
        super.onPanelClosed(i16, menu);
        g0 g0Var = this.f5116e;
        if (i16 == 108) {
            g0Var.s();
            b bVar = g0Var.f4967m;
            if (bVar != null) {
                bVar.i(false);
                return;
            }
            return;
        }
        if (i16 != 0) {
            g0Var.getClass();
            return;
        }
        e0 e0VarQ = g0Var.q(i16, true);
        if (e0VarQ.f4951m) {
            g0Var.l(e0VarQ, false);
        }
    }

    @Override // k0.m, android.view.Window.Callback
    public boolean onPreparePanel(int i16, View view, Menu menu) {
        l0.r rVar = menu instanceof l0.r ? (l0.r) menu : null;
        if (i16 == 0 && rVar == null) {
            return false;
        }
        if (rVar != null) {
            rVar.D = true;
        }
        boolean zOnPreparePanel = super.onPreparePanel(i16, view, menu);
        if (rVar != null) {
            rVar.D = false;
        }
        return zOnPreparePanel;
    }

    @Override // k0.m, android.view.Window.Callback
    public void onProvideKeyboardShortcuts(List list, Menu menu, int i16) {
        l0.r rVar = this.f5116e.q(0, true).f4946h;
        if (rVar != null) {
            super.onProvideKeyboardShortcuts(list, rVar, i16);
        } else {
            super.onProvideKeyboardShortcuts(list, menu, i16);
        }
    }

    @Override // k0.m, android.view.Window.Callback
    public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }

    @Override // k0.m, android.view.Window.Callback
    public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i16) {
        g0 g0Var = this.f5116e;
        g0Var.getClass();
        if (i16 != 0) {
            return super.onWindowStartingActionMode(callback, i16);
        }
        k0.f fVar = new k0.f(g0Var.f4962e, callback);
        k0.b bVarI = g0Var.i(fVar);
        if (bVarI != null) {
            return fVar.e(bVarI);
        }
        return null;
    }
}
