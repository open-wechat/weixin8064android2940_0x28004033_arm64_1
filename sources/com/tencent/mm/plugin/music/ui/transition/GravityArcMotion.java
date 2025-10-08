package com.tencent.mm.plugin.music.ui.transition;

import android.content.Context;
import android.graphics.Path;
import android.transition.ArcMotion;
import android.util.AttributeSet;

/* loaded from: classes10.dex */
public class GravityArcMotion extends ArcMotion {

    /* renamed from: g, reason: collision with root package name */
    public static final float f141963g = (float) Math.tan(Math.toRadians(35.0d));

    /* renamed from: a, reason: collision with root package name */
    public float f141964a;

    /* renamed from: b, reason: collision with root package name */
    public float f141965b;

    /* renamed from: c, reason: collision with root package name */
    public float f141966c;

    /* renamed from: d, reason: collision with root package name */
    public float f141967d;

    /* renamed from: e, reason: collision with root package name */
    public float f141968e;

    /* renamed from: f, reason: collision with root package name */
    public float f141969f;

    public GravityArcMotion() {
        this.f141964a = 0.0f;
        this.f141965b = 0.0f;
        this.f141966c = 70.0f;
        this.f141967d = 0.0f;
        this.f141968e = 0.0f;
        this.f141969f = f141963g;
    }

    public static float a(float f16) {
        if (f16 < 0.0f || f16 > 90.0f) {
            throw new IllegalArgumentException("Arc must be between 0 and 90 degrees");
        }
        return (float) Math.tan(Math.toRadians(f16 / 2.0f));
    }

    @Override // android.transition.ArcMotion
    public float getMaximumAngle() {
        return this.f141966c;
    }

    @Override // android.transition.ArcMotion
    public float getMinimumHorizontalAngle() {
        return this.f141964a;
    }

    @Override // android.transition.ArcMotion
    public float getMinimumVerticalAngle() {
        return this.f141965b;
    }

    @Override // android.transition.ArcMotion, android.transition.PathMotion
    public Path getPath(float f16, float f17, float f18, float f19) {
        float fAbs;
        float f26;
        float fAbs2;
        Path path = new Path();
        path.moveTo(f16, f17);
        if (f17 == f19) {
            fAbs = (f16 + f18) / 2.0f;
            fAbs2 = ((this.f141967d * Math.abs(f18 - f16)) / 2.0f) + f17;
        } else if (f16 == f18) {
            fAbs = ((this.f141968e * Math.abs(f19 - f17)) / 2.0f) + f16;
            fAbs2 = (f17 + f19) / 2.0f;
        } else {
            float f27 = f18 - f16;
            float f28 = f19 < f17 ? f17 - f19 : f19 - f17;
            float f29 = (f27 * f27) + (f28 * f28);
            float f36 = (f16 + f18) / 2.0f;
            float f37 = (f17 + f19) / 2.0f;
            float f38 = 0.25f * f29;
            if (Math.abs(f27) < Math.abs(f28)) {
                float f39 = f19 + (f29 / (f28 * 2.0f));
                float f46 = this.f141968e;
                f26 = f38 * f46 * f46;
                fAbs2 = f39;
                fAbs = f18;
            } else {
                fAbs = f18 + (f29 / (f27 * 2.0f));
                float f47 = this.f141967d;
                f26 = f38 * f47 * f47;
                fAbs2 = f19;
            }
            float f48 = f36 - fAbs;
            float f49 = f37 - fAbs2;
            float f56 = (f48 * f48) + (f49 * f49);
            float f57 = this.f141969f;
            float f58 = f38 * f57 * f57;
            if (f56 >= f26) {
                f26 = f56 > f58 ? f58 : 0.0f;
            }
            if (f26 != 0.0f) {
                float fSqrt = (float) Math.sqrt(f26 / f56);
                fAbs = ((fAbs - f36) * fSqrt) + f36;
                fAbs2 = f37 + (fSqrt * (fAbs2 - f37));
            }
        }
        path.cubicTo((f16 + fAbs) / 2.0f, (f17 + fAbs2) / 2.0f, (fAbs + f18) / 2.0f, (fAbs2 + f19) / 2.0f, f18, f19);
        return path;
    }

    @Override // android.transition.ArcMotion
    public void setMaximumAngle(float f16) {
        this.f141966c = f16;
        this.f141969f = a(f16);
    }

    @Override // android.transition.ArcMotion
    public void setMinimumHorizontalAngle(float f16) {
        this.f141964a = f16;
        this.f141967d = a(f16);
    }

    @Override // android.transition.ArcMotion
    public void setMinimumVerticalAngle(float f16) {
        this.f141965b = f16;
        this.f141968e = a(f16);
    }

    public GravityArcMotion(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f141964a = 0.0f;
        this.f141965b = 0.0f;
        this.f141966c = 70.0f;
        this.f141967d = 0.0f;
        this.f141968e = 0.0f;
        this.f141969f = f141963g;
    }
}
