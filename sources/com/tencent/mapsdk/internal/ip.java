package com.tencent.mapsdk.internal;

import android.view.animation.Interpolator;
import com.tencent.mapsdk.internal.im;

/* loaded from: classes11.dex */
public final class ip extends im {

    /* renamed from: i, reason: collision with root package name */
    private float f31352i;

    /* renamed from: j, reason: collision with root package name */
    private float f31353j;

    /* renamed from: k, reason: collision with root package name */
    private float f31354k;

    /* renamed from: l, reason: collision with root package name */
    private float f31355l;

    /* renamed from: m, reason: collision with root package name */
    private float f31356m;

    public ip(float f16, float f17, float f18, float f19, float f26) {
        this.f31352i = f16;
        this.f31353j = f17;
        this.f31354k = f18;
        this.f31355l = f19;
        this.f31356m = f26;
    }

    @Override // com.tencent.mapsdk.internal.im
    public final void a(float f16, Interpolator interpolator) {
        float interpolation = this.f31352i + ((this.f31353j - this.f31352i) * interpolator.getInterpolation(f16));
        im.b bVar = this.f31348h;
        if (bVar != null) {
            bVar.a(interpolation, this.f31354k, this.f31355l, this.f31356m);
        }
    }
}
