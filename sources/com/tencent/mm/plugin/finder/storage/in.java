package com.tencent.mm.plugin.finder.storage;

import wq4.pq2;

/* loaded from: classes.dex */
public final class in extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final in f119832d = new in();

    public in() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        k12.b bVar = k12.b.f285577e;
        q12.f fVar = new q12.f();
        if (((pq2) fVar.d().getCustom(11)) == null) {
            fVar.d().set(11, new pq2());
        }
        pq2 pq2Var = (pq2) fVar.d().getCustom(11);
        if (pq2Var != null) {
            pq2Var.set(1, 10L);
        }
        pq2 pq2Var2 = (pq2) fVar.d().getCustom(11);
        if (pq2Var2 != null) {
            pq2Var2.set(2, 7);
        }
        bVar.B0(fVar, q12.j.f332241w);
        return oh5.f0.f319900a;
    }
}
