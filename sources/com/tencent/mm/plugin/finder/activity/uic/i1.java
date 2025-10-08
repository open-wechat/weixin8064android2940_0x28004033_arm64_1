package com.tencent.mm.plugin.finder.activity.uic;

/* loaded from: classes2.dex */
public final class i1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f96402a;

    /* renamed from: b, reason: collision with root package name */
    public final int f96403b;

    public i1(String title, int i16) {
        kotlin.jvm.internal.o.g(title, "title");
        this.f96402a = title;
        this.f96403b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i1)) {
            return false;
        }
        i1 i1Var = (i1) obj;
        return kotlin.jvm.internal.o.b(this.f96402a, i1Var.f96402a) && this.f96403b == i1Var.f96403b;
    }

    public int hashCode() {
        return (this.f96402a.hashCode() * 31) + Integer.hashCode(this.f96403b);
    }

    public String toString() {
        return "MediaTabInfo(title=" + this.f96402a + ", mediaType=" + this.f96403b + ')';
    }
}
