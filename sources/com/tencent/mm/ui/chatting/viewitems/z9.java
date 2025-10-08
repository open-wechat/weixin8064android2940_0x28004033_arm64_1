package com.tencent.mm.ui.chatting.viewitems;

/* loaded from: classes.dex */
public final class z9 {

    /* renamed from: a, reason: collision with root package name */
    public final String f193183a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f193184b;

    public z9(String url, boolean z16) {
        kotlin.jvm.internal.o.g(url, "url");
        this.f193183a = url;
        this.f193184b = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z9)) {
            return false;
        }
        z9 z9Var = (z9) obj;
        return kotlin.jvm.internal.o.b(this.f193183a, z9Var.f193183a) && this.f193184b == z9Var.f193184b;
    }

    public int hashCode() {
        return (this.f193183a.hashCode() * 31) + Boolean.hashCode(this.f193184b);
    }

    public String toString() {
        return "WindowProductImg(url=" + this.f193183a + ", available=" + this.f193184b + ')';
    }

    public /* synthetic */ z9(String str, boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        this(str, (i16 & 2) != 0 ? true : z16);
    }
}
