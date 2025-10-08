package com.tencent.matrix.lifecycle;

import android.os.Handler;

/* loaded from: classes6.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final o0 f34119d = new o0();

    public o0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return new Handler(vi.g.c("matrix_li", 5).getLooper());
    }
}
