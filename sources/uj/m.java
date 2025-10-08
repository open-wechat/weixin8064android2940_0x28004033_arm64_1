package uj;

import android.animation.ValueAnimator;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;

/* loaded from: classes13.dex */
public class m implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public float f373379d = 0.0f;

    /* renamed from: e */
    public float f373380e = 0.0f;

    /* renamed from: f */
    public int f373381f = 0;

    /* renamed from: g */
    public final float f373382g;

    /* renamed from: h */
    public final /* synthetic */ o f373383h;

    public m(o oVar, float f16) {
        this.f373383h = oVar;
        this.f373382g = (float) Math.pow(oVar.f373387e / f16, 0.25d);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fCenterY;
        float fCenterX;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue("deltaY")).floatValue();
        float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue("deltaX")).floatValue();
        int i16 = this.f373381f;
        o oVar = this.f373383h;
        if (i16 < 4 && oVar.f373390h) {
            Matrix mainMatrix = oVar.f373385c.getMainMatrix();
            float f16 = this.f373382g;
            mainMatrix.postScale(f16, f16);
            this.f373381f++;
        }
        RectF curValidImageRect = oVar.f373385c.getCurValidImageRect();
        Rect boardRect = oVar.f373385c.getBoardRect();
        if (oVar.f373391i) {
            float f17 = curValidImageRect.top;
            int i17 = boardRect.top;
            float f18 = f17 > ((float) i17) ? i17 - f17 : 0.0f;
            float f19 = curValidImageRect.right;
            int i18 = boardRect.right;
            float f26 = f19 < ((float) i18) ? i18 - f19 : 0.0f;
            float f27 = curValidImageRect.bottom;
            int i19 = boardRect.bottom;
            if (f27 < i19) {
                f18 = i19 - f27;
            }
            fCenterY = f18;
            float f28 = curValidImageRect.left;
            int i26 = boardRect.left;
            fCenterX = f28 > ((float) i26) ? i26 - f28 : f26;
        } else {
            float f29 = oVar.f373388f + (fFloatValue2 - this.f373380e);
            oVar.f373388f = f29;
            oVar.f373389g += fFloatValue - this.f373379d;
            fCenterX = f29 - curValidImageRect.centerX();
            fCenterY = oVar.f373389g - curValidImageRect.centerY();
        }
        oVar.f373385c.getMainMatrix().postTranslate(fCenterX, fCenterY);
        oVar.f373385c.postInvalidate();
        this.f373379d = fFloatValue;
        this.f373380e = fFloatValue2;
    }
}
