package n10;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class j implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ ViewGroup.LayoutParams f308130d;

    /* renamed from: e */
    public final /* synthetic */ i0 f308131e;

    public j(ViewGroup.LayoutParams layoutParams, i0 i0Var) {
        this.f308130d = layoutParams;
        this.f308131e = i0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ViewGroup.LayoutParams layoutParams = this.f308130d;
        layoutParams.height = iIntValue;
        hl.b bVarL3 = this.f308131e.L3();
        if (bVarL3.f262482e == null) {
            bVarL3.f262482e = (LinearLayout) bVarL3.f262478a.findViewById(R.id.dfl);
        }
        bVarL3.f262482e.setLayoutParams(layoutParams);
    }
}
