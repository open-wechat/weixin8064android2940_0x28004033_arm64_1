package c72;

import android.view.Window;
import android.view.WindowManager;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.z3;

/* loaded from: classes13.dex */
public final class p0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ y0 f20128d;

    public p0(y0 y0Var) {
        this.f20128d = y0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Window window;
        MMActivity mMActivityA3 = this.f20128d.f20193a.A3();
        WindowManager.LayoutParams attributes = (mMActivityA3 == null || (window = mMActivityA3.getWindow()) == null) ? null : window.getAttributes();
        if (attributes != null) {
            attributes.softInputMode = 48;
        }
        y0 y0Var = this.f20128d;
        if (y0Var.f20196d == null) {
            y0Var.f20196d = new z3(y0Var.f20193a.A3());
            y0 y0Var2 = this.f20128d;
            z3 z3Var = y0Var2.f20196d;
            if (z3Var != null) {
                z3Var.f197543b = new o0(y0Var2);
            }
        }
        z3 z3Var2 = this.f20128d.f20196d;
        if (z3Var2 != null) {
            z3Var2.e();
        }
    }
}
