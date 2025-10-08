package com.tencent.mm.plugin.appbrand.appcache.predownload;

import com.tencent.mm.plugin.appbrand.service.j5;

/* loaded from: classes4.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f71351a;

    /* renamed from: b, reason: collision with root package name */
    public final j5 f71352b;

    /* renamed from: c, reason: collision with root package name */
    public je.c f71353c;

    public c0(String localRequestKey, j5 callback) {
        kotlin.jvm.internal.o.g(localRequestKey, "localRequestKey");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f71351a = localRequestKey;
        this.f71352b = callback;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return kotlin.jvm.internal.o.b(this.f71351a, c0Var.f71351a) && kotlin.jvm.internal.o.b(this.f71352b, c0Var.f71352b);
    }

    public int hashCode() {
        return (this.f71351a.hashCode() * 31) + this.f71352b.hashCode();
    }

    public String toString() {
        return "CallbackContext(localRequestKey=" + this.f71351a + ", callback=" + this.f71352b + ')';
    }
}
