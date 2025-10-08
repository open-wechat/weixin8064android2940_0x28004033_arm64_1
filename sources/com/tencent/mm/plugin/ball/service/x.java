package com.tencent.mm.plugin.ball.service;

import com.tencent.mm.plugin.ball.model.BallInfo;

/* loaded from: classes13.dex */
public class x implements zq.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BallInfo f87837a;

    public x(s sVar, BallInfo ballInfo) {
        this.f87837a = ballInfo;
    }

    @Override // zq.o
    public boolean a(zq.n nVar) {
        ((zh1.a0) nVar).z2(this.f87837a);
        return false;
    }
}
