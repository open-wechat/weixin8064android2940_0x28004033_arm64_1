package gk;

import android.animation.ValueAnimator;
import android.graphics.Matrix;
import android.graphics.RectF;

/* loaded from: classes13.dex */
public class j implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: e, reason: collision with root package name */
    public float f247783e;

    /* renamed from: g, reason: collision with root package name */
    public float f247785g;

    /* renamed from: i, reason: collision with root package name */
    public float f247787i;

    /* renamed from: m, reason: collision with root package name */
    public float f247788m;

    /* renamed from: n, reason: collision with root package name */
    public final float f247789n;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ float f247791p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ float f247792q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ u f247793r;

    /* renamed from: d, reason: collision with root package name */
    public int f247782d = 0;

    /* renamed from: f, reason: collision with root package name */
    public float f247784f = 0.0f;

    /* renamed from: h, reason: collision with root package name */
    public float f247786h = 0.0f;

    /* renamed from: o, reason: collision with root package name */
    public int f247790o = 0;

    public j(u uVar, float f16, float f17, float f18) {
        this.f247793r = uVar;
        this.f247791p = f16;
        this.f247792q = f17;
        this.f247787i = f16;
        this.f247788m = f17;
        this.f247789n = (float) Math.pow(f18, 0.0833333358168602d);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i16 = this.f247790o;
        u uVar = this.f247793r;
        if (i16 < 12) {
            Matrix matrixH = uVar.h();
            float fCenterX = uVar.f247814v.centerX() + this.f247784f;
            float fCenterY = uVar.f247814v.centerY() + this.f247786h;
            float f16 = this.f247789n;
            matrixH.postScale(f16, f16, fCenterX, fCenterY);
            uVar.f247813u.postScale(f16, f16, uVar.f247814v.centerX() + this.f247784f, uVar.f247814v.centerY() + this.f247786h);
            this.f247790o++;
        }
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue("rotation")).intValue();
        int iIntValue2 = ((Integer) valueAnimator.getAnimatedValue("deltaX")).intValue();
        int iIntValue3 = ((Integer) valueAnimator.getAnimatedValue("deltaY")).intValue();
        Matrix matrixH2 = uVar.h();
        float f17 = iIntValue - this.f247782d;
        float f18 = this.f247784f;
        float f19 = this.f247791p;
        float f26 = this.f247786h;
        float f27 = this.f247792q;
        matrixH2.postRotate(f17, f18 + f19, f26 + f27);
        uVar.f247813u.postRotate(iIntValue - this.f247782d, f19 + this.f247784f, f27 + this.f247786h);
        RectF rectF = new RectF();
        rectF.set(uVar.f247814v);
        uVar.f247813u.mapRect(rectF);
        float f28 = iIntValue2;
        float f29 = this.f247787i + (f28 - this.f247783e);
        this.f247787i = f29;
        float f36 = iIntValue3;
        this.f247788m += f36 - this.f247785g;
        this.f247784f = f29 - rectF.centerX();
        this.f247786h = this.f247788m - rectF.centerY();
        uVar.h().postTranslate(this.f247784f, this.f247786h);
        uVar.f247813u.postTranslate(this.f247784f, this.f247786h);
        uVar.q();
        this.f247782d = iIntValue;
        this.f247783e = f28;
        this.f247785g = f36;
    }
}
