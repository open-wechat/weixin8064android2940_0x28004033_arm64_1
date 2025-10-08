package m22;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class g implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ h f302054d;

    public g(h hVar) {
        this.f302054d = hVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator anim) {
        o.g(anim, "anim");
        WxRecyclerView foldRecyclerView = this.f302054d.getFoldRecyclerView();
        if (foldRecyclerView != null) {
            Object animatedValue = anim.getAnimatedValue();
            o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) animatedValue).intValue();
            ViewGroup.LayoutParams layoutParams = foldRecyclerView.getLayoutParams();
            layoutParams.height = iIntValue;
            foldRecyclerView.setLayoutParams(layoutParams);
        }
    }
}
