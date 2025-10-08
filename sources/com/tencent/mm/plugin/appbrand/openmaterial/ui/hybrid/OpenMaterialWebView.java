package com.tencent.mm.plugin.appbrand.openmaterial.ui.hybrid;

import android.content.Context;
import android.util.AttributeSet;
import android.view.WindowManager;
import bv4.n0;
import com.tencent.mm.pluginsdk.ui.tools.z8;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.xweb.WebView;
import com.tencent.xweb.d;
import com.tencent.xweb.h1;
import com.tencent.xweb.s0;
import com.tencent.xweb.z0;
import eo.h;
import java.lang.Thread;
import java.lang.reflect.Field;
import xb0.f4;
import xn.b;
import yb0.l3;

/* loaded from: classes6.dex */
public class OpenMaterialWebView extends MMWebView {
    public Context F;

    public OpenMaterialWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.F = context;
        T0();
    }

    public final void T0() {
        m2.o("MicroMsg.AppBrand.OpenMaterialWebView", "init OpenMaterialWebView", new Object[0]);
        if (h.c(19)) {
            return;
        }
        try {
            Object objA = new b(new b(new b(new b(new b(new b(this, "mSysWebView", null).a(), "mProvider", null).a(), "mWebViewCore", null).a(), "sWebCoreHandler", null).a(), "mLooper", null).a(), "mThread", null).a();
            if (objA instanceof Thread) {
                Thread thread = (Thread) objA;
                m2.j("MicroMsg.AppBrand.OpenMaterialWebView", "tryInterruptAwaitingWebCoreThread, webCoreThread.getState = %s", thread.getState());
                if (thread.getState() == Thread.State.WAITING) {
                    thread.interrupt();
                }
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrand.OpenMaterialWebView", "tryInterruptAwaitingWebCoreThread, exception = %s", e16);
        }
    }

    public void U0(s0 s0Var, h1 h1Var) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        getSettings().z(true);
        getSettings().E(true);
        getSettings().r(false);
        getSettings().I(true);
        getSettings().J(0);
        z0 settings = getSettings();
        l3 l3Var = (l3) n0.c(l3.class);
        Context context = getContext();
        String strG = getSettings().g();
        ((f4) l3Var).getClass();
        settings.Q(z8.b(context, strG));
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
        super.setWebChromeClient(s0Var);
        super.setWebViewClient(h1Var);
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

    public OpenMaterialWebView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.F = context;
        T0();
    }

    public OpenMaterialWebView(Context context) {
        super(context, null);
        this.F = context;
        T0();
    }
}
