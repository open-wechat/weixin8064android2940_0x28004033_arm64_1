package com.tencent.xweb.sys;

import android.content.Context;
import android.view.KeyEvent;
import android.webkit.WebView;
import com.tencent.xweb.g1;
import gg5.w3;

/* loaded from: classes6.dex */
public class u extends WebView {

    /* renamed from: d */
    public final /* synthetic */ v f204565d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(v vVar, Context context) {
        super(context);
        this.f204565d = vVar;
    }

    public int a() {
        return computeVerticalScrollRange();
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 4) {
            v vVar = this.f204565d;
            if (vVar.f204579s) {
                vVar.m();
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        int contentHeight = getContentHeight();
        v vVar = this.f204565d;
        if (contentHeight != vVar.f204576p) {
            vVar.f204576p = contentHeight;
            if (vVar.f204571h != null) {
                w3.f("SysWebView", "onContentHeightChanged, height:" + contentHeight);
                vVar.f204571h.g(contentHeight);
            }
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public void onOverScrolled(int i16, int i17, boolean z16, boolean z17) {
        super.onOverScrolled(i16, i17, z16, z17);
        g1 g1Var = this.f204565d.f204571h;
        if (g1Var != null) {
            g1Var.e(i16, i17, z16, z17, this);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public void onScrollChanged(int i16, int i17, int i18, int i19) {
        super.onScrollChanged(i16, i17, i18, i19);
        v vVar = this.f204565d;
        com.tencent.xweb.WebView webView = vVar.f204567d;
        if (webView != null) {
            webView.M0(i16, i17, i18, i19);
        }
        g1 g1Var = vVar.f204571h;
        if (g1Var != null) {
            g1Var.d(i16, i17, i18, i19, this);
        }
    }

    @Override // android.view.View
    public boolean overScrollBy(int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29, boolean z16) {
        g1 g1Var = this.f204565d.f204571h;
        if (g1Var != null) {
            g1Var.f(i16, i17, i18, i19, i26, i27, i28, i29, z16, this);
        }
        return super.overScrollBy(i16, i17, i18, i19, i26, i27, i28, i29, z16);
    }
}
