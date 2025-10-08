package fd;

import android.animation.ValueAnimator;

/* loaded from: classes8.dex */
public class d implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final int f227822d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f227823e;

    public d(e eVar) {
        this.f227823e = eVar;
        this.f227822d = eVar.a();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        e eVar = this.f227823e;
        eVar.f227825a.h(((Float) valueAnimator.getAnimatedValue()).floatValue() * this.f227822d);
        eVar.f227825a.requestLayout();
    }
}
