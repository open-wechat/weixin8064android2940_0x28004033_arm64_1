package com.tencent.mm.plugin.finder.view;

/* loaded from: classes.dex */
public final class n4 {

    /* renamed from: a, reason: collision with root package name */
    public final int f124660a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f124661b;

    public n4(int i16, boolean z16) {
        this.f124660a = i16;
        this.f124661b = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n4)) {
            return false;
        }
        n4 n4Var = (n4) obj;
        return this.f124660a == n4Var.f124660a && this.f124661b == n4Var.f124661b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f124660a) * 31) + Boolean.hashCode(this.f124661b);
    }

    public String toString() {
        return "DrawerCreateData(scene=" + this.f124660a + ", safeMode=" + this.f124661b + ')';
    }
}
