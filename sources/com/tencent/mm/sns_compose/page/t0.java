package com.tencent.mm.sns_compose.page;

/* loaded from: classes12.dex */
public final class t0 extends u0 {

    /* renamed from: a, reason: collision with root package name */
    public final iu4.t f183102a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(iu4.t entity) {
        super(null);
        kotlin.jvm.internal.o.g(entity, "entity");
        this.f183102a = entity;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t0) && kotlin.jvm.internal.o.b(this.f183102a, ((t0) obj).f183102a);
    }

    public int hashCode() {
        return this.f183102a.hashCode();
    }

    public String toString() {
        return "Remove(entity=" + this.f183102a + ')';
    }
}
