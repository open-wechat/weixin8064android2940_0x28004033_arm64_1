package v0;

/* loaded from: classes12.dex */
public final class o1 implements j0 {

    /* renamed from: a, reason: collision with root package name */
    public final float f377552a;

    /* renamed from: b, reason: collision with root package name */
    public final float f377553b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f377554c;

    public o1(float f16, float f17, Object obj) {
        this.f377552a = f16;
        this.f377553b = f17;
        this.f377554c = obj;
    }

    @Override // v0.o
    public q3 a(v2 converter) {
        kotlin.jvm.internal.o.g(converter, "converter");
        Object obj = this.f377554c;
        return new c4(this.f377552a, this.f377553b, obj == null ? null : (v) ((w2) converter).f377644a.invoke(obj));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof o1)) {
            return false;
        }
        o1 o1Var = (o1) obj;
        if (o1Var.f377552a == this.f377552a) {
            return ((o1Var.f377553b > this.f377553b ? 1 : (o1Var.f377553b == this.f377553b ? 0 : -1)) == 0) && kotlin.jvm.internal.o.b(o1Var.f377554c, this.f377554c);
        }
        return false;
    }

    public int hashCode() {
        Object obj = this.f377554c;
        return ((((obj != null ? obj.hashCode() : 0) * 31) + Float.hashCode(this.f377552a)) * 31) + Float.hashCode(this.f377553b);
    }

    public /* synthetic */ o1(float f16, float f17, Object obj, int i16, kotlin.jvm.internal.i iVar) {
        this((i16 & 1) != 0 ? 1.0f : f16, (i16 & 2) != 0 ? 1500.0f : f17, (i16 & 4) != 0 ? null : obj);
    }
}
