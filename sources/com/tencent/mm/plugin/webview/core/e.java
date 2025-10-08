package com.tencent.mm.plugin.webview.core;

/* loaded from: classes5.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final BaseWebViewController$WebAction f171788a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.a f171789b;

    public e(BaseWebViewController$WebAction action, di5.a block) {
        kotlin.jvm.internal.o.g(action, "action");
        kotlin.jvm.internal.o.g(block, "block");
        this.f171788a = action;
        this.f171789b = block;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return kotlin.jvm.internal.o.b(this.f171788a, eVar.f171788a) && kotlin.jvm.internal.o.b(this.f171789b, eVar.f171789b);
    }

    public int hashCode() {
        return (this.f171788a.hashCode() * 31) + this.f171789b.hashCode();
    }

    public String toString() {
        return "WebEvent(action=" + this.f171788a + ", block=" + this.f171789b + ')';
    }
}
