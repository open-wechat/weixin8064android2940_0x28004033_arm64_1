package com.tencent.mm.plugin.finder.live.widget;

import wq4.ux3;

/* loaded from: classes3.dex */
public final class gd {

    /* renamed from: a, reason: collision with root package name */
    public final ux3 f111892a;

    /* renamed from: b, reason: collision with root package name */
    public final String f111893b;

    public gd(ux3 data, String path) {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(path, "path");
        this.f111892a = data;
        this.f111893b = path;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gd)) {
            return false;
        }
        gd gdVar = (gd) obj;
        return kotlin.jvm.internal.o.b(this.f111892a, gdVar.f111892a) && kotlin.jvm.internal.o.b(this.f111893b, gdVar.f111893b);
    }

    public int hashCode() {
        return (this.f111892a.hashCode() * 31) + this.f111893b.hashCode();
    }

    public String toString() {
        return "LiveElementResourceWrap(data=" + this.f111892a + ", path=" + this.f111893b + ')';
    }
}
