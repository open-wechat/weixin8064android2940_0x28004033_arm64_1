package com.tencent.mm.plugin.ball.ui;

import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.plugin.ball.view.FloatBallView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f87918d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f87919e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AnimatorListenerAdapter f87920f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q0 f87921g;

    public o0(q0 q0Var, boolean z16, boolean z17, AnimatorListenerAdapter animatorListenerAdapter) {
        this.f87921g = q0Var;
        this.f87918d = z16;
        this.f87919e = z17;
        this.f87920f = animatorListenerAdapter;
    }

    @Override // java.lang.Runnable
    public void run() {
        n nVar = this.f87921g.f87929d;
        if (nVar != null) {
            FloatBallView floatBallView = nVar.f87901c;
            AnimatorListenerAdapter animatorListenerAdapter = this.f87920f;
            if (floatBallView != null) {
                boolean z16 = this.f87918d;
                m2.j("MicroMsg.FloatBallContainer", "resume FloatBallView, animation:%s", Boolean.valueOf(z16));
                nVar.f87901c.m0(z16, this.f87919e, animatorListenerAdapter);
            }
            if (nVar.f87902d != null) {
                m2.j("MicroMsg.FloatBallContainer", "quickHide FloatMenuView", null);
                nVar.f87902d.c(animatorListenerAdapter);
            }
        }
    }
}
