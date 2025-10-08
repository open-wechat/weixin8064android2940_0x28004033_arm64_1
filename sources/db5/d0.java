package db5;

/* loaded from: classes6.dex */
public final class d0 implements c0 {

    /* renamed from: b */
    public final float f209851b;

    /* renamed from: c */
    public final float f209852c;

    public d0(float f16, float f17, int i16, kotlin.jvm.internal.i iVar) {
        f16 = (i16 & 1) != 0 ? 2.5f : f16;
        f17 = (i16 & 2) != 0 ? 5.0f : f17;
        this.f209851b = f16;
        this.f209852c = f17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d0.class != obj.getClass()) {
            return false;
        }
        d0 d0Var = (d0) obj;
        if (this.f209851b == d0Var.f209851b) {
            return (this.f209852c > d0Var.f209852c ? 1 : (this.f209852c == d0Var.f209852c ? 0 : -1)) == 0;
        }
        return false;
    }

    public int hashCode() {
        return (Float.hashCode(this.f209851b) * 31) + Float.hashCode(this.f209852c);
    }

    public String toString() {
        return "LongImageDecider(" + this.f209851b + ':' + this.f209852c + ')';
    }
}
