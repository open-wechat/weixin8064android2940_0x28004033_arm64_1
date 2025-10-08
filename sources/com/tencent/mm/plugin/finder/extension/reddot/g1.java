package com.tencent.mm.plugin.finder.extension.reddot;

/* loaded from: classes.dex */
public final class g1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f99729a;

    /* renamed from: b, reason: collision with root package name */
    public final String f99730b;

    public g1(int i16, String msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        this.f99729a = i16;
        this.f99730b = msg;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g1)) {
            return false;
        }
        g1 g1Var = (g1) obj;
        return this.f99729a == g1Var.f99729a && kotlin.jvm.internal.o.b(this.f99730b, g1Var.f99730b);
    }

    public int hashCode() {
        return (Integer.hashCode(this.f99729a) * 31) + this.f99730b.hashCode();
    }

    public String toString() {
        return "{code=" + this.f99729a + " msg=" + this.f99730b + '}';
    }
}
