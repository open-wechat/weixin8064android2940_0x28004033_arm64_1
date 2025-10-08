package y62;

import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

/* loaded from: classes3.dex */
public final class oh implements com.tencent.mm.ui.tools.w3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ th f431419d;

    public oh(th thVar) {
        this.f431419d = thVar;
    }

    @Override // com.tencent.mm.ui.tools.w3
    public final void n2(int i16, boolean z16) {
        th thVar = this.f431419d;
        com.tencent.mm.ui.widget.dialog.o3 o3Var = thVar.f431792n;
        Boolean boolValueOf = o3Var != null ? Boolean.valueOf(o3Var.h()) : null;
        com.tencent.mm.sdk.platformtools.m2.j(thVar.f431791m, "onKeyboardHeightChanged, height:" + i16 + ", isResized:" + z16 + ",dialog is showing:" + boolValueOf, null);
        if (i16 > 0) {
            com.tencent.mm.ui.widget.dialog.o3 o3Var2 = thVar.f431792n;
            if (o3Var2 == null || !o3Var2.h()) {
                return;
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, i16);
            valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
            valueAnimatorOfInt.addUpdateListener(new wg(thVar, o3Var2));
            valueAnimatorOfInt.addListener(new xg(o3Var2));
            valueAnimatorOfInt.setDuration(200L);
            valueAnimatorOfInt.start();
            return;
        }
        com.tencent.mm.ui.widget.dialog.o3 o3Var3 = thVar.f431792n;
        if (o3Var3 == null || !o3Var3.h()) {
            return;
        }
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(o3Var3.f198538g.getPaddingBottom(), 0);
        valueAnimatorOfInt2.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfInt2.addUpdateListener(new ug(o3Var3));
        valueAnimatorOfInt2.addListener(new vg(o3Var3));
        valueAnimatorOfInt2.setDuration(200L);
        valueAnimatorOfInt2.start();
    }
}
