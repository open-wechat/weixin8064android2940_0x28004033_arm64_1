package com.tencent.mm.plugin.box.webview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.WindowManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.xweb.WebView;
import com.tencent.xweb.d;
import eo.h;
import java.lang.Thread;
import java.lang.reflect.Field;
import qj1.a;
import qj1.c;
import uc.f;
import xn.b;
import zc1.n0;
import zc1.o0;

/* loaded from: classes6.dex */
public class BoxWebView extends MMWebView {
    public Context F;

    public BoxWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.F = context;
        T0();
    }

    public final void T0() {
        m2.j("MicroMsg.Flight.FlightWebView", "init FlightWebView", null);
        if (h.c(19)) {
            return;
        }
        try {
            Object objA = new b(new b(new b(new b(new b(new b(this, "mSysWebView", null).a(), "mProvider", null).a(), "mWebViewCore", null).a(), "sWebCoreHandler", null).a(), "mLooper", null).a(), "mThread", null).a();
            if (objA instanceof Thread) {
                Thread thread = (Thread) objA;
                m2.j("MicroMsg.Flight.FlightWebView", "tryInterruptAwaitingWebCoreThread, webCoreThread.getState = %s", thread.getState());
                if (thread.getState() == Thread.State.WAITING) {
                    thread.interrupt();
                }
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.Flight.FlightWebView", "tryInterruptAwaitingWebCoreThread, exception = %s", e16);
        }
    }

    public void U0(a aVar, c cVar) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        getSettings().z(true);
        getSettings().E(true);
        getSettings().r(false);
        getSettings().I(true);
        getSettings().J(0);
        getSettings().Q(o0.a(getContext(), getSettings().g(), (n0) f.a(n0.class)));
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
        d.g().d(true);
        d.g().f(this, true);
        getView().setHorizontalScrollBarEnabled(false);
        getView().setVerticalScrollBarEnabled(true);
        setConfigCallback((WindowManager) a3.f181960a.getSystemService("window"));
        if (aVar != null) {
            super.setWebChromeClient(aVar);
        }
        if (cVar != null) {
            super.setWebViewClient(cVar);
        }
        setBackgroundColor(-1);
        R0();
    }

    @Override // com.tencent.mm.ui.widget.MMWebView, com.tencent.xweb.WebView, zf5.f
    public void destroy() {
        this.F = null;
        super.setWebChromeClient(null);
        super.setWebViewClient(null);
        super.destroy();
    }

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

    public BoxWebView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.F = context;
        T0();
    }

    public BoxWebView(Context context) {
        super(context, null);
        this.F = context;
        T0();
    }
}
