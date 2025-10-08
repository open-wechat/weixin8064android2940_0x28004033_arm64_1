package fk2;

/* loaded from: classes2.dex */
public final class h3 {

    /* renamed from: a, reason: collision with root package name */
    public final String f230351a;

    /* renamed from: b, reason: collision with root package name */
    public long f230352b;

    /* renamed from: c, reason: collision with root package name */
    public long f230353c;

    public h3(String feedId, long j16, long j17) {
        kotlin.jvm.internal.o.g(feedId, "feedId");
        this.f230351a = feedId;
        this.f230352b = j16;
        this.f230353c = j17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h3)) {
            return false;
        }
        h3 h3Var = (h3) obj;
        return kotlin.jvm.internal.o.b(this.f230351a, h3Var.f230351a) && this.f230352b == h3Var.f230352b && this.f230353c == h3Var.f230353c;
    }

    public int hashCode() {
        return (((this.f230351a.hashCode() * 31) + Long.hashCode(this.f230352b)) * 31) + Long.hashCode(this.f230353c);
    }

    public String toString() {
        return "FinderSearchFeedInfo(feedId=" + this.f230351a + ", stayTimeInMs=" + this.f230352b + ", startPlayTime=" + this.f230353c + ')';
    }
}
