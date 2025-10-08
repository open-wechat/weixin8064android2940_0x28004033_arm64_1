package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.view.MMPAGView;
import wq4.em3;
import wq4.fm3;

/* loaded from: classes10.dex */
public final class dd implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f138183d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f138184e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ em3 f138185f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f138186g;

    public dd(String str, MMPAGView mMPAGView, em3 em3Var, long j16) {
        this.f138183d = str;
        this.f138184e = mMPAGView;
        this.f138185f = em3Var;
        this.f138186g = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.plugin.luckymoney.model.d3.f136561a.h(1, this.f138183d, this.f138184e);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[4];
        fm3 fm3Var = this.f138185f.f398299g;
        objArr[0] = fm3Var != null ? fm3Var.f399184x : null;
        objArr[1] = 1;
        objArr[2] = 2;
        objArr[3] = Long.valueOf(this.f138186g);
        g0Var.c(28153, objArr);
    }
}
