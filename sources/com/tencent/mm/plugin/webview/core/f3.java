package com.tencent.mm.plugin.webview.core;

/* loaded from: classes6.dex */
public final class f3 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f171803a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f171804b;

    public f3(boolean z16, boolean z17) {
        this.f171803a = z16;
        this.f171804b = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f3)) {
            return false;
        }
        f3 f3Var = (f3) obj;
        return this.f171803a == f3Var.f171803a && this.f171804b == f3Var.f171804b;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.f171803a) * 31) + Boolean.hashCode(this.f171804b);
    }

    public String toString() {
        return "OverrideUrlResult(override=" + this.f171803a + ", result=" + this.f171804b + ')';
    }
}
