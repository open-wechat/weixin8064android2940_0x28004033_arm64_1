package qe0;

/* loaded from: classes3.dex */
public final class d extends a {

    /* renamed from: b, reason: collision with root package name */
    public final l f335852b;

    /* renamed from: c, reason: collision with root package name */
    public final gf0.c f335853c;

    /* renamed from: d, reason: collision with root package name */
    public final int f335854d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f335855e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(l type, gf0.c cropItem, int i16, boolean z16) {
        super(type);
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(cropItem, "cropItem");
        this.f335852b = type;
        this.f335853c = cropItem;
        this.f335854d = i16;
        this.f335855e = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f335852b == dVar.f335852b && kotlin.jvm.internal.o.b(this.f335853c, dVar.f335853c) && this.f335854d == dVar.f335854d && this.f335855e == dVar.f335855e;
    }

    public int hashCode() {
        return (((((this.f335852b.hashCode() * 31) + this.f335853c.hashCode()) * 31) + Integer.hashCode(this.f335854d)) * 31) + Boolean.hashCode(this.f335855e);
    }

    public String toString() {
        return "CropEditData(type=" + this.f335852b + ", cropItem=" + this.f335853c + ", rotate=" + this.f335854d + ", currentHasCrop=" + this.f335855e + ')';
    }
}
