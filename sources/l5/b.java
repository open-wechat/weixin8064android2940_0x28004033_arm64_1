package l5;

import android.animation.ValueAnimator;

/* loaded from: classes12.dex */
public class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ d f295772d;

    /* renamed from: e */
    public final /* synthetic */ e f295773e;

    public b(e eVar, d dVar) {
        this.f295773e = eVar;
        this.f295772d = dVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        e eVar = this.f295773e;
        d dVar = this.f295772d;
        eVar.d(fFloatValue, dVar);
        eVar.a(fFloatValue, dVar, false);
        eVar.invalidateSelf();
    }
}
