package com.tencent.mm.ui.chatting.viewitems;

/* loaded from: classes.dex */
public final class j9 {

    /* renamed from: a, reason: collision with root package name */
    public final String f191561a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f191562b;

    public j9(String url, boolean z16) {
        kotlin.jvm.internal.o.g(url, "url");
        this.f191561a = url;
        this.f191562b = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j9)) {
            return false;
        }
        j9 j9Var = (j9) obj;
        return kotlin.jvm.internal.o.b(this.f191561a, j9Var.f191561a) && this.f191562b == j9Var.f191562b;
    }

    public int hashCode() {
        return (this.f191561a.hashCode() * 31) + Boolean.hashCode(this.f191562b);
    }

    public String toString() {
        return "WindowProductImg(url=" + this.f191561a + ", available=" + this.f191562b + ')';
    }

    public /* synthetic */ j9(String str, boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        this(str, (i16 & 2) != 0 ? true : z16);
    }
}
