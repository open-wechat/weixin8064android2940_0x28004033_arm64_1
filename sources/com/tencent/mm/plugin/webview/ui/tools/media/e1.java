package com.tencent.mm.plugin.webview.ui.tools.media;

import gf5.kb0;

/* loaded from: classes.dex */
public final class e1 {

    /* renamed from: a, reason: collision with root package name */
    public final kb0 f175710a;

    /* renamed from: b, reason: collision with root package name */
    public final String f175711b;

    public e1(kb0 tingItem, String srcId) {
        kotlin.jvm.internal.o.g(tingItem, "tingItem");
        kotlin.jvm.internal.o.g(srcId, "srcId");
        this.f175710a = tingItem;
        this.f175711b = srcId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e1)) {
            return false;
        }
        e1 e1Var = (e1) obj;
        return kotlin.jvm.internal.o.b(this.f175710a, e1Var.f175710a) && kotlin.jvm.internal.o.b(this.f175711b, e1Var.f175711b);
    }

    public int hashCode() {
        return (this.f175710a.hashCode() * 31) + this.f175711b.hashCode();
    }

    public String toString() {
        return "WebViewListenItem(tingItem=" + this.f175710a + ", srcId=" + this.f175711b + ')';
    }
}
