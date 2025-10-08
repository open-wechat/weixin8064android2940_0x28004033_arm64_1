package com.tencent.mm.plugin.webview.ui.tools.floatball;

import com.tencent.mm.plugin.ball.view.ContentFloatBallEduView;

/* loaded from: classes6.dex */
public final class r implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ v f174165d;

    public r(v vVar) {
        this.f174165d = vVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ContentFloatBallEduView contentFloatBallEduView = this.f174165d.f174171b;
        if (contentFloatBallEduView != null) {
            contentFloatBallEduView.requestLayout();
        }
    }
}
