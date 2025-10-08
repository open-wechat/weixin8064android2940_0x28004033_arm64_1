package lq;

/* loaded from: classes5.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f299194a;

    /* renamed from: b, reason: collision with root package name */
    public final long f299195b;

    /* renamed from: c, reason: collision with root package name */
    public final long f299196c;

    /* renamed from: d, reason: collision with root package name */
    public final int f299197d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f299198e;

    public a(String text, long j16, long j17, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(text, "text");
        this.f299194a = text;
        this.f299195b = j16;
        this.f299196c = j17;
        this.f299197d = i16;
        this.f299198e = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.o.b(this.f299194a, aVar.f299194a) && this.f299195b == aVar.f299195b && this.f299196c == aVar.f299196c && this.f299197d == aVar.f299197d && this.f299198e == aVar.f299198e;
    }

    public int hashCode() {
        return (((((((this.f299194a.hashCode() * 31) + Long.hashCode(this.f299195b)) * 31) + Long.hashCode(this.f299196c)) * 31) + Integer.hashCode(this.f299197d)) * 31) + Boolean.hashCode(this.f299198e);
    }

    public String toString() {
        return "CustomEmojiWeTypeConfig(text=" + this.f299194a + ", showInterval=" + this.f299195b + ", maxShowDuration=" + this.f299196c + ", maxShowCount=" + this.f299197d + ", dismissAfterClicked=" + this.f299198e + ')';
    }
}
