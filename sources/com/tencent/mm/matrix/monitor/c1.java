package com.tencent.mm.matrix.monitor;

import com.tencent.matrix.util.MemInfo;

/* loaded from: classes11.dex */
public final class c1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final c1 f64730d = new c1();

    public c1() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MemInfo memInfo = (MemInfo) obj;
        kotlin.jvm.internal.o.g(memInfo, "memInfo");
        ((rd5.t0) rd5.t0.f344539d).p(new b1(memInfo));
        return oh5.f0.f319900a;
    }
}
