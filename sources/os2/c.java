package os2;

/* loaded from: classes3.dex */
public final class c extends ft4.b {

    /* renamed from: b, reason: collision with root package name */
    public final int f322120b;

    public c(int i16) {
        this.f322120b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f322120b == ((c) obj).f322120b;
    }

    public int hashCode() {
        return Integer.hashCode(this.f322120b);
    }

    public String toString() {
        return "KeyboardChangeAction(height=" + this.f322120b + ')';
    }
}
