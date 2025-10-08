package com.tencent.mm.plugin.ball.ui;

import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ball.view.ContentFloatBallView;

/* loaded from: classes13.dex */
public class b extends zh1.d0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f87861a;

    public b(n nVar) {
        this.f87861a = nVar;
    }

    @Override // zh1.d0, zh1.c0
    public void C0(BallInfo ballInfo) {
        if (ji1.w.s(ballInfo)) {
            n nVar = this.f87861a;
            ContentFloatBallView contentFloatBallView = nVar.f87903e;
            if (contentFloatBallView != null) {
                contentFloatBallView.h();
            }
            nVar.n();
        }
    }

    @Override // zh1.d0, zh1.c0
    public void K0(BallInfo ballInfo) {
        if (ji1.w.s(ballInfo)) {
            n nVar = this.f87861a;
            ContentFloatBallView contentFloatBallView = nVar.f87903e;
            if (contentFloatBallView != null) {
                contentFloatBallView.h();
            }
            nVar.n();
        }
    }

    @Override // zh1.d0, zh1.c0
    public void b(BallInfo ballInfo) {
        n nVar = this.f87861a;
        ContentFloatBallView contentFloatBallView = nVar.f87903e;
        if (contentFloatBallView != null) {
            contentFloatBallView.h();
        }
        nVar.n();
    }

    @Override // zh1.d0, zh1.c0
    public void k0(BallInfo ballInfo) {
        n nVar = this.f87861a;
        ContentFloatBallView contentFloatBallView = nVar.f87903e;
        if (contentFloatBallView != null) {
            contentFloatBallView.h();
        }
        nVar.n();
    }
}
