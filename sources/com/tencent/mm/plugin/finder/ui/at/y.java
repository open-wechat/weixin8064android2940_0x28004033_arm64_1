package com.tencent.mm.plugin.finder.ui.at;

/* loaded from: classes.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final String f121250a;

    /* renamed from: b, reason: collision with root package name */
    public final long f121251b;

    public y(String name, long j16) {
        kotlin.jvm.internal.o.g(name, "name");
        this.f121250a = name;
        this.f121251b = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return kotlin.jvm.internal.o.b(this.f121250a, yVar.f121250a) && this.f121251b == yVar.f121251b;
    }

    public int hashCode() {
        return (this.f121250a.hashCode() * 31) + Long.hashCode(this.f121251b);
    }

    public String toString() {
        return "RecentAtBean(name='" + this.f121250a + "', time=" + this.f121251b + ')';
    }
}
