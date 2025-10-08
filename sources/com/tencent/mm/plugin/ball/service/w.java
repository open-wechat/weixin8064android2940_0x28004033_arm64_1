package com.tencent.mm.plugin.ball.service;

import com.tencent.mm.plugin.ball.model.BallInfo;

/* loaded from: classes13.dex */
public class w implements zq.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BallInfo f87832a;

    public w(s sVar, BallInfo ballInfo) {
        this.f87832a = ballInfo;
    }

    @Override // zq.o
    public boolean a(zq.n nVar) {
        ((zh1.a0) nVar).M(this.f87832a);
        return false;
    }
}
