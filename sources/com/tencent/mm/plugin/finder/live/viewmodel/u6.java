package com.tencent.mm.plugin.finder.live.viewmodel;

import qb2.nc;

/* loaded from: classes.dex */
public final class u6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w7 f110988d;

    public u6(w7 w7Var) {
        this.f110988d = w7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zd2.v0 v0Var = (zd2.v0) nc.f334681a.i(zd2.v0.class);
        boolean z16 = false;
        if (v0Var != null && v0Var.E4()) {
            z16 = true;
        }
        if (z16) {
            return;
        }
        w7.B3(this.f110988d);
    }
}
