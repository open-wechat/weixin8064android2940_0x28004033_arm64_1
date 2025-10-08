package kotlin.jvm.internal;

/* loaded from: classes14.dex */
public abstract class r extends v implements ki5.j {
    @Override // kotlin.jvm.internal.e
    public ki5.c computeReflected() {
        return i0.c(this);
    }

    @Override // di5.a
    public Object invoke() {
        return get();
    }

    @Override // ki5.m
    public ki5.i b() {
        return ((ki5.j) getReflected()).b();
    }

    @Override // ki5.v
    public ki5.r c() {
        return ((ki5.j) getReflected()).c();
    }
}
