package com.tencent.mm.plugin.ball.service;

import com.tencent.mm.plugin.ball.model.BallInfo;

/* loaded from: classes13.dex */
public class u implements zq.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BallInfo f87828a;

    public u(s sVar, BallInfo ballInfo) {
        this.f87828a = ballInfo;
    }

    @Override // zq.o
    public boolean a(zq.n nVar) {
        ((zh1.a0) nVar).w0(this.f87828a);
        return false;
    }
}
