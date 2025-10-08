package com.tencent.mm.plugin.finder.extension.reddot;

import wq4.nk2;

/* loaded from: classes5.dex */
public final class g8 {

    /* renamed from: a, reason: collision with root package name */
    public final nk2 f99740a;

    /* renamed from: b, reason: collision with root package name */
    public final String f99741b;

    public g8(nk2 ext, String tipsId) {
        kotlin.jvm.internal.o.g(ext, "ext");
        kotlin.jvm.internal.o.g(tipsId, "tipsId");
        this.f99740a = ext;
        this.f99741b = tipsId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g8)) {
            return false;
        }
        g8 g8Var = (g8) obj;
        return kotlin.jvm.internal.o.b(this.f99740a, g8Var.f99740a) && kotlin.jvm.internal.o.b(this.f99741b, g8Var.f99741b);
    }

    public int hashCode() {
        return (this.f99740a.hashCode() * 31) + this.f99741b.hashCode();
    }

    public String toString() {
        return "EnterTabTipsExtInfo(ext=" + this.f99740a + ", tipsId=" + this.f99741b + ')';
    }
}
