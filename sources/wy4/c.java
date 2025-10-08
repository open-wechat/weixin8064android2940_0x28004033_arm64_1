package wy4;

/* loaded from: classes12.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final long f418155a;

    /* renamed from: b, reason: collision with root package name */
    public final long f418156b;

    /* renamed from: c, reason: collision with root package name */
    public final long f418157c;

    /* renamed from: d, reason: collision with root package name */
    public final long f418158d;

    /* renamed from: e, reason: collision with root package name */
    public final long f418159e;

    /* renamed from: f, reason: collision with root package name */
    public final String f418160f;

    public c(long j16, long j17, long j18, long j19, long j26, String contentMd5) {
        kotlin.jvm.internal.o.g(contentMd5, "contentMd5");
        this.f418155a = j16;
        this.f418156b = j17;
        this.f418157c = j18;
        this.f418158d = j19;
        this.f418159e = j26;
        this.f418160f = contentMd5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f418155a == cVar.f418155a && this.f418156b == cVar.f418156b && this.f418157c == cVar.f418157c && this.f418158d == cVar.f418158d && this.f418159e == cVar.f418159e && kotlin.jvm.internal.o.b(this.f418160f, cVar.f418160f);
    }

    public int hashCode() {
        return (((((((((Long.hashCode(this.f418155a) * 31) + Long.hashCode(this.f418156b)) * 31) + Long.hashCode(this.f418157c)) * 31) + Long.hashCode(this.f418158d)) * 31) + Long.hashCode(this.f418159e)) * 31) + this.f418160f.hashCode();
    }

    public String toString() {
        return "UrlParseData(biz=" + this.f418155a + ", msgId=" + this.f418156b + ", idx=" + this.f418157c + ", beginOffset=" + this.f418158d + ", endOffset=" + this.f418159e + ", contentMd5=" + this.f418160f + ')';
    }
}
