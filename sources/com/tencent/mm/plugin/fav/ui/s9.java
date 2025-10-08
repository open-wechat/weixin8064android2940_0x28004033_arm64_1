package com.tencent.mm.plugin.fav.ui;

/* loaded from: classes5.dex */
public final class s9 {

    /* renamed from: a, reason: collision with root package name */
    public final int f95760a;

    /* renamed from: b, reason: collision with root package name */
    public final int f95761b;

    public s9(int i16, int i17) {
        this.f95760a = i16;
        this.f95761b = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s9)) {
            return false;
        }
        s9 s9Var = (s9) obj;
        return this.f95760a == s9Var.f95760a && this.f95761b == s9Var.f95761b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f95760a) * 31) + Integer.hashCode(this.f95761b);
    }

    public String toString() {
        return "FavSortItem(type=" + this.f95760a + ", count=" + this.f95761b + ')';
    }
}
