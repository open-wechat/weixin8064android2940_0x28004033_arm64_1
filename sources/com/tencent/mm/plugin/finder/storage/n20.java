package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes5.dex */
public final class n20 {

    /* renamed from: a, reason: collision with root package name */
    public final int f120069a;

    /* renamed from: b, reason: collision with root package name */
    public final String f120070b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f120071c;

    public n20(int i16, String exptKey, Object data) {
        kotlin.jvm.internal.o.g(exptKey, "exptKey");
        kotlin.jvm.internal.o.g(data, "data");
        this.f120069a = i16;
        this.f120070b = exptKey;
        this.f120071c = data;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n20)) {
            return false;
        }
        n20 n20Var = (n20) obj;
        return this.f120069a == n20Var.f120069a && kotlin.jvm.internal.o.b(this.f120070b, n20Var.f120070b) && kotlin.jvm.internal.o.b(this.f120071c, n20Var.f120071c);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f120069a) * 31) + this.f120070b.hashCode()) * 31) + this.f120071c.hashCode();
    }

    public String toString() {
        return "FinderInitExptBuff(cmdId=" + this.f120069a + ", exptKey=" + this.f120070b + ", data=" + this.f120071c + ')';
    }
}
