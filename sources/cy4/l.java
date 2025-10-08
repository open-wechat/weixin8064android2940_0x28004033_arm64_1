package cy4;

import android.animation.ValueAnimator;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ m f206873d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar) {
        super(1);
        this.f206873d = mVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ValueAnimator anim = (ValueAnimator) obj;
        kotlin.jvm.internal.o.g(anim, "anim");
        m mVar = this.f206873d;
        ViewGroup.LayoutParams layoutParams = mVar.getLayoutParams();
        Object animatedValue = anim.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.height = ((Integer) animatedValue).intValue();
        mVar.setLayoutParams(mVar.getLayoutParams());
        return oh5.f0.f319900a;
    }
}
