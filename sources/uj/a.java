package uj;

import android.animation.ValueAnimator;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import gk.u;

/* loaded from: classes13.dex */
public class a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final Matrix f373339d;

    /* renamed from: e */
    public final Rect f373340e;

    /* renamed from: f */
    public final /* synthetic */ c f373341f;

    public a(c cVar) {
        this.f373341f = cVar;
        this.f373339d = new Matrix(cVar.f373344d.h());
        this.f373340e = new Rect(cVar.f373348h);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue("deltaY")).floatValue();
        float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue("deltaX")).floatValue();
        float fFloatValue3 = ((Float) valueAnimator.getAnimatedValue("scale")).floatValue();
        float fFloatValue4 = ((Float) valueAnimator.getAnimatedValue("background_alpha")).floatValue();
        c cVar = this.f373341f;
        cVar.f373350j.reset();
        Matrix matrix = cVar.f373350j;
        matrix.postTranslate(fFloatValue2, fFloatValue);
        Rect rect = this.f373340e;
        RectF rectF = new RectF(rect);
        matrix.mapRect(rectF);
        rectF.round(cVar.f373348h);
        matrix.postScale(fFloatValue3, fFloatValue3, cVar.f373348h.centerX(), cVar.f373348h.centerY());
        Matrix matrix2 = new Matrix(this.f373339d);
        matrix2.postConcat(matrix);
        u uVar = cVar.f373344d;
        uVar.h().set(matrix2);
        uVar.B.getClass();
        gf0.c.f237892r.setAlpha((int) (((int) fFloatValue4) * 0.9019608f));
        RectF rectF2 = new RectF(rect);
        matrix.mapRect(rectF2);
        rectF2.round(cVar.f373348h);
        uVar.q();
    }
}
