package androidx.appcompat.app;

import android.view.Menu;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.z2;

/* loaded from: classes12.dex */
public class p0 extends k0.m {

    /* renamed from: e */
    public final /* synthetic */ q0 f5055e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(q0 q0Var, Window.Callback callback) {
        super(callback);
        this.f5055e = q0Var;
    }

    @Override // k0.m, android.view.Window.Callback
    public View onCreatePanelView(int i16) {
        return i16 == 0 ? new View(((z2) this.f5055e.f5057a).a()) : super.onCreatePanelView(i16);
    }

    @Override // k0.m, android.view.Window.Callback
    public boolean onPreparePanel(int i16, View view, Menu menu) {
        boolean zOnPreparePanel = super.onPreparePanel(i16, view, menu);
        if (zOnPreparePanel) {
            q0 q0Var = this.f5055e;
            if (!q0Var.f5058b) {
                ((z2) q0Var.f5057a).f5618m = true;
                q0Var.f5058b = true;
            }
        }
        return zOnPreparePanel;
    }
}
