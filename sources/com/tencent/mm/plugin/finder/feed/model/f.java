package com.tencent.mm.plugin.finder.feed.model;

/* loaded from: classes2.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final Integer f101978a;

    /* renamed from: b, reason: collision with root package name */
    public final com.tencent.mm.protobuf.g f101979b;

    public f(Integer num, com.tencent.mm.protobuf.g gVar) {
        this.f101978a = num;
        this.f101979b = gVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return kotlin.jvm.internal.o.b(this.f101978a, fVar.f101978a) && kotlin.jvm.internal.o.b(this.f101979b, fVar.f101979b);
    }

    public int hashCode() {
        Integer num = this.f101978a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        com.tencent.mm.protobuf.g gVar = this.f101979b;
        return iHashCode + (gVar != null ? gVar.hashCode() : 0);
    }

    public String toString() {
        return "FeedRequestExtInfo(byPassInfoType=" + this.f101978a + ", byPassInfo=" + this.f101979b + ')';
    }
}
