package com.tencent.mm.plugin.appbrand.jsapi.media;

/* loaded from: classes5.dex */
public final class w extends y {

    /* renamed from: a, reason: collision with root package name */
    public final String f77256a;

    public w(String str) {
        super(null);
        this.f77256a = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w) && kotlin.jvm.internal.o.b(this.f77256a, ((w) obj).f77256a);
    }

    public int hashCode() {
        String str = this.f77256a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "FAILED(message=" + this.f77256a + ')';
    }
}
