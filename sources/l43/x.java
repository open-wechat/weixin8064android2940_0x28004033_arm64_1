package l43;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes3.dex */
public final class x implements j53.e, o {

    /* renamed from: d, reason: collision with root package name */
    public final View f295727d;

    /* renamed from: e, reason: collision with root package name */
    public final n f295728e;

    /* renamed from: f, reason: collision with root package name */
    public final k43.i f295729f;

    /* renamed from: g, reason: collision with root package name */
    public float f295730g;

    /* renamed from: h, reason: collision with root package name */
    public int f295731h;

    /* renamed from: i, reason: collision with root package name */
    public int f295732i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f295733m;

    public x(View content, n layer, k43.i iVar) {
        kotlin.jvm.internal.o.g(content, "content");
        kotlin.jvm.internal.o.g(layer, "layer");
        this.f295727d = content;
        this.f295728e = layer;
        this.f295729f = iVar;
        this.f295730g = 1.0f;
    }

    @Override // j53.e
    public void a(float f16, float f17) {
        int i16;
        int i17 = this.f295732i;
        View view = this.f295727d;
        if (i17 == 0 || this.f295731h == 0) {
            this.f295732i = view.getHeight();
            this.f295731h = view.getWidth();
        }
        if (this.f295731h == 0 || (i16 = this.f295732i) == 0) {
            return;
        }
        float f18 = 1;
        float f19 = f18 - (f17 / i16);
        if (f19 > 1.0f) {
            f19 = 1.0f;
        }
        view.setPivotX(r0 / 2);
        view.setPivotY(this.f295732i / 2);
        view.setScaleX(f19);
        view.setScaleY(f19);
        view.setTranslationX(f16);
        view.setTranslationY(f17);
        k43.i iVar = this.f295729f;
        if (iVar != null) {
            iVar.Q1(f19);
        }
        this.f295730g = f19;
        this.f295728e.e(f18 - f19);
        if (this.f295733m) {
            if (f16 == 0.0f) {
                if (f17 == 0.0f) {
                    this.f295733m = false;
                }
            }
        }
        if (this.f295733m) {
            return;
        }
        if (Math.abs(f16) > 10.0d || Math.abs(f17) > 10.0d) {
            this.f295733m = true;
        }
    }

    @Override // j53.e
    public void b() {
        float f16 = this.f295730g;
        View view = this.f295727d;
        if (f16 < 1.0f) {
            k43.i iVar = this.f295729f;
            if (iVar != null) {
                iVar.G1(view);
                return;
            }
            return;
        }
        view.setPivotX(this.f295731h / 2);
        view.setPivotY(this.f295732i / 2);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
    }

    @Override // j53.e
    public boolean c(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        return this.f295728e.m(event);
    }

    @Override // j53.e
    public boolean d(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        return false;
    }

    @Override // l43.o
    public void i() {
        k43.i iVar = this.f295729f;
        if (iVar != null) {
            iVar.G1(this.f295727d);
        }
    }
}
