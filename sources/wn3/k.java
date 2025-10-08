package wn3;

import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final int f394017a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f394018b;

    public k(int i16, Object obj) {
        this.f394017a = i16;
        this.f394018b = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f394017a == kVar.f394017a && o.b(this.f394018b, kVar.f394018b);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f394017a) * 31;
        Object obj = this.f394018b;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "ScanCodeProductMergeData(type=" + this.f394017a + ", data=" + this.f394018b + ')';
    }
}
