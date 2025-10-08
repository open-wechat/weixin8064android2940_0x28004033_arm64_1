package com.tencent.mm.plugin.finder.live.viewmodel;

/* loaded from: classes.dex */
public final class m2 {

    /* renamed from: a, reason: collision with root package name */
    public final int f110789a;

    /* renamed from: b, reason: collision with root package name */
    public final String f110790b;

    /* renamed from: c, reason: collision with root package name */
    public final String f110791c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f110792d;

    /* renamed from: e, reason: collision with root package name */
    public final l2 f110793e;

    public m2(int i16, String title, String desc, boolean z16, l2 l2Var) {
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(desc, "desc");
        this.f110789a = i16;
        this.f110790b = title;
        this.f110791c = desc;
        this.f110792d = z16;
        this.f110793e = l2Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m2)) {
            return false;
        }
        m2 m2Var = (m2) obj;
        return this.f110789a == m2Var.f110789a && kotlin.jvm.internal.o.b(this.f110790b, m2Var.f110790b) && kotlin.jvm.internal.o.b(this.f110791c, m2Var.f110791c) && this.f110792d == m2Var.f110792d && kotlin.jvm.internal.o.b(this.f110793e, m2Var.f110793e);
    }

    public int hashCode() {
        int iHashCode = ((((((Integer.hashCode(this.f110789a) * 31) + this.f110790b.hashCode()) * 31) + this.f110791c.hashCode()) * 31) + Boolean.hashCode(this.f110792d)) * 31;
        l2 l2Var = this.f110793e;
        return iHashCode + (l2Var == null ? 0 : l2Var.hashCode());
    }

    public String toString() {
        return "VisibleInfo(type=" + this.f110789a + ", title=" + this.f110790b + ", desc=" + this.f110791c + ", isChosen=" + this.f110792d + ", subInfo=" + this.f110793e + ')';
    }

    public /* synthetic */ m2(int i16, String str, String str2, boolean z16, l2 l2Var, int i17, kotlin.jvm.internal.i iVar) {
        this(i16, str, str2, z16, (i17 & 16) != 0 ? null : l2Var);
    }
}
