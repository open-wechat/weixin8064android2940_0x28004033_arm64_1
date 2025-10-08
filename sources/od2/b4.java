package od2;

/* loaded from: classes3.dex */
public final class b4 {

    /* renamed from: a, reason: collision with root package name */
    public String f318010a;

    /* renamed from: b, reason: collision with root package name */
    public final int f318011b;

    /* renamed from: c, reason: collision with root package name */
    public long f318012c;

    /* renamed from: d, reason: collision with root package name */
    public final int f318013d;

    public b4(String comment, int i16, long j16, int i17) {
        kotlin.jvm.internal.o.g(comment, "comment");
        this.f318010a = comment;
        this.f318011b = i16;
        this.f318012c = j16;
        this.f318013d = i17;
    }

    public final int a() {
        int i16 = this.f318011b;
        if (i16 == 0) {
            return 3;
        }
        if (i16 == 1) {
            int i17 = this.f318013d;
            if (i17 == 1 || i17 == 2) {
                return 1;
            }
            if (i17 == 3) {
                return 2;
            }
        }
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b4)) {
            return false;
        }
        b4 b4Var = (b4) obj;
        return kotlin.jvm.internal.o.b(this.f318010a, b4Var.f318010a) && this.f318011b == b4Var.f318011b && this.f318012c == b4Var.f318012c && this.f318013d == b4Var.f318013d;
    }

    public int hashCode() {
        return (((((this.f318010a.hashCode() * 31) + Integer.hashCode(this.f318011b)) * 31) + Long.hashCode(this.f318012c)) * 31) + Integer.hashCode(this.f318013d);
    }

    public String toString() {
        return "FinderFastCommentInfo(comment=" + this.f318010a + ", type=" + this.f318011b + ", lastSendTime=" + this.f318012c + ", wordingType=" + this.f318013d + ')';
    }
}
