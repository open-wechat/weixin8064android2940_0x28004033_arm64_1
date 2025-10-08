package androidx.appcompat.app;

import android.view.Menu;
import android.view.Window;

/* loaded from: classes12.dex */
public class l0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ q0 f5047d;

    public l0(q0 q0Var) {
        this.f5047d = q0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        q0 q0Var = this.f5047d;
        Menu menuN = q0Var.N();
        l0.r rVar = menuN instanceof l0.r ? (l0.r) menuN : null;
        if (rVar != null) {
            rVar.z();
        }
        try {
            menuN.clear();
            Window.Callback callback = q0Var.f5059c;
            if (!((k0.m) callback).onCreatePanelMenu(0, menuN) || !((p0) callback).onPreparePanel(0, null, menuN)) {
                menuN.clear();
            }
        } finally {
            if (rVar != null) {
                rVar.y();
            }
        }
    }
}
