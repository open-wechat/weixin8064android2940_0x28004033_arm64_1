package com.tencent.matrix.lifecycle.supervisor;

/* loaded from: classes11.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final t f34286d = new t();

    public t() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() throws IllegalAccessException {
        if (d0.f34247k.d()) {
            return new p();
        }
        throw new IllegalAccessException("NOT allow for subordinate processes");
    }
}
