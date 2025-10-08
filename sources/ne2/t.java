package ne2;

import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.tools.w3;
import com.tencent.mm.ui.widget.dialog.v1;

/* loaded from: classes2.dex */
public final class t implements w3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f310789d;

    public t(w wVar) {
        this.f310789d = wVar;
    }

    @Override // com.tencent.mm.ui.tools.w3
    public final void n2(int i16, boolean z16) {
        m2.j("WishKeyBoardInputWidget", "KeyboardHeightObserver " + i16 + ' ' + z16, null);
        w wVar = this.f310789d;
        if (i16 > 0) {
            v1 v1Var = wVar.f111735g.f389042c;
            if (v1Var.f()) {
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, i16);
                valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
                valueAnimatorOfInt.addUpdateListener(new r(wVar, v1Var));
                valueAnimatorOfInt.setDuration(200L);
                valueAnimatorOfInt.start();
                return;
            }
            return;
        }
        v1 v1Var2 = wVar.f111735g.f389042c;
        if (v1Var2.f()) {
            ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(v1Var2.f198618f.getPaddingBottom(), 0);
            valueAnimatorOfInt2.setInterpolator(new DecelerateInterpolator());
            valueAnimatorOfInt2.addUpdateListener(new q(v1Var2));
            valueAnimatorOfInt2.setDuration(200L);
            valueAnimatorOfInt2.start();
        }
    }
}
