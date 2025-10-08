package com.tencent.mm.zoomimage.subsampling.internal;

import java.util.List;

/* loaded from: classes14.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final p0 f201677d = new p0();

    public p0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        va5.i it = (va5.i) obj;
        kotlin.jvm.internal.o.g(it, "it");
        List list = it.f380708b;
        long j16 = ((va5.m) ph5.n0.g0(list)).f380716a;
        return it.f380707a + ':' + list.size() + ':' + wa5.d.b(wa5.d.a(((int) (j16 >> 32)) + 1, wa5.c.a(j16) + 1));
    }
}
