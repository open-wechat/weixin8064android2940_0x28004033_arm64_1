package com.tencent.mm.plugin.ball.service;

import com.tencent.mm.plugin.ball.model.BallInfo;

/* loaded from: classes13.dex */
public class t implements zq.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BallInfo f87826a;

    public t(s sVar, BallInfo ballInfo) {
        this.f87826a = ballInfo;
    }

    @Override // zq.o
    public boolean a(zq.n nVar) {
        ((zh1.a0) nVar).w0(this.f87826a);
        return false;
    }
}
