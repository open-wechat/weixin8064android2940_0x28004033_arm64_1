package t8;

import java.util.Arrays;

/* loaded from: classes15.dex */
public final class q0 {

    /* renamed from: d, reason: collision with root package name */
    public static final q0 f362217d = new q0(new p0[0]);

    /* renamed from: a, reason: collision with root package name */
    public final int f362218a;

    /* renamed from: b, reason: collision with root package name */
    public final p0[] f362219b;

    /* renamed from: c, reason: collision with root package name */
    public int f362220c;

    public q0(p0... p0VarArr) {
        this.f362219b = p0VarArr;
        this.f362218a = p0VarArr.length;
    }

    public int a(p0 p0Var) {
        for (int i16 = 0; i16 < this.f362218a; i16++) {
            if (this.f362219b[i16] == p0Var) {
                return i16;
            }
        }
        return -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q0.class != obj.getClass()) {
            return false;
        }
        q0 q0Var = (q0) obj;
        return this.f362218a == q0Var.f362218a && Arrays.equals(this.f362219b, q0Var.f362219b);
    }

    public int hashCode() {
        if (this.f362220c == 0) {
            this.f362220c = Arrays.hashCode(this.f362219b);
        }
        return this.f362220c;
    }
}
