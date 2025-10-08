package com.tencent.mm.plugin.appbrand.jsapi.media;

import java.util.List;

/* loaded from: classes5.dex */
public final class x extends y {

    /* renamed from: a, reason: collision with root package name */
    public final List f77272a;

    /* renamed from: b, reason: collision with root package name */
    public final int f77273b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(List files, int i16) {
        super(null);
        kotlin.jvm.internal.o.g(files, "files");
        this.f77272a = files;
        this.f77273b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return kotlin.jvm.internal.o.b(this.f77272a, xVar.f77272a) && this.f77273b == xVar.f77273b;
    }

    public int hashCode() {
        return (this.f77272a.hashCode() * 31) + Integer.hashCode(this.f77273b);
    }

    public String toString() {
        return "OK(files=" + this.f77272a + ", from=" + this.f77273b + ')';
    }
}
