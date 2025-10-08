package bq0;

import android.animation.ValueAnimator;
import android.view.View;
import di5.p;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class d implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Integer f17372d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f17373e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f17374f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f17375g;

    public d(Integer num, View view, m9.c cVar, int i16, p pVar, float f16) {
        this.f17372d = num;
        this.f17373e = view;
        this.f17374f = pVar;
        this.f17375g = f16;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        Integer num = this.f17372d;
        if (num != null) {
            Integer numEvaluate = m9.c.f303593a.evaluate(fFloatValue, 0, num);
            o.f(numEvaluate, "evaluate(...)");
            this.f17373e.setBackgroundColor(numEvaluate.intValue());
        }
        this.f17374f.invoke(Float.valueOf(this.f17375g * fFloatValue), Float.valueOf(fFloatValue));
    }
}
