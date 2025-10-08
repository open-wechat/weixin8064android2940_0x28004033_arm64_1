package com.tencent.matrix.lifecycle;

/* loaded from: classes11.dex */
public final class s extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public static final s f34202d = new s();

    public s() {
        super(3);
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        vi.j.c(f0.f34108c.a(), "Dying Listener: process " + ((Integer) obj3) + '-' + ((String) obj2) + " is dying on scene " + ((String) obj), new Object[0]);
        return Boolean.FALSE;
    }
}
