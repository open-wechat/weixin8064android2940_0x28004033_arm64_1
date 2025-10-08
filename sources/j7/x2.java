package j7;

import android.graphics.Path;

/* loaded from: classes14.dex */
public class x2 implements b1 {

    /* renamed from: a, reason: collision with root package name */
    public final Path f278034a = new Path();

    /* renamed from: b, reason: collision with root package name */
    public float f278035b;

    /* renamed from: c, reason: collision with root package name */
    public float f278036c;

    public x2(a1 a1Var) {
        if (a1Var == null) {
            return;
        }
        a1Var.h(this);
    }

    @Override // j7.b1
    public void a(float f16, float f17) {
        this.f278034a.moveTo(f16, f17);
        this.f278035b = f16;
        this.f278036c = f17;
    }

    @Override // j7.b1
    public void b(float f16, float f17) {
        this.f278034a.lineTo(f16, f17);
        this.f278035b = f16;
        this.f278036c = f17;
    }

    @Override // j7.b1
    public void c(float f16, float f17, float f18, float f19) {
        this.f278034a.quadTo(f16, f17, f18, f19);
        this.f278035b = f18;
        this.f278036c = f19;
    }

    @Override // j7.b1
    public void close() {
        this.f278034a.close();
    }

    @Override // j7.b1
    public void d(float f16, float f17, float f18, float f19, float f26, float f27) {
        this.f278034a.cubicTo(f16, f17, f18, f19, f26, f27);
        this.f278035b = f26;
        this.f278036c = f27;
    }

    @Override // j7.b1
    public void e(float f16, float f17, float f18, boolean z16, boolean z17, float f19, float f26) {
        f3.a(this.f278035b, this.f278036c, f16, f17, f18, z16, z17, f19, f26, this);
        this.f278035b = f19;
        this.f278036c = f26;
    }
}
