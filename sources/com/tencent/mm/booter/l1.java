package com.tencent.mm.booter;

import java.util.concurrent.Callable;
import tq4.vh;
import wq4.ml4;

/* loaded from: classes11.dex */
public final class l1 implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vh f60504d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ml4 f60505e;

    public l1(vh vhVar, ml4 ml4Var) {
        this.f60504d = vhVar;
        this.f60505e = ml4Var;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        dv0.f2 f2VarDa = ((com.tencent.mm.plugin.zero.y0) ((eo4.f) bv4.n0.c(eo4.f.class))).da();
        vh vhVar = this.f60504d;
        return Integer.valueOf(f2VarDa.c(vhVar.f366683a, 1, vhVar.a(), this.f60505e));
    }
}
