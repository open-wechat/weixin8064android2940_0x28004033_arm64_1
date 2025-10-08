package wg1;

/* loaded from: classes5.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f391892a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f391893b;

    public a(boolean z16, boolean z17) {
        this.f391892a = z16;
        this.f391893b = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f391892a == aVar.f391892a && this.f391893b == aVar.f391893b;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.f391892a) * 31) + Boolean.hashCode(this.f391893b);
    }

    public String toString() {
        return "BackupExtraInfo(isRoam=" + this.f391892a + ", isTextOnly=" + this.f391893b + ')';
    }
}
