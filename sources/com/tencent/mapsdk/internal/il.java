package com.tencent.mapsdk.internal;

import android.view.animation.Interpolator;
import com.tencent.mapsdk.internal.im;

/* loaded from: classes11.dex */
public final class il extends im {

    /* renamed from: i, reason: collision with root package name */
    private float f31339i;

    /* renamed from: j, reason: collision with root package name */
    private float f31340j;

    public il(float f16, float f17) {
        this.f31339i = f16;
        this.f31340j = f17;
    }

    @Override // com.tencent.mapsdk.internal.im
    public final void a(float f16, Interpolator interpolator) {
        float interpolation = this.f31339i + ((this.f31340j - this.f31339i) * interpolator.getInterpolation(f16));
        im.b bVar = this.f31348h;
        if (bVar != null) {
            bVar.a(interpolation);
        }
    }
}
