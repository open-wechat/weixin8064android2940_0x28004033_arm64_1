package com.tencent.mm.plugin.finder.assist;

/* loaded from: classes3.dex */
public final class x8 {

    /* renamed from: a, reason: collision with root package name */
    public final int f97186a;

    /* renamed from: b, reason: collision with root package name */
    public final String f97187b;

    public x8(int i16, String name) {
        kotlin.jvm.internal.o.g(name, "name");
        this.f97186a = i16;
        this.f97187b = name;
    }

    public final String a() {
        return this.f97187b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x8)) {
            return false;
        }
        x8 x8Var = (x8) obj;
        return this.f97186a == x8Var.f97186a && kotlin.jvm.internal.o.b(this.f97187b, x8Var.f97187b);
    }

    public int hashCode() {
        return (Integer.hashCode(this.f97186a) * 31) + this.f97187b.hashCode();
    }

    public String toString() {
        return "LiveStage(id=" + this.f97186a + ", name=" + this.f97187b + ')';
    }
}
