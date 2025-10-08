package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes2.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final long f119893a;

    /* renamed from: b, reason: collision with root package name */
    public final String f119894b;

    public k(long j16, String objectNonceId) {
        kotlin.jvm.internal.o.g(objectNonceId, "objectNonceId");
        this.f119893a = j16;
        this.f119894b = objectNonceId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f119893a == kVar.f119893a && kotlin.jvm.internal.o.b(this.f119894b, kVar.f119894b);
    }

    public int hashCode() {
        return (Long.hashCode(this.f119893a) * 31) + this.f119894b.hashCode();
    }

    public String toString() {
        return "FeedAndNonceId(feedId=" + this.f119893a + ", objectNonceId=" + this.f119894b + ')';
    }
}
