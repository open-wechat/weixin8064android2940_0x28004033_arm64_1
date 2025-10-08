package kotlin.jvm.internal;

/* loaded from: classes14.dex */
public abstract class z extends b0 implements ki5.u {
    @Override // kotlin.jvm.internal.e
    public ki5.c computeReflected() {
        return i0.e(this);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return get(obj);
    }

    @Override // ki5.v
    public ki5.t c() {
        return ((ki5.u) getReflected()).c();
    }
}
