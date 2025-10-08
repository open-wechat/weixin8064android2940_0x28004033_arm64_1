package com.tencent.mm.plugin.webview.ui.tools.floatball;

import bv4.n0;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMWebView;
import vt.i0;

/* loaded from: classes6.dex */
public final class p extends zh1.d0 {

    /* renamed from: a, reason: collision with root package name */
    public static final p f174161a = new p();

    @Override // zh1.d0, zh1.c0
    public void C0(BallInfo ballInfo) {
        MMWebView mMWebViewA;
        m2.j("WebViewAudioFloatBallListener", "onFloatBallDeleteButtonClick %s", ballInfo);
        if (ballInfo == null || (mMWebViewA = o.a(ballInfo)) == null) {
            return;
        }
        mMWebViewA.evaluateJavascript(" javascript: (    function () {        try { _WXJS?.mediaTracker?.pauseLastPlayback?.(); } catch(e) { console.warn('JS\u6682\u505c\u5f02\u5e38:', e); }       })() ", null);
    }

    @Override // zh1.d0, zh1.c0
    public void K0(BallInfo ballInfo) {
        if (ballInfo != null) {
            m2.j("WebViewAudioFloatBallListener", "onFloatBallPlayButtonClick %s", ballInfo);
            BallInfo.BallButtonInfo ballButtonInfo = ballInfo.f87642o;
            ballButtonInfo.f87657d = !ballButtonInfo.f87657d;
            ((i0) ((wt.e0) n0.c(wt.e0.class))).da().b(ballInfo);
            if (ballButtonInfo.f87657d) {
                MMWebView mMWebViewA = o.a(ballInfo);
                if (mMWebViewA != null) {
                    mMWebViewA.evaluateJavascript(" javascript: (    function () {        try { _WXJS?.mediaTracker?.recoverLastPlayback?.(); } catch(e) { console.warn('JS\u6062\u590d\u5f02\u5e38:', e); }          })() ", null);
                    return;
                }
                return;
            }
            MMWebView mMWebViewA2 = o.a(ballInfo);
            if (mMWebViewA2 != null) {
                mMWebViewA2.evaluateJavascript(" javascript: (    function () {        try { _WXJS?.mediaTracker?.pauseLastPlayback?.(); } catch(e) { console.warn('JS\u6682\u505c\u5f02\u5e38:', e); }       })() ", null);
            }
        }
    }

    @Override // zh1.d0, zh1.c0
    public void k(BallInfo ballInfo, int i16, int i17, int i18, int i19) {
        StringBuilder sb6 = new StringBuilder("onFloatBallCollapseStateChanged ballInfo.type: ");
        sb6.append(ballInfo != null ? Integer.valueOf(ballInfo.f87634d) : null);
        sb6.append(", oldCollapseState: ");
        sb6.append(i16);
        sb6.append(", newCollapseState: ");
        sb6.append(i17);
        sb6.append(", collapseReason: ");
        sb6.append(i18);
        sb6.append(", expandReason: ");
        sb6.append(i19);
        m2.j("WebViewAudioFloatBallListener", sb6.toString(), null);
    }

    @Override // zh1.d0, zh1.c0
    public void k0(BallInfo ballInfo) {
        m2.j("WebViewAudioFloatBallListener", "onFloatBallInfoClicked %s", ballInfo);
    }

    @Override // zh1.d0, zh1.c0
    public void v0(BallInfo ballInfo, BallInfo ballInfo2) {
        MMWebView mMWebViewA;
        Object[] objArr = new Object[1];
        objArr[0] = ballInfo != null ? Integer.valueOf(ballInfo.f87634d) : null;
        m2.j("WebViewAudioFloatBallListener", "onFloatBallInfoReplaced type: %s", objArr);
        if (!(ballInfo != null && ballInfo.f87634d == 56) || ballInfo == null || (mMWebViewA = o.a(ballInfo)) == null) {
            return;
        }
        mMWebViewA.evaluateJavascript(" javascript: (    function () {        try { _WXJS?.mediaTracker?.pauseLastPlayback?.(); } catch(e) { console.warn('JS\u6682\u505c\u5f02\u5e38:', e); }       })() ", null);
    }
}
