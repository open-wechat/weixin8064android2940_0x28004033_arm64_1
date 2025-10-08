package com.tencent.mm.plugin.webview.ui.tools.floatball;

import com.tencent.mm.plugin.ball.view.ContentFloatBallEduView;
import com.tencent.mm.sdk.platformtools.m2;
import y45.t2;

/* loaded from: classes6.dex */
public final class s implements t2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f174166a;

    public s(v vVar) {
        this.f174166a = vVar;
    }

    @Override // y45.t2
    public void a(int i16) {
    }

    @Override // y45.t2
    public void b(int i16, int i17, int i18, int i19, float f16) {
        ContentFloatBallEduView contentFloatBallEduView = this.f174166a.f174171b;
        if (contentFloatBallEduView == null) {
            return;
        }
        contentFloatBallEduView.setTranslationX(i16);
    }

    @Override // y45.t2
    public void c() {
        m2.j("MicroMsg.WebViewFloatBallEduHelper", "onSettleReset", null);
    }
}
