package pi3;

import android.widget.FrameLayout;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class n1 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ q1 f327627d;

    public n1(q1 q1Var) {
        this.f327627d = q1Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        qe0.y0 y0Var = (qe0.y0) obj;
        StringBuilder sb6 = new StringBuilder("observeDoodleState >> ");
        sb6.append(y0Var.f335985a);
        sb6.append(", ");
        qe0.z0 z0Var = y0Var.f335986b;
        sb6.append(z0Var);
        FrameLayout frameLayoutC = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoMosaicPlugin", sb6.toString(), null);
        qe0.z0 z0Var2 = y0Var.f335985a;
        if (z0Var == z0Var2) {
            return;
        }
        q1 q1Var = this.f327627d;
        q1Var.getClass();
        qe0.z0 z0Var3 = qe0.z0.f336004g;
        boolean z16 = y0Var.f335987c;
        if (z0Var == z0Var3) {
            q1Var.B().setBackground(null);
        } else {
            int iOrdinal = z0Var.ordinal();
            FrameLayout frameLayoutA = iOrdinal != 1 ? iOrdinal != 2 ? null : q1Var.A() : q1Var.C();
            if (frameLayoutA != null) {
                if (z16) {
                    q1Var.z(frameLayoutA, 1.0f);
                } else {
                    frameLayoutA.setScaleY(1.0f);
                    frameLayoutA.setScaleY(1.0f);
                }
            }
        }
        if (z0Var2 == z0Var3) {
            q1Var.B().setBackground(is4.a.i(q1Var.f327641f.getContext(), R.drawable.cjs));
            return;
        }
        int iOrdinal2 = z0Var2.ordinal();
        if (iOrdinal2 == 1) {
            frameLayoutC = q1Var.C();
        } else if (iOrdinal2 == 2) {
            frameLayoutC = q1Var.A();
        }
        if (frameLayoutC == null) {
            return;
        }
        if (z16) {
            q1Var.z(frameLayoutC, 1.4f);
        } else {
            frameLayoutC.setScaleX(1.4f);
            frameLayoutC.setScaleY(1.4f);
        }
    }
}
