package w0;

import j1.d5;

/* loaded from: classes12.dex */
public final class g0 implements s1 {

    /* renamed from: d */
    public final d5 f387887d;

    /* renamed from: e */
    public final d5 f387888e;

    /* renamed from: f */
    public final d5 f387889f;

    public g0(d5 isPressed, d5 isHovered, d5 isFocused) {
        kotlin.jvm.internal.o.g(isPressed, "isPressed");
        kotlin.jvm.internal.o.g(isHovered, "isHovered");
        kotlin.jvm.internal.o.g(isFocused, "isFocused");
        this.f387887d = isPressed;
        this.f387888e = isHovered;
        this.f387889f = isFocused;
    }

    @Override // w0.s1
    public void b(c2.f fVar) {
        kotlin.jvm.internal.o.g(fVar, "<this>");
        q2.o0 o0Var = (q2.o0) fVar;
        o0Var.b();
        if (((Boolean) this.f387887d.getValue()).booleanValue()) {
            int i16 = a2.y.f778k;
            c2.h.g(fVar, a2.y.b(a2.y.f769b, 0.3f, 0.0f, 0.0f, 0.0f, 14, null), 0L, o0Var.a(), 0.0f, null, null, 0, 122, null);
        } else if (((Boolean) this.f387888e.getValue()).booleanValue() || ((Boolean) this.f387889f.getValue()).booleanValue()) {
            int i17 = a2.y.f778k;
            c2.h.g(fVar, a2.y.b(a2.y.f769b, 0.1f, 0.0f, 0.0f, 0.0f, 14, null), 0L, o0Var.a(), 0.0f, null, null, 0, 122, null);
        }
    }
}
