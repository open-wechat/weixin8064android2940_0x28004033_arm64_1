package com.tencent.mm.vfs;

/* loaded from: classes10.dex */
public final class k6 {

    /* renamed from: a, reason: collision with root package name */
    public final int f199718a;

    /* renamed from: b, reason: collision with root package name */
    public final String f199719b;

    /* renamed from: c, reason: collision with root package name */
    public final x1 f199720c;

    public k6(int i16, String str, x1 entry) {
        kotlin.jvm.internal.o.g(entry, "entry");
        this.f199718a = i16;
        this.f199719b = str;
        this.f199720c = entry;
    }

    public final x1 a() {
        return this.f199720c;
    }

    public final String b() {
        return this.f199719b;
    }

    public final int c() {
        return this.f199718a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k6)) {
            return false;
        }
        k6 k6Var = (k6) obj;
        return this.f199718a == k6Var.f199718a && kotlin.jvm.internal.o.b(this.f199719b, k6Var.f199719b) && kotlin.jvm.internal.o.b(this.f199720c, k6Var.f199720c);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f199718a) * 31;
        String str = this.f199719b;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f199720c.hashCode();
    }

    public String toString() {
        return "TaggedFileEntry(tag=" + this.f199718a + ", fsName=" + this.f199719b + ", entry=" + this.f199720c + ')';
    }
}
