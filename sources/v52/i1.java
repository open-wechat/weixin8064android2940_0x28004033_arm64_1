package v52;

import wq4.rv1;

/* loaded from: classes2.dex */
public final class i1 {

    /* renamed from: a, reason: collision with root package name */
    public final rv1 f378504a;

    /* renamed from: b, reason: collision with root package name */
    public final int f378505b;

    public i1(rv1 noticeInfo, int i16) {
        kotlin.jvm.internal.o.g(noticeInfo, "noticeInfo");
        this.f378504a = noticeInfo;
        this.f378505b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i1)) {
            return false;
        }
        i1 i1Var = (i1) obj;
        return kotlin.jvm.internal.o.b(this.f378504a, i1Var.f378504a) && this.f378505b == i1Var.f378505b;
    }

    public int hashCode() {
        return (this.f378504a.hashCode() * 31) + Integer.hashCode(this.f378505b);
    }

    public String toString() {
        return "CacheValue(noticeInfo=" + this.f378504a + ", saveTimeSec=" + this.f378505b + ')';
    }
}
