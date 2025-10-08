package com.tencent.mm.plugin.finder.extension.reddot;

import wq4.nk2;

/* loaded from: classes5.dex */
public final class e6 {

    /* renamed from: a, reason: collision with root package name */
    public final nk2 f99671a;

    /* renamed from: b, reason: collision with root package name */
    public final String f99672b;

    public e6(nk2 ext, String tipsId) {
        kotlin.jvm.internal.o.g(ext, "ext");
        kotlin.jvm.internal.o.g(tipsId, "tipsId");
        this.f99671a = ext;
        this.f99672b = tipsId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e6)) {
            return false;
        }
        e6 e6Var = (e6) obj;
        return kotlin.jvm.internal.o.b(this.f99671a, e6Var.f99671a) && kotlin.jvm.internal.o.b(this.f99672b, e6Var.f99672b);
    }

    public int hashCode() {
        return (this.f99671a.hashCode() * 31) + this.f99672b.hashCode();
    }

    public String toString() {
        return "EnterTabTipsExtInfo(ext=" + this.f99671a + ", tipsId=" + this.f99672b + ')';
    }
}
