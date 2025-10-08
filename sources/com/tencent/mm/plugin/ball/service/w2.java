package com.tencent.mm.plugin.ball.service;

import com.tencent.mm.plugin.ball.model.BallInfo;

/* loaded from: classes6.dex */
public class w2 implements zh1.w {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f87835a;

    /* renamed from: b */
    public final /* synthetic */ BallInfo f87836b;

    public w2(x2 x2Var, com.tencent.mm.ipcinvoker.r rVar, BallInfo ballInfo) {
        this.f87835a = rVar;
        this.f87836b = ballInfo;
    }

    @Override // zh1.w
    public void a(BallInfo ballInfo) {
        this.f87835a.a(this.f87836b);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallServiceProxy", "onClickCover callback in task", null);
    }
}
