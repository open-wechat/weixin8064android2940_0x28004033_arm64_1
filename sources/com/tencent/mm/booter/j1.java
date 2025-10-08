package com.tencent.mm.booter;

import java.util.concurrent.Callable;
import wq4.ml4;

/* loaded from: classes10.dex */
public final class j1 implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f60493d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f60494e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ml4 f60495f;

    public j1(int i16, int i17, ml4 ml4Var) {
        this.f60493d = i16;
        this.f60494e = i17;
        this.f60495f = ml4Var;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        return Integer.valueOf(((com.tencent.mm.plugin.zero.y0) ((eo4.f) bv4.n0.c(eo4.f.class))).da().c(this.f60493d, this.f60494e, "", this.f60495f));
    }
}
