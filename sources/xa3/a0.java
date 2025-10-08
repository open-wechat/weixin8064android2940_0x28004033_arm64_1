package xa3;

import wq4.xg4;

/* loaded from: classes.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public final xg4 f421867a;

    /* renamed from: b, reason: collision with root package name */
    public final long f421868b;

    public a0(xg4 response, long j16) {
        kotlin.jvm.internal.o.g(response, "response");
        this.f421867a = response;
        this.f421868b = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return kotlin.jvm.internal.o.b(this.f421867a, a0Var.f421867a) && this.f421868b == a0Var.f421868b;
    }

    public int hashCode() {
        return (this.f421867a.hashCode() * 31) + Long.hashCode(this.f421868b);
    }

    public String toString() {
        return "MusicMvRecommendListCache(response=" + this.f421867a + ", timestamp=" + this.f421868b + ')';
    }
}
