package com.google.protobuf;

/* loaded from: classes14.dex */
public final class j6 {

    /* renamed from: a */
    public final r3 f26856a;

    /* renamed from: b */
    public final v5[] f26857b;

    /* renamed from: c */
    public String[] f26858c;

    /* renamed from: d */
    public final x5[] f26859d;

    /* renamed from: e */
    public volatile boolean f26860e = false;

    public j6(r3 r3Var, String[] strArr) {
        this.f26856a = r3Var;
        this.f26858c = strArr;
        this.f26857b = new v5[r3Var.n().size()];
        this.f26859d = new x5[r3Var.p().size()];
    }

    public static x5 a(j6 j6Var, g4 g4Var) {
        j6Var.getClass();
        if (g4Var.f26747h == j6Var.f26856a) {
            return j6Var.f26859d[g4Var.f26743d];
        }
        throw new IllegalArgumentException("OneofDescriptor does not match message type.");
    }

    public static v5 b(j6 j6Var, b4 b4Var) {
        j6Var.getClass();
        if (b4Var.f26531n != j6Var.f26856a) {
            throw new IllegalArgumentException("FieldDescriptor does not match message type.");
        }
        if (b4Var.o()) {
            throw new IllegalArgumentException("This type does not have extensions.");
        }
        return j6Var.f26857b[b4Var.f26524d];
    }

    public j6 c(Class cls, Class cls2) {
        if (this.f26860e) {
            return this;
        }
        synchronized (this) {
            if (this.f26860e) {
                return this;
            }
            int length = this.f26857b.length;
            int i16 = 0;
            while (true) {
                if (i16 >= length) {
                    break;
                }
                b4 b4Var = (b4) this.f26856a.n().get(i16);
                g4 g4Var = b4Var.f26533p;
                String str = g4Var != null ? this.f26858c[g4Var.f26743d + length] : null;
                if (b4Var.l1()) {
                    z3 z3Var = b4Var.f26530m.f26475d;
                    if (z3Var == z3.MESSAGE) {
                        if (b4Var.p()) {
                            this.f26857b[i16] = new w5(b4Var, this.f26858c[i16], cls, cls2);
                        } else {
                            this.f26857b[i16] = new c6(b4Var, this.f26858c[i16], cls, cls2);
                        }
                    } else if (z3Var == z3.ENUM) {
                        this.f26857b[i16] = new y5(b4Var, this.f26858c[i16], cls, cls2);
                    } else {
                        this.f26857b[i16] = new b6(b4Var, this.f26858c[i16], cls, cls2);
                    }
                } else {
                    z3 z3Var2 = b4Var.f26530m.f26475d;
                    if (z3Var2 == z3.MESSAGE) {
                        this.f26857b[i16] = new h6(b4Var, this.f26858c[i16], cls, cls2, str);
                    } else if (z3Var2 == z3.ENUM) {
                        this.f26857b[i16] = new d6(b4Var, this.f26858c[i16], cls, cls2, str);
                    } else if (z3Var2 == z3.STRING) {
                        this.f26857b[i16] = new i6(b4Var, this.f26858c[i16], cls, cls2, str);
                    } else {
                        this.f26857b[i16] = new g6(b4Var, this.f26858c[i16], cls, cls2, str);
                    }
                }
                i16++;
            }
            int length2 = this.f26859d.length;
            for (int i17 = 0; i17 < length2; i17++) {
                this.f26859d[i17] = new x5(this.f26856a, i17, this.f26858c[i17 + length], cls, cls2);
            }
            this.f26860e = true;
            this.f26858c = null;
            return this;
        }
    }
}
