package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

/* loaded from: classes3.dex */
public final class x0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f89093a;

    /* renamed from: b, reason: collision with root package name */
    public final int f89094b;

    /* renamed from: c, reason: collision with root package name */
    public final String f89095c;

    public x0(String url, int i16, String userName) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(userName, "userName");
        this.f89093a = url;
        this.f89094b = i16;
        this.f89095c = userName;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) obj;
        return kotlin.jvm.internal.o.b(this.f89093a, x0Var.f89093a) && this.f89094b == x0Var.f89094b && kotlin.jvm.internal.o.b(this.f89095c, x0Var.f89095c);
    }

    public int hashCode() {
        return (((this.f89093a.hashCode() * 31) + Integer.hashCode(this.f89094b)) * 31) + this.f89095c.hashCode();
    }

    public String toString() {
        return "ReaderItem(url=" + this.f89093a + ", type=" + this.f89094b + ", userName=" + this.f89095c + ')';
    }
}
