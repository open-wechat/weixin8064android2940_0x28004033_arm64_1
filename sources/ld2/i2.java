package ld2;

/* loaded from: classes.dex */
public final class i2 {

    /* renamed from: a, reason: collision with root package name */
    public final String f297678a;

    /* renamed from: b, reason: collision with root package name */
    public final int f297679b;

    public i2(String comboId, int i16) {
        kotlin.jvm.internal.o.g(comboId, "comboId");
        this.f297678a = comboId;
        this.f297679b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i2)) {
            return false;
        }
        i2 i2Var = (i2) obj;
        return kotlin.jvm.internal.o.b(this.f297678a, i2Var.f297678a) && this.f297679b == i2Var.f297679b;
    }

    public int hashCode() {
        return (this.f297678a.hashCode() * 31) + Integer.hashCode(this.f297679b);
    }

    public String toString() {
        return "ClickObject(comboId=" + this.f297678a + ", cnt=" + this.f297679b + ')';
    }
}
