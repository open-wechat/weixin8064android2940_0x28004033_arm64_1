package com.tencent.mm.plugin.finder.live.viewmodel;

/* loaded from: classes.dex */
public final class l2 {

    /* renamed from: a, reason: collision with root package name */
    public final int f110756a;

    /* renamed from: b, reason: collision with root package name */
    public final String f110757b;

    /* renamed from: c, reason: collision with root package name */
    public final String f110758c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f110759d;

    public l2(int i16, String title, String desc, boolean z16) {
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(desc, "desc");
        this.f110756a = i16;
        this.f110757b = title;
        this.f110758c = desc;
        this.f110759d = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l2)) {
            return false;
        }
        l2 l2Var = (l2) obj;
        return this.f110756a == l2Var.f110756a && kotlin.jvm.internal.o.b(this.f110757b, l2Var.f110757b) && kotlin.jvm.internal.o.b(this.f110758c, l2Var.f110758c) && this.f110759d == l2Var.f110759d;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f110756a) * 31) + this.f110757b.hashCode()) * 31) + this.f110758c.hashCode()) * 31) + Boolean.hashCode(this.f110759d);
    }

    public String toString() {
        return "SubVisibleInfo(subType=" + this.f110756a + ", title=" + this.f110757b + ", desc=" + this.f110758c + ", isOpen=" + this.f110759d + ')';
    }
}
