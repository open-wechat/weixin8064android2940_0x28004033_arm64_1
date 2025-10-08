package com.tencent.mm.plugin.finder.live.widget;

import wq4.qx2;

/* loaded from: classes3.dex */
public final class q00 implements p00 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ qx2 f112879a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k20 f112880b;

    public q00(qx2 qx2Var, k20 k20Var) {
        this.f112879a = qx2Var;
        this.f112880b = k20Var;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.p00
    public void a(boolean z16) {
        k20 k20Var = this.f112880b;
        if (z16) {
            StringBuilder sb6 = new StringBuilder("jump game ");
            qx2 qx2Var = this.f112879a;
            sb6.append(qx2Var.getString(1));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", sb6.toString(), null);
            k20Var.L = qx2Var.getString(1);
        }
        k20Var.f112261J = false;
        k20Var.t();
    }
}
