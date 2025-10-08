package no2;

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* loaded from: classes3.dex */
public final class k extends Animation {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f313010d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f313011e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f313012f;

    public k(l lVar, float f16, float f17) {
        this.f313010d = lVar;
        this.f313011e = f16;
        this.f313012f = f17;
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f16, Transformation transformation) {
        float f17 = this.f313012f;
        float f18 = this.f313011e;
        this.f313010d.b(f18 + (f16 * (f17 - f18)));
    }
}
