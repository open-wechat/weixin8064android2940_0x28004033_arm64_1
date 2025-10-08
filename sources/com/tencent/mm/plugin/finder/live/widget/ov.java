package com.tencent.mm.plugin.finder.live.widget;

import wq4.ux3;

/* loaded from: classes3.dex */
public final class ov {

    /* renamed from: a, reason: collision with root package name */
    public final ux3 f112759a;

    /* renamed from: b, reason: collision with root package name */
    public final String f112760b;

    public ov(ux3 data, String path) {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(path, "path");
        this.f112759a = data;
        this.f112760b = path;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ov)) {
            return false;
        }
        ov ovVar = (ov) obj;
        return kotlin.jvm.internal.o.b(this.f112759a, ovVar.f112759a) && kotlin.jvm.internal.o.b(this.f112760b, ovVar.f112760b);
    }

    public int hashCode() {
        return (this.f112759a.hashCode() * 31) + this.f112760b.hashCode();
    }

    public String toString() {
        return "LiveScreenEffectResourceWrap(data=" + this.f112759a + ", path=" + this.f112760b + ')';
    }
}
