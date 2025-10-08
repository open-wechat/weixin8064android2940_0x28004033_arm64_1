package kotlin.jvm.internal;

/* loaded from: classes14.dex */
public abstract class t extends v implements ki5.l {
    @Override // kotlin.jvm.internal.e
    public ki5.c computeReflected() {
        return i0.d(this);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return get(obj);
    }

    @Override // ki5.m
    public ki5.k b() {
        return ((ki5.l) getReflected()).b();
    }

    @Override // ki5.v
    public ki5.t c() {
        return ((ki5.l) getReflected()).c();
    }
}
