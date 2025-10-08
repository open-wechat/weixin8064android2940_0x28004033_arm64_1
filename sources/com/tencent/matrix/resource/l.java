package com.tencent.matrix.resource;

/* loaded from: classes5.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final String f34371a;

    /* renamed from: b, reason: collision with root package name */
    public final int f34372b;

    /* renamed from: c, reason: collision with root package name */
    public final String f34373c;

    /* renamed from: d, reason: collision with root package name */
    public final int f34374d;

    public l(String objectName, int i16, String referenceName, int i17) {
        kotlin.jvm.internal.o.g(objectName, "objectName");
        kotlin.jvm.internal.o.g(referenceName, "referenceName");
        this.f34371a = objectName;
        this.f34372b = i16;
        this.f34373c = referenceName;
        this.f34374d = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return kotlin.jvm.internal.o.b(this.f34371a, lVar.f34371a) && this.f34372b == lVar.f34372b && kotlin.jvm.internal.o.b(this.f34373c, lVar.f34373c) && this.f34374d == lVar.f34374d;
    }

    public int hashCode() {
        String str = this.f34371a;
        int iHashCode = (((str != null ? str.hashCode() : 0) * 31) + this.f34372b) * 31;
        String str2 = this.f34373c;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.f34374d;
    }

    public String toString() {
        return "Node(objectName=" + this.f34371a + ", objectType=" + this.f34372b + ", referenceName=" + this.f34373c + ", referenceType=" + this.f34374d + ")";
    }
}
