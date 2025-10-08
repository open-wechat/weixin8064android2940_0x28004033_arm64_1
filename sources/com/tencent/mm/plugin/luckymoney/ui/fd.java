package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.view.MMPAGView;
import wq4.em3;
import wq4.fm3;

/* loaded from: classes10.dex */
public final class fd implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f138268d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f138269e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ em3 f138270f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f138271g;

    public fd(String str, MMPAGView mMPAGView, em3 em3Var, long j16) {
        this.f138268d = str;
        this.f138269e = mMPAGView;
        this.f138270f = em3Var;
        this.f138271g = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.plugin.luckymoney.model.d3.f136561a.h(1, this.f138268d, this.f138269e);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[4];
        fm3 fm3Var = this.f138270f.f398299g;
        objArr[0] = fm3Var != null ? fm3Var.f399184x : null;
        objArr[1] = 1;
        objArr[2] = 2;
        objArr[3] = Long.valueOf(this.f138271g);
        g0Var.c(28153, objArr);
    }
}
