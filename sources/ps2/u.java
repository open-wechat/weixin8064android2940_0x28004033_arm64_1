package ps2;

/* loaded from: classes3.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public boolean f330559a;

    public u(boolean z16) {
        this.f330559a = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u) && this.f330559a == ((u) obj).f330559a;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f330559a);
    }

    public String toString() {
        return "BooleanBox(value=" + this.f330559a + ')';
    }
}
