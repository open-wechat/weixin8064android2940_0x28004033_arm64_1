package bh1;

import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final long f15865a;

    /* renamed from: b, reason: collision with root package name */
    public final b f15866b;

    /* renamed from: c, reason: collision with root package name */
    public final ih1.d f15867c;

    /* renamed from: d, reason: collision with root package name */
    public float f15868d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f15869e;

    /* renamed from: f, reason: collision with root package name */
    public final int f15870f;

    public a(long j16, b deleteType, ih1.d deviceInfo, float f16, boolean z16, int i16) {
        o.g(deleteType, "deleteType");
        o.g(deviceInfo, "deviceInfo");
        this.f15865a = j16;
        this.f15866b = deleteType;
        this.f15867c = deviceInfo;
        this.f15868d = f16;
        this.f15869e = z16;
        this.f15870f = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f15865a == aVar.f15865a && this.f15866b == aVar.f15866b && o.b(this.f15867c, aVar.f15867c) && Float.compare(this.f15868d, aVar.f15868d) == 0 && this.f15869e == aVar.f15869e && this.f15870f == aVar.f15870f;
    }

    public int hashCode() {
        return (((((((((Long.hashCode(this.f15865a) * 31) + this.f15866b.hashCode()) * 31) + this.f15867c.hashCode()) * 31) + Float.hashCode(this.f15868d)) * 31) + Boolean.hashCode(this.f15869e)) * 31) + Integer.hashCode(this.f15870f);
    }

    public String toString() {
        return "DeleteParams(pkgId=" + this.f15865a + ", deleteType=" + this.f15866b + ", deviceInfo=" + this.f15867c + ", progress=" + this.f15868d + ", isDone=" + this.f15869e + ", errorCode=" + this.f15870f + ')';
    }
}
