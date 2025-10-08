package com.tencent.mm.ui.widget.listview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.tencent.mm.ui.kk;

/* loaded from: classes9.dex */
public class a extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ int f198766d;

    /* renamed from: e */
    public final /* synthetic */ int f198767e;

    /* renamed from: f */
    public final /* synthetic */ boolean f198768f;

    /* renamed from: g */
    public final /* synthetic */ PullDownListView f198769g;

    public a(PullDownListView pullDownListView, int i16, int i17, boolean z16) {
        this.f198769g = pullDownListView;
        this.f198766d = i16;
        this.f198767e = i17;
        this.f198768f = z16;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        super.onAnimationCancel(animator);
        kk.c("MicroMsg.PullDownListView", "onAnimationCancel ", new Object[0]);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        int i16 = this.f198766d;
        Integer numValueOf = Integer.valueOf(i16);
        int i17 = PullDownListView.f198738r1;
        PullDownListView pullDownListView = this.f198769g;
        kk.c("MicroMsg.PullDownListView", "onAnimationEnd start:%s, openLimitPx():%s, closeLimitPx():%s", numValueOf, Integer.valueOf(pullDownListView.g()), Integer.valueOf(pullDownListView.c()));
        pullDownListView.I = false;
        pullDownListView.K = false;
        pullDownListView.L = false;
        pullDownListView.M = false;
        if (pullDownListView.f198765z == null || i16 <= pullDownListView.g() || i16 >= pullDownListView.c()) {
            return;
        }
        if (!pullDownListView.f198739J) {
            pullDownListView.f198765z.onPostOpen(this.f198768f);
        } else {
            pullDownListView.f198765z.onPostClose();
            View view = pullDownListView.F;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        int i16 = this.f198766d;
        Integer numValueOf = Integer.valueOf(i16);
        int i17 = PullDownListView.f198738r1;
        PullDownListView pullDownListView = this.f198769g;
        kk.c("MicroMsg.PullDownListView", "onAnimationStart start:%s, openLimitPx():%s, closeLimitPx():%s", numValueOf, Integer.valueOf(pullDownListView.g()), Integer.valueOf(pullDownListView.c()));
        pullDownListView.K = true;
        if (this.f198767e == 0) {
            pullDownListView.f198739J = true;
        } else {
            pullDownListView.f198739J = false;
        }
        if (pullDownListView.f198765z == null || i16 <= pullDownListView.g() || i16 >= pullDownListView.c()) {
            return;
        }
        if (pullDownListView.f198739J) {
            pullDownListView.f198765z.onPreClose();
        } else {
            pullDownListView.f198765z.onPreOpen();
        }
    }
}
