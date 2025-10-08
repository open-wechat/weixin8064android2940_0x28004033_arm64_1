package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes5.dex */
public final class r6 extends u6 {

    /* renamed from: a, reason: collision with root package name */
    public final String f80230a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r6(String desc) {
        super(null);
        kotlin.jvm.internal.o.g(desc, "desc");
        this.f80230a = desc;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.u6
    public int a() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r6) && kotlin.jvm.internal.o.b(this.f80230a, ((r6) obj).f80230a);
    }

    public int hashCode() {
        return this.f80230a.hashCode();
    }

    public String toString() {
        return "DESC(" + this.f80230a + ')';
    }
}
