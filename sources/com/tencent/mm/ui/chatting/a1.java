package com.tencent.mm.ui.chatting;

import com.tencent.mm.plugin.ball.model.BallInfo;

/* loaded from: classes7.dex */
public class a1 extends zh1.d0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w0 f186721a;

    public a1(w0 w0Var) {
        this.f186721a = w0Var;
    }

    @Override // zh1.d0, zh1.c0
    public void C0(BallInfo ballInfo) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoPlay", "onFloatBallDeleteButtonClick: ", null);
        this.f186721a.J(true);
    }

    @Override // zh1.d0, zh1.c0
    public void K0(BallInfo ballInfo) {
    }

    @Override // zh1.d0, zh1.c0
    public void M(BallInfo ballInfo) {
        wy4.r.f418213a.c("chat_voice_msg_float", true, true);
    }

    @Override // zh1.d0, zh1.c0
    public void M0(BallInfo ballInfo) {
    }

    @Override // zh1.d0, zh1.c0
    public void k(BallInfo ballInfo, int i16, int i17, int i18, int i19) {
    }

    @Override // zh1.d0, zh1.c0
    public void k0(BallInfo ballInfo) {
    }

    @Override // zh1.d0, zh1.c0
    public void v0(BallInfo ballInfo, BallInfo ballInfo2) {
    }

    @Override // zh1.d0, zh1.c0
    public void w0(BallInfo ballInfo) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoPlay", "onFloatBallInfoRemoved() called with: ballInfo = [" + ballInfo + "]", null);
        if (ballInfo.M.f87677m == 9) {
            wy4.r.f418213a.c("chat_voice_msg_float_close", true, false);
        }
        this.f186721a.J(true);
    }
}
