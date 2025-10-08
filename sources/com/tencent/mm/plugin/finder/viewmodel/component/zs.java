package com.tencent.mm.plugin.finder.viewmodel.component;

import wq4.wc2;

/* loaded from: classes.dex */
public final class zs implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bu f128513d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f128514e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ wc2 f128515f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.m5 f128516g;

    public zs(bu buVar, c75.s0 s0Var, wc2 wc2Var, com.tencent.mm.plugin.finder.feed.model.m5 m5Var) {
        this.f128513d = buVar;
        this.f128514e = s0Var;
        this.f128515f = wc2Var;
        this.f128516g = m5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.plugin.finder.feed.model.m5 answer = this.f128516g;
        kotlin.jvm.internal.o.f(answer, "$answer");
        hs hsVar = bu.f125889z;
        this.f128513d.E3(this.f128514e, this.f128515f, answer, "");
    }
}
