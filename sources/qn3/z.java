package qn3;

import android.view.MotionEvent;
import tw4.f0;

/* loaded from: classes14.dex */
public final class z implements ym3.a {

    /* renamed from: a, reason: collision with root package name */
    public final f0 f338297a;

    public z(f0 currentImageView) {
        kotlin.jvm.internal.o.g(currentImageView, "currentImageView");
        this.f338297a = currentImageView;
    }

    @Override // ym3.a
    public void a(float f16, float f17, float f18) {
        this.f338297a.p(f16, f17, f18);
    }

    @Override // ym3.a
    public float b(float f16, float f17) {
        return this.f338297a.b(f16, f17);
    }

    @Override // ym3.a
    public float c() {
        return this.f338297a.getScaleRate();
    }

    @Override // ym3.a
    public void d(ym3.b bVar) {
    }

    @Override // ym3.a
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // ym3.a
    public float e() {
        return this.f338297a.getScale();
    }

    @Override // ym3.a
    public void f() {
        this.f338297a.i();
    }

    @Override // ym3.a
    public void reset() {
    }
}
