package iu4;

import java.util.List;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final List f272565a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f272566b;

    /* renamed from: c, reason: collision with root package name */
    public final long f272567c;

    /* renamed from: d, reason: collision with root package name */
    public final long f272568d;

    public h(List data, boolean z16, long j16, long j17) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f272565a = data;
        this.f272566b = z16;
        this.f272567c = j16;
        this.f272568d = j17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.o.b(this.f272565a, hVar.f272565a) && this.f272566b == hVar.f272566b && this.f272567c == hVar.f272567c && this.f272568d == hVar.f272568d;
    }

    public int hashCode() {
        return (((((this.f272565a.hashCode() * 31) + Boolean.hashCode(this.f272566b)) * 31) + Long.hashCode(this.f272567c)) * 31) + Long.hashCode(this.f272568d);
    }

    public String toString() {
        return "PageDataWrapper(data=" + this.f272565a + ", hasMore=" + this.f272566b + ", minFeedId=" + this.f272567c + ", maxFeedId=" + this.f272568d + ')';
    }
}
