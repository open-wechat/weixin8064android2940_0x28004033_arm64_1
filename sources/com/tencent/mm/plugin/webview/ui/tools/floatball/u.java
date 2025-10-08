package com.tencent.mm.plugin.webview.ui.tools.floatball;

import com.tencent.mm.plugin.ball.view.ContentFloatBallEduView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes6.dex */
public final class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMActivity f174168d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f174169e;

    public u(MMActivity mMActivity, v vVar) {
        this.f174168d = mMActivity;
        this.f174169e = vVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MMActivity mMActivity = this.f174168d;
        if (mMActivity.isFinishing()) {
            return;
        }
        v vVar = this.f174169e;
        if (vVar.f174170a) {
            if (vVar.f174172c) {
                m2.j("MicroMsg.WebViewFloatBallEduHelper", "updateEduViewWhenConfigurationChanged disableEduView", null);
                return;
            }
            ContentFloatBallEduView contentFloatBallEduView = vVar.f174171b;
            if (contentFloatBallEduView != null && contentFloatBallEduView.getVisibility() == 0) {
                vVar.b(mMActivity, false, null);
            }
        }
    }
}
