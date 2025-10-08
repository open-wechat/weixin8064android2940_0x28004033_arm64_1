package cj2;

/* loaded from: classes2.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f24042a;

    /* renamed from: b, reason: collision with root package name */
    public d0 f24043b;

    public c0(boolean z16) {
        this.f24042a = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c0) && this.f24042a == ((c0) obj).f24042a;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f24042a);
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f24042a);
        sb6.append('@');
        sb6.append(this.f24043b);
        return sb6.toString();
    }
}
