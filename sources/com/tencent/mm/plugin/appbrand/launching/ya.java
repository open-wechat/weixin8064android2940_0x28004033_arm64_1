package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes5.dex */
public final class ya {

    /* renamed from: a, reason: collision with root package name */
    public final String f80543a;

    /* renamed from: b, reason: collision with root package name */
    public final String f80544b;

    /* renamed from: c, reason: collision with root package name */
    public final int f80545c;

    public ya(String jsapiName, String scope, int i16) {
        kotlin.jvm.internal.o.g(jsapiName, "jsapiName");
        kotlin.jvm.internal.o.g(scope, "scope");
        this.f80543a = jsapiName;
        this.f80544b = scope;
        this.f80545c = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ya)) {
            return false;
        }
        ya yaVar = (ya) obj;
        return kotlin.jvm.internal.o.b(this.f80543a, yaVar.f80543a) && kotlin.jvm.internal.o.b(this.f80544b, yaVar.f80544b) && this.f80545c == yaVar.f80545c;
    }

    public int hashCode() {
        return (((this.f80543a.hashCode() * 31) + this.f80544b.hashCode()) * 31) + Integer.hashCode(this.f80545c);
    }

    public String toString() {
        return "AuthItem(jsapiName=" + this.f80543a + ", scope=" + this.f80544b + ", authStatus=" + this.f80545c + ')';
    }
}
