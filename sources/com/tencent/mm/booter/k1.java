package com.tencent.mm.booter;

import java.util.concurrent.Callable;
import wq4.ml4;

/* loaded from: classes10.dex */
public final class k1 implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ml4 f60497d;

    public k1(ml4 ml4Var) {
        this.f60497d = ml4Var;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        return Integer.valueOf(((com.tencent.mm.plugin.zero.y0) ((eo4.f) bv4.n0.c(eo4.f.class))).da().c(7L, 16, "", this.f60497d));
    }
}
