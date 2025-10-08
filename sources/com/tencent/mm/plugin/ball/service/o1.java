package com.tencent.mm.plugin.ball.service;

import com.tencent.mm.plugin.ball.model.BallInfo;

/* loaded from: classes6.dex */
public class o1 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ zh1.w f87790d;

    public o1(i4 i4Var, zh1.w wVar) {
        this.f87790d = wVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        BallInfo ballInfo = (BallInfo) obj;
        zh1.w wVar = this.f87790d;
        if (wVar != null) {
            wVar.a(ballInfo);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallServiceProxy", "onClickCover callback", null);
        }
    }
}
