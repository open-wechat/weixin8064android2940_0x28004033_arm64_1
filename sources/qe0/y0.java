package qe0;

/* loaded from: classes3.dex */
public final class y0 {

    /* renamed from: a, reason: collision with root package name */
    public final z0 f335985a;

    /* renamed from: b, reason: collision with root package name */
    public final z0 f335986b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f335987c;

    public y0(z0 mosaicType, z0 lastMosaicType, boolean z16) {
        kotlin.jvm.internal.o.g(mosaicType, "mosaicType");
        kotlin.jvm.internal.o.g(lastMosaicType, "lastMosaicType");
        this.f335985a = mosaicType;
        this.f335986b = lastMosaicType;
        this.f335987c = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y0)) {
            return false;
        }
        y0 y0Var = (y0) obj;
        return this.f335985a == y0Var.f335985a && this.f335986b == y0Var.f335986b && this.f335987c == y0Var.f335987c;
    }

    public int hashCode() {
        return (((this.f335985a.hashCode() * 31) + this.f335986b.hashCode()) * 31) + Boolean.hashCode(this.f335987c);
    }

    public String toString() {
        return "MosaicState(mosaicType=" + this.f335985a + ", lastMosaicType=" + this.f335986b + ", changeAni=" + this.f335987c + ')';
    }
}
