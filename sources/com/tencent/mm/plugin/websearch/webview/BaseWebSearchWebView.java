package com.tencent.mm.plugin.websearch.webview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.xweb.WebView;
import com.tencent.xweb.d;
import com.tencent.xweb.h1;
import com.tencent.xweb.s0;
import eo.h;
import is4.a;
import java.lang.Thread;
import java.lang.reflect.Field;
import xn.b;

/* loaded from: classes6.dex */
public abstract class BaseWebSearchWebView extends MMWebView {
    public final Context F;

    public BaseWebSearchWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.F = context;
        T0();
    }

    public final void T0() {
        m2.j("MicroMsg.WebSearch.WebSearchWebView", "init WebSearchWebView", null);
        if (h.c(19)) {
            return;
        }
        try {
            Object objA = new b(new b(new b(new b(new b(new b(this, "mSysWebView", null).a(), "mProvider", null).a(), "mWebViewCore", null).a(), "sWebCoreHandler", null).a(), "mLooper", null).a(), "mThread", null).a();
            if (objA instanceof Thread) {
                Thread thread = (Thread) objA;
                m2.j("MicroMsg.WebSearch.WebSearchWebView", "tryInterruptAwaitingWebCoreThread, webCoreThread.getState = %s", thread.getState());
                if (thread.getState() == Thread.State.WAITING) {
                    thread.interrupt();
                }
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.WebSearch.WebSearchWebView", "tryInterruptAwaitingWebCoreThread, exception = %s", e16);
        }
    }

    public void U0(s0 s0Var, h1 h1Var) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        getSettings().z(true);
        getSettings().E(true);
        getSettings().r(false);
        getSettings().I(true);
        getSettings().J(0);
        getSettings().Q(getUserAgentString());
        getSettings().P(true);
        getSettings().G(true);
        getSettings().M(false);
        getSettings().L(false);
        getSettings().C(true);
        getSettings().D(true);
        getSettings().J(0);
        getSettings().l(10485760L);
        getSettings().m(this.F.getDir("webviewcache", 0).getAbsolutePath());
        getSettings().k(true);
        getSettings().t(true);
        getSettings().u(vj0.b.Y() + "databases/");
        getSettings().h(true);
        getSettings().i(true);
        d.g().d(true);
        d.g().f(this, true);
        getView().setHorizontalScrollBarEnabled(false);
        getView().setVerticalScrollBarEnabled(true);
        setConfigCallback((WindowManager) a3.f181960a.getSystemService("window"));
        if (s0Var != null) {
            super.setWebChromeClient(s0Var);
        }
        if (h1Var != null) {
            super.setWebViewClient(h1Var);
        }
        m2.j("MicroMsg.WebSearch.WebSearchWebView", "current webview core %s", getCurrentInstanceWebCoreType());
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        R0();
        getContext().getSharedPreferences(a3.e(), 0);
        float fB = js4.b.b(getContext());
        if (fB >= a.v(getContext()) || fB >= a.u(getContext()) || fB >= a.t(getContext())) {
            getSettings().O(132);
        } else if (fB >= a.s(getContext())) {
            getSettings().O(124);
        } else if (fB >= a.z(getContext())) {
            getSettings().O(116);
        } else if (fB >= a.w(getContext())) {
            getSettings().O(108);
        } else {
            a.x(getContext());
            if (fB >= 1.0f) {
                getSettings().O(100);
            } else if (fB >= a.y(getContext())) {
                getSettings().O(92);
            } else {
                getSettings().O(80);
            }
        }
        m2.j("MicroMsg.WebSearch.WebSearchWebView", "SetFontSize, fontSize = %f", Float.valueOf(fB));
    }

    public abstract String getUserAgentString();

    public void setConfigCallback(WindowManager windowManager) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            Field declaredField = WebView.class.getDeclaredField("mWebViewCore").getType().getDeclaredField("mBrowserFrame").getType().getDeclaredField("sConfigCallback");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            if (obj == null) {
                return;
            }
            Field declaredField2 = declaredField.getType().getDeclaredField("mWindowManager");
            declaredField2.setAccessible(true);
            declaredField2.set(obj, windowManager);
        } catch (Exception unused) {
        }
    }

    public BaseWebSearchWebView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.F = context;
        T0();
    }

    public BaseWebSearchWebView(Context context) {
        super(context, null);
        this.F = context;
        T0();
    }
}
