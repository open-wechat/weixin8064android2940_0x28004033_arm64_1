package jp2;

/* loaded from: classes6.dex */
public final class a0 implements c {

    /* renamed from: a, reason: collision with root package name */
    public final int f281703a;

    /* renamed from: b, reason: collision with root package name */
    public final float f281704b;

    public a0(int i16, float f16) {
        this.f281703a = i16;
        this.f281704b = f16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return this.f281703a == a0Var.f281703a && Float.compare(this.f281704b, a0Var.f281704b) == 0;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f281703a) * 31) + Float.hashCode(this.f281704b);
    }

    public String toString() {
        return "Config(maxLineType=" + this.f281703a + ", lineSpacingExtraDp=" + this.f281704b + ')';
    }
}
