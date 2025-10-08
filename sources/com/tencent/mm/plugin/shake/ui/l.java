package com.tencent.mm.plugin.shake.ui;

import android.view.animation.Transformation;

/* loaded from: classes10.dex */
public class l extends k {

    /* renamed from: g */
    public final int f152540g;

    /* renamed from: h */
    public final int f152541h;

    /* renamed from: i */
    public final float f152542i;

    /* renamed from: m */
    public final float f152543m;

    /* renamed from: n */
    public float f152544n;

    /* renamed from: o */
    public float f152545o;

    /* renamed from: p */
    public final float f152546p;

    /* renamed from: q */
    public float f152547q;

    /* renamed from: r */
    public float f152548r;

    /* renamed from: s */
    public float f152549s;

    /* renamed from: t */
    public float f152550t;

    /* renamed from: u */
    public float f152551u;

    public l(ShakeEggAnimFrame shakeEggAnimFrame, int i16, int i17) {
        super(shakeEggAnimFrame);
        this.f152546p = 0.01f;
        this.f152547q = 0.02f;
        this.f152540g = i16;
        this.f152541h = i17;
        int i18 = ShakeEggAnimFrame.f152339e;
        float fRandom = 0.1f + (((float) Math.random()) * 0.79999995f);
        this.f152542i = fRandom;
        this.f152543m = fRandom;
        this.f152545o = (-0.3f) + (((float) Math.random()) * 0.20000002f);
        a();
    }

    public final void a() {
        float f16 = this.f152545o;
        if (f16 > 0.0f) {
            this.f152547q += this.f152546p;
        }
        this.f152544n = f16;
        this.f152545o = this.f152547q + f16;
        if (f16 > 1.1f) {
            nh5.a.g(null, this.f152534d != null);
            this.f152534d.post(new j(this));
        }
        float f17 = this.f152540g;
        this.f152548r = this.f152542i * f17;
        this.f152549s = this.f152543m * f17;
        float f18 = this.f152544n;
        float f19 = this.f152541h;
        this.f152550t = f18 * f19;
        this.f152551u = this.f152545o * f19;
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f16, Transformation transformation) {
        float f17 = this.f152548r;
        float f18 = this.f152550t;
        float f19 = this.f152549s;
        if (f17 != f19) {
            f17 += (f19 - f17) * f16;
        }
        float f26 = this.f152551u;
        if (f18 != f26) {
            f18 += (f26 - f18) * f16;
        }
        transformation.getMatrix().setTranslate(f17, f18);
        if (f16 == 1.0f) {
            a();
        }
    }

    @Override // android.view.animation.Animation
    public void initialize(int i16, int i17, int i18, int i19) {
        super.initialize(i16, i17, i18, i19);
        setRepeatCount(-1);
        setDuration(this.f152535e);
    }
}
