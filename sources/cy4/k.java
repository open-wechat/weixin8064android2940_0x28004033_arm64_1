package cy4;

import android.animation.ValueAnimator;
import android.view.Window;

/* loaded from: classes3.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ m f206872d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(m mVar) {
        super(1);
        this.f206872d = mVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ValueAnimator anim = (ValueAnimator) obj;
        kotlin.jvm.internal.o.g(anim, "anim");
        Window window = this.f206872d.f206876f.getActivity().getWindow();
        Object animatedValue = anim.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        window.setStatusBarColor(((Integer) animatedValue).intValue());
        return oh5.f0.f319900a;
    }
}
