package ik3;

import android.animation.ValueAnimator;
import android.graphics.Matrix;
import di5.p;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ b f270571d;

    /* renamed from: e */
    public final /* synthetic */ float f270572e;

    /* renamed from: f */
    public final /* synthetic */ float f270573f;

    /* renamed from: g */
    public final /* synthetic */ float f270574g;

    /* renamed from: h */
    public final /* synthetic */ float[] f270575h;

    /* renamed from: i */
    public final /* synthetic */ float[] f270576i;

    /* renamed from: m */
    public final /* synthetic */ p f270577m;

    public a(b bVar, float f16, float f17, float f18, float[] fArr, float[] fArr2, p pVar) {
        this.f270571d = bVar;
        this.f270572e = f16;
        this.f270573f = f17;
        this.f270574g = f18;
        this.f270575h = fArr;
        this.f270576i = fArr2;
        this.f270577m = pVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        Matrix matrix = new Matrix();
        float[] fArr = this.f270571d.f270579b;
        matrix.setTranslate(-fArr[0], -fArr[1]);
        float f16 = 1 - fFloatValue;
        float f17 = (this.f270573f * fFloatValue) + (this.f270572e * f16);
        matrix.postScale(f17, f17);
        matrix.postRotate(this.f270574g);
        float[] fArr2 = this.f270575h;
        float f18 = fArr2[0];
        float[] fArr3 = this.f270576i;
        matrix.postTranslate((fArr3[0] * fFloatValue) + (f18 * f16), (fArr3[1] * fFloatValue) + (fArr2[1] * f16));
        p pVar = this.f270577m;
        if (pVar != null) {
            pVar.invoke(matrix, Boolean.valueOf(fFloatValue == 1.0f));
        }
    }
}
