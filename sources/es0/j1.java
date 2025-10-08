package es0;

/* loaded from: classes5.dex */
public final class j1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f223415a;

    /* renamed from: b, reason: collision with root package name */
    public final int f223416b;

    public j1(int i16, int i17) {
        this.f223415a = i16;
        this.f223416b = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j1)) {
            return false;
        }
        j1 j1Var = (j1) obj;
        return this.f223415a == j1Var.f223415a && this.f223416b == j1Var.f223416b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f223415a) * 31) + Integer.hashCode(this.f223416b);
    }

    public String toString() {
        return "TextLayoutInfo(textWidth=" + this.f223415a + ", containerWidth=" + this.f223416b + ')';
    }
}
