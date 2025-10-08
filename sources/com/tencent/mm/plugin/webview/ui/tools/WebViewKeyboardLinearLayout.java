package com.tencent.mm.plugin.webview.ui.tools;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import com.tencent.mm.ui.KeyboardLinearLayout;

/* loaded from: classes6.dex */
public class WebViewKeyboardLinearLayout extends KeyboardLinearLayout {

    /* renamed from: t */
    public static Boolean f173715t;

    /* renamed from: m */
    public boolean f173716m;

    /* renamed from: n */
    public boolean f173717n;

    /* renamed from: o */
    public int f173718o;

    /* renamed from: p */
    public int f173719p;

    /* renamed from: q */
    public int f173720q;

    /* renamed from: r */
    public int f173721r;

    /* renamed from: s */
    public int f173722s;

    public WebViewKeyboardLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f173716m = false;
        this.f173722s = -1;
        i();
    }

    private int getHideKeyHeightRate() {
        if (this.f173722s < 0) {
            int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_webview_keyboard_screen_height_hide_rate, 10);
            int i16 = iSa > 0 ? iSa : 10;
            this.f173722s = i16;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewKeyboardLinearLayout", "hide rate:%d", Integer.valueOf(i16));
        }
        return this.f173722s;
    }

    @Override // com.tencent.mm.ui.KeyboardLinearLayout
    public void d(int i16) {
        if (eo.h.c(30)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewKeyboardLinearLayout", "api30, ban onLayout method", null);
            return;
        }
        Rect rect = new Rect();
        getWindowVisibleDisplayFrame(rect);
        int height = getRootView().getHeight();
        if (!this.f173716m) {
            this.f173716m = true;
            this.f173720q = i16;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewKeyboardLinearLayout", "init height:%d", Integer.valueOf(i16));
            super.e(-1);
            this.f173721r = height - rect.bottom;
        }
        rect.toString();
        int iHeight = rect.height();
        this.f173720q = iHeight;
        if (this.f173718o != iHeight) {
            int height2 = (getRootView().getHeight() - this.f173721r) - rect.top;
            int i17 = height2 - iHeight;
            if (i17 > height2 / getHideKeyHeightRate()) {
                this.f173717n = true;
                this.f173719p = i17;
                super.e(-3);
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewKeyboardLinearLayout", "onLayout, show keyboard!! mHeight: " + this.f173720q + " b: " + i16 + " mKBHeight: " + this.f173719p, null);
            } else {
                this.f173717n = false;
                super.e(-2);
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewKeyboardLinearLayout", "onLayout, hide keyboard!! mHeight: " + this.f173720q + " b: " + i16, null);
            }
            this.f173718o = iHeight;
        }
    }

    @Override // com.tencent.mm.ui.KeyboardLinearLayout
    public void e(int i16) {
        super.e(i16);
    }

    public final int getKeyBoardHeight() {
        return this.f173719p;
    }

    public final void i() {
        if (f173715t == null) {
            Boolean boolValueOf = Boolean.valueOf(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_webview_enable_new_kb_height, 1) == 1);
            f173715t = boolValueOf;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewKeyboardLinearLayout", "initKbListenerByApi30 enableNewKbHeight: %s", boolValueOf);
        }
        if (eo.h.c(30)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewKeyboardLinearLayout", "keyboard api30 rootView: %s", getRootView());
            getRootView().post(new u4(this));
        }
    }

    @Override // com.tencent.mm.ui.KeyboardLinearLayout, com.tencent.mm.ui.base.OnLayoutChangedLinearLayout, com.tencent.mm.ui.widget.DrawnCallBackLinearLayout, android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
    }

    public WebViewKeyboardLinearLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f173716m = false;
        this.f173722s = -1;
        i();
    }
}
