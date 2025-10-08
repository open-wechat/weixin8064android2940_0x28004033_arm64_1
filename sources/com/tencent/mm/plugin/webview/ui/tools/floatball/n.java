package com.tencent.mm.plugin.webview.ui.tools.floatball;

import android.content.Intent;
import com.tencent.mm.plugin.ball.service.m4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMWebView;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class n extends m4 {

    /* renamed from: v, reason: collision with root package name */
    public final WeakReference f174159v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f174160w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(wh1.w floatBallPageAdapter, MMWebView mMWebView) {
        super(floatBallPageAdapter);
        kotlin.jvm.internal.o.g(floatBallPageAdapter, "floatBallPageAdapter");
        this.f174159v = new WeakReference(mMWebView);
        x(56, "AudioPanelFloatBall");
        A1().f87673f = 30;
        m2.j("WebViewAudioFloatBallHelper", "WebViewAudioFloatBallHelper %s", Integer.valueOf(hashCode()));
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void E1() {
        a0();
        super.E1();
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void H1(boolean z16, int i16) {
        this.f174160w = true;
    }

    @Override // com.tencent.mm.plugin.ball.service.m4
    public boolean m2() {
        Intent intent = this.f87776n.getIntent();
        return intent != null && intent.getIntExtra("key_enter_float_ball_type", -1) == 56;
    }
}
