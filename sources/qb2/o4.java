package qb2;

import java.util.List;

/* loaded from: classes3.dex */
public final class o4 {

    /* renamed from: a, reason: collision with root package name */
    public final long f334727a;

    /* renamed from: b, reason: collision with root package name */
    public final List f334728b;

    /* renamed from: c, reason: collision with root package name */
    public final long f334729c;

    public o4(long j16, List comments, long j17) {
        kotlin.jvm.internal.o.g(comments, "comments");
        this.f334727a = j16;
        this.f334728b = comments;
        this.f334729c = j17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o4)) {
            return false;
        }
        o4 o4Var = (o4) obj;
        return this.f334727a == o4Var.f334727a && kotlin.jvm.internal.o.b(this.f334728b, o4Var.f334728b) && this.f334729c == o4Var.f334729c;
    }

    public int hashCode() {
        return (((Long.hashCode(this.f334727a) * 31) + this.f334728b.hashCode()) * 31) + Long.hashCode(this.f334729c);
    }

    public String toString() {
        return "CommentData(liveId=" + this.f334727a + ", comments=" + this.f334728b + ", insertTime=" + this.f334729c + ')';
    }
}
