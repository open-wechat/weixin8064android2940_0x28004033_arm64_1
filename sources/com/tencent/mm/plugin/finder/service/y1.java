package com.tencent.mm.plugin.finder.service;

/* loaded from: classes2.dex */
public final class y1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f118818a;

    /* renamed from: b, reason: collision with root package name */
    public final String f118819b;

    public y1(String exportId, String str) {
        kotlin.jvm.internal.o.g(exportId, "exportId");
        this.f118818a = exportId;
        this.f118819b = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y1)) {
            return false;
        }
        y1 y1Var = (y1) obj;
        return kotlin.jvm.internal.o.b(this.f118818a, y1Var.f118818a) && kotlin.jvm.internal.o.b(this.f118819b, y1Var.f118819b);
    }

    public int hashCode() {
        int iHashCode = this.f118818a.hashCode() * 31;
        String str = this.f118819b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "EncryptedObjectData(exportId=" + this.f118818a + ", nonceId=" + this.f118819b + ')';
    }
}
