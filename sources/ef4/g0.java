package ef4;

import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

/* loaded from: classes3.dex */
public final class g0 implements com.tencent.mm.ui.tools.w3 {

    /* renamed from: d */
    public final /* synthetic */ p0 f220973d;

    public g0(p0 p0Var) {
        this.f220973d = p0Var;
    }

    @Override // com.tencent.mm.ui.tools.w3
    public final void n2(int i16, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("WeCoinCustomAmountInputDialog", "KeyboardHeightObserver " + i16 + ' ' + z16, null);
        p0 p0Var = this.f220973d;
        if (i16 > 0) {
            com.tencent.mm.ui.widget.dialog.o3 o3Var = p0Var.f221052c;
            if (o3Var.h()) {
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, i16);
                valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
                valueAnimatorOfInt.addUpdateListener(new j0(p0Var, o3Var));
                valueAnimatorOfInt.addListener(new k0(o3Var));
                valueAnimatorOfInt.setDuration(200L);
                valueAnimatorOfInt.start();
                return;
            }
            return;
        }
        com.tencent.mm.ui.widget.dialog.o3 o3Var2 = p0Var.f221052c;
        if (o3Var2.h()) {
            ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(o3Var2.f198538g.getPaddingBottom(), 0);
            valueAnimatorOfInt2.setInterpolator(new DecelerateInterpolator());
            valueAnimatorOfInt2.addUpdateListener(new h0(o3Var2));
            valueAnimatorOfInt2.addListener(new i0(o3Var2));
            valueAnimatorOfInt2.setDuration(200L);
            valueAnimatorOfInt2.start();
        }
    }
}
