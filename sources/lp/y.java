package lp;

import com.tencent.mm.dynamicbackground.view.GradientColorBackgroundView;

/* loaded from: classes9.dex */
public final class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GradientColorBackgroundView f299010d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f299011e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f299012f;

    public y(GradientColorBackgroundView gradientColorBackgroundView, int i16, int i17) {
        this.f299010d = gradientColorBackgroundView;
        this.f299011e = i16;
        this.f299012f = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        GradientColorBackgroundView gradientColorBackgroundView = this.f299010d;
        gradientColorBackgroundView.f61797e = this.f299011e;
        gradientColorBackgroundView.f61798f = this.f299012f;
        gradientColorBackgroundView.f61800h = true;
    }
}
