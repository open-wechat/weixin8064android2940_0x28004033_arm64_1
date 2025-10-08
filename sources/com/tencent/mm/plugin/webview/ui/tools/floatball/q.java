package com.tencent.mm.plugin.webview.ui.tools.floatball;

import android.app.Activity;
import android.view.ViewPropertyAnimator;
import bv4.n0;
import com.tencent.mm.plugin.ball.view.ContentFloatBallEduView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes6.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f174162d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f174163e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f174164f;

    public q(v vVar, Activity activity, di5.a aVar) {
        this.f174162d = vVar;
        this.f174163e = activity;
        this.f174164f = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        v vVar = this.f174162d;
        if (vVar.f174172c) {
            m2.j("MicroMsg.WebViewFloatBallEduHelper", "addFloatBallEduViewInner disableEduView", null);
            return;
        }
        Activity activity = this.f174163e;
        if (((MMActivity) activity).isFinishing()) {
            return;
        }
        vVar.b((MMActivity) activity, true, this.f174164f);
        ContentFloatBallEduView contentFloatBallEduView = vVar.f174171b;
        if (contentFloatBallEduView != null) {
            contentFloatBallEduView.setVisibility(0);
        }
        ContentFloatBallEduView contentFloatBallEduView2 = vVar.f174171b;
        if (contentFloatBallEduView2 != null) {
            contentFloatBallEduView2.setAlpha(0.0f);
        }
        ContentFloatBallEduView contentFloatBallEduView3 = vVar.f174171b;
        if (contentFloatBallEduView3 != null && (viewPropertyAnimatorAnimate = contentFloatBallEduView3.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(100L)) != null) {
            duration.start();
        }
        wt.b0 b0Var = vVar.f174173d;
        if (b0Var != null) {
            ((vt.f0) ((wt.d0) n0.c(wt.d0.class))).sa(b0Var, true);
        }
    }
}
