package com.tencent.mm.plugin.ball.ui;

import com.tencent.mm.plugin.ball.view.ContentFloatBallView;
import com.tencent.mm.plugin.ball.view.FloatBackgroundView;
import com.tencent.mm.plugin.ball.view.FloatBallView;
import com.tencent.mm.plugin.ball.view.FloatMenuView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f87880d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q0 f87881e;

    public h0(q0 q0Var, boolean z16) {
        this.f87881e = q0Var;
        this.f87880d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        FloatMenuView floatMenuView;
        if (this.f87881e.f()) {
            n nVar = this.f87881e.f87929d;
            boolean z16 = this.f87880d;
            FloatBallView floatBallView = nVar.f87901c;
            if (floatBallView != null && nVar.f87908j) {
                m2.j("MicroMsg.FloatBallView", "markWechatInForeground, visibility:%s, inForeground:%s, otherContentViewNotShow: %s", Integer.valueOf(floatBallView.getVisibility()), Boolean.valueOf(z16), Boolean.valueOf(floatBallView.M));
                if (z16) {
                    floatBallView.f88114d |= 32;
                    floatBallView.setVisibility(0);
                    if (floatBallView.M) {
                        floatBallView.i0(true);
                    }
                } else {
                    int i16 = floatBallView.f88114d & (-33);
                    floatBallView.f88114d = i16;
                    if (floatBallView.F(i16) || floatBallView.E(floatBallView.f88114d)) {
                        floatBallView.l0(false, null);
                        if (((int) floatBallView.getAlpha()) == 0) {
                            floatBallView.setAlpha(1.0f);
                        }
                    }
                }
                floatBallView.Q0(floatBallView.f88112b2, floatBallView.f88113c2, floatBallView.f88111a2, false);
            }
            ContentFloatBallView contentFloatBallView = nVar.f87903e;
            if (contentFloatBallView != null && nVar.f87909k) {
                boolean zS = contentFloatBallView.s();
                m2.j("MicroMsg.FloatBallViewV2", "markWechatInForeground, visibility:%s, inForeground:%s, hasFloatBallShow: %s", Integer.valueOf(contentFloatBallView.getVisibility()), Boolean.valueOf(z16), Boolean.valueOf(zS));
                if (z16) {
                    contentFloatBallView.f88002d |= 32;
                    if (zS) {
                        if (contentFloatBallView.w()) {
                            ContentFloatBallView.M(contentFloatBallView, true, contentFloatBallView.A, 0.0f, false, null, 28, null);
                        } else {
                            contentFloatBallView.K(false, false, null);
                        }
                    }
                } else {
                    contentFloatBallView.f88002d &= -33;
                    if (zS) {
                        ContentFloatBallView.J(contentFloatBallView, false, contentFloatBallView.A, contentFloatBallView.F, false, null, false, null, 112, null);
                        contentFloatBallView.t(false, null);
                    }
                    FloatBackgroundView floatBackgroundView = contentFloatBallView.f88016u;
                    if (floatBackgroundView != null) {
                        floatBackgroundView.a(false);
                    }
                }
            }
            if (!z16 && (floatMenuView = nVar.f87902d) != null) {
                floatMenuView.c(null);
            }
            if (this.f87880d) {
                q0 q0Var = this.f87881e;
                if (q0Var.f87931f) {
                    m2.j("MicroMsg.FloatBallUIManager", "checkFloatBallViewWhenForeground forceHideAllFloatBall and hide", null);
                    if (q0Var.f()) {
                        q0Var.f87929d.h(false, null);
                    }
                }
            }
        }
    }
}
