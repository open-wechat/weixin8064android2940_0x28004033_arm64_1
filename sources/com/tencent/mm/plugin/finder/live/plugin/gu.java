package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.PointF;
import android.view.animation.Interpolator;

/* loaded from: classes3.dex */
public final class gu implements Interpolator {

    /* renamed from: a, reason: collision with root package name */
    public final float f106790a;

    /* renamed from: b, reason: collision with root package name */
    public final float f106791b;

    public gu(PointF divide) {
        kotlin.jvm.internal.o.g(divide, "divide");
        this.f106790a = divide.x;
        this.f106791b = divide.y;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f16) {
        float f17 = this.f106790a;
        float f18 = this.f106791b;
        if (f16 < f17) {
            return (f16 / f17) * f18;
        }
        float f19 = 1;
        return f18 + (((f16 - f17) / (f19 - f17)) * (f19 - f18));
    }
}
