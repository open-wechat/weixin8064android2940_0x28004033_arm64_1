package w2;

/* loaded from: classes12.dex */
public final class s {

    /* renamed from: b, reason: collision with root package name */
    public static final s f388604b = new s(true);

    /* renamed from: a, reason: collision with root package name */
    public final boolean f388605a;

    public s(boolean z16) {
        this.f388605a = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof s) {
            return this.f388605a == ((s) obj).f388605a;
        }
        return false;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f388605a);
    }

    public String toString() {
        return "PlatformParagraphStyle(includeFontPadding=" + this.f388605a + ')';
    }
}
