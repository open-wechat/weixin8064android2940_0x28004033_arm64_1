package os2;

/* loaded from: classes3.dex */
public final class e extends ft4.b {

    /* renamed from: b, reason: collision with root package name */
    public final boolean f322122b;

    public e(boolean z16) {
        this.f322122b = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.f322122b == ((e) obj).f322122b;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f322122b);
    }

    public String toString() {
        return "SearchEducationVisibleAction(visible=" + this.f322122b + ')';
    }
}
