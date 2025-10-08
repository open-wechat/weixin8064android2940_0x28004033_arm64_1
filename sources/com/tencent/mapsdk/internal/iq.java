package com.tencent.mapsdk.internal;

import android.view.animation.Interpolator;
import com.tencent.mapsdk.internal.im;

/* loaded from: classes11.dex */
public final class iq extends im {

    /* renamed from: i, reason: collision with root package name */
    private float f31357i;

    /* renamed from: j, reason: collision with root package name */
    private float f31358j;

    /* renamed from: k, reason: collision with root package name */
    private float f31359k;

    /* renamed from: l, reason: collision with root package name */
    private float f31360l;

    public iq(float f16, float f17, float f18, float f19) {
        this.f31357i = f16;
        this.f31358j = f17;
        this.f31359k = f18;
        this.f31360l = f19;
    }

    @Override // com.tencent.mapsdk.internal.im
    public final void a(float f16, Interpolator interpolator) {
        if (f16 < 0.0f) {
            return;
        }
        float f17 = this.f31358j - this.f31357i;
        float f18 = this.f31360l - this.f31359k;
        float interpolation = interpolator.getInterpolation(f16);
        float f19 = this.f31357i + (f17 * interpolation);
        float f26 = this.f31359k + (f18 * interpolation);
        im.b bVar = this.f31348h;
        if (bVar != null) {
            bVar.a(f19, f26);
        }
    }
}
