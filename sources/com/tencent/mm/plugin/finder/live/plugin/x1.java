package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;

/* loaded from: classes.dex */
public final class x1 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ wq4.w6 f108938a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l3 f108939b;

    public x1(wq4.w6 w6Var, l3 l3Var) {
        this.f108938a = w6Var;
        this.f108939b = l3Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            wq4.w6 w6Var = this.f108938a;
            int integer = w6Var.getInteger(0);
            yc2.r1 r1Var = integer != 1 ? integer != 2 ? null : yc2.r1.f434424e2 : yc2.r1.f434415a2;
            if (r1Var != null) {
                yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
                l3 l3Var = this.f108939b;
                p0Var.de(r1Var, ((zd2.v0) l3Var.P0(zd2.v0.class)).f444185n, ((zd2.x0) l3Var.P0(zd2.x0.class)).f444317q.getLong(0), w6Var.getString(1));
            }
        }
    }
}
