package os2;

/* loaded from: classes3.dex */
public final class d extends ft4.b {

    /* renamed from: b, reason: collision with root package name */
    public final boolean f322121b;

    public d(boolean z16) {
        this.f322121b = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.f322121b == ((d) obj).f322121b;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f322121b);
    }

    public String toString() {
        return "SearchEditTextFocusChangeAction(hasFocus=" + this.f322121b + ')';
    }
}
