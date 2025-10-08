package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes5.dex */
public final class t20 {

    /* renamed from: a, reason: collision with root package name */
    public final iw1.b0 f120427a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f120428b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f120429c;

    public t20(iw1.b0 xLabKey, Object data, boolean z16) {
        kotlin.jvm.internal.o.g(xLabKey, "xLabKey");
        kotlin.jvm.internal.o.g(data, "data");
        this.f120427a = xLabKey;
        this.f120428b = data;
        this.f120429c = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t20)) {
            return false;
        }
        t20 t20Var = (t20) obj;
        return kotlin.jvm.internal.o.b(this.f120427a, t20Var.f120427a) && kotlin.jvm.internal.o.b(this.f120428b, t20Var.f120428b) && this.f120429c == t20Var.f120429c;
    }

    public int hashCode() {
        return (((this.f120427a.hashCode() * 31) + this.f120428b.hashCode()) * 31) + Boolean.hashCode(this.f120429c);
    }

    public String toString() {
        return "XLabData(xLabKey=" + this.f120427a + ", data=" + this.f120428b + ", isReadWithHit=" + this.f120429c + ')';
    }
}
