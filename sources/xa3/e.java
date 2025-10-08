package xa3;

import wq4.wz0;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final wz0 f421886a;

    /* renamed from: b, reason: collision with root package name */
    public final long f421887b;

    public e(wz0 response, long j16) {
        kotlin.jvm.internal.o.g(response, "response");
        this.f421886a = response;
        this.f421887b = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return kotlin.jvm.internal.o.b(this.f421886a, eVar.f421886a) && this.f421887b == eVar.f421887b;
    }

    public int hashCode() {
        return (this.f421886a.hashCode() * 31) + Long.hashCode(this.f421887b);
    }

    public String toString() {
        return "FinderFeedDetailCache(response=" + this.f421886a + ", timestamp=" + this.f421887b + ')';
    }
}
