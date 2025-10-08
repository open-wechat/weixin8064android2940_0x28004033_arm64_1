package com.tencent.mm.plugin.webview.ui.tools.floatball;

/* loaded from: classes6.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final String f174184a;

    /* renamed from: b, reason: collision with root package name */
    public final String f174185b;

    /* renamed from: c, reason: collision with root package name */
    public final String f174186c;

    /* renamed from: d, reason: collision with root package name */
    public final long f174187d;

    public y(String rawUrl, String str, String key, long j16) {
        kotlin.jvm.internal.o.g(rawUrl, "rawUrl");
        kotlin.jvm.internal.o.g(key, "key");
        this.f174184a = rawUrl;
        this.f174185b = str;
        this.f174186c = key;
        this.f174187d = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return kotlin.jvm.internal.o.b(this.f174184a, yVar.f174184a) && kotlin.jvm.internal.o.b(this.f174185b, yVar.f174185b) && kotlin.jvm.internal.o.b(this.f174186c, yVar.f174186c) && this.f174187d == yVar.f174187d;
    }

    public int hashCode() {
        int iHashCode = this.f174184a.hashCode() * 31;
        String str = this.f174185b;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f174186c.hashCode()) * 31) + Long.hashCode(this.f174187d);
    }

    public String toString() {
        return "WebViewFloatBallDataObject(rawUrl=" + this.f174184a + ", currentProcess=" + this.f174185b + ", key=" + this.f174186c + ", activeTime=" + this.f174187d + ')';
    }
}
