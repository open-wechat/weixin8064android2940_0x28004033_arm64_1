package com.tencent.mm.plugin.appbrand.jsapi.auth;

import com.tencent.mm.plugin.appbrand.jsapi.oe;

/* loaded from: classes8.dex */
public final class d implements com.tencent.mm.plugin.appbrand.utils.a {

    /* renamed from: d, reason: collision with root package name */
    public final n0 f74963d;

    /* renamed from: e, reason: collision with root package name */
    public final oe f74964e;

    /* renamed from: f, reason: collision with root package name */
    public final String f74965f;

    /* renamed from: g, reason: collision with root package name */
    public final n f74966g;

    public d(n0 api, oe context, String key, n authWithTimeoutListener) {
        kotlin.jvm.internal.o.g(api, "api");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(authWithTimeoutListener, "authWithTimeoutListener");
        this.f74963d = api;
        this.f74964e = context;
        this.f74965f = key;
        this.f74966g = authWithTimeoutListener;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return kotlin.jvm.internal.o.b(this.f74963d, dVar.f74963d) && kotlin.jvm.internal.o.b(this.f74964e, dVar.f74964e) && kotlin.jvm.internal.o.b(this.f74965f, dVar.f74965f) && kotlin.jvm.internal.o.b(this.f74966g, dVar.f74966g);
    }

    public int hashCode() {
        return (((((this.f74963d.hashCode() * 31) + this.f74964e.hashCode()) * 31) + this.f74965f.hashCode()) * 31) + this.f74966g.hashCode();
    }

    public String toString() {
        return "Task(api=" + this.f74963d + ", context=" + this.f74964e + ", key=" + this.f74965f + ", authWithTimeoutListener=" + this.f74966g + ')';
    }
}
