package com.tencent.mm.ui.widget;

import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.graphics.Canvas;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.ValueCallback;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.xweb.WebView;
import com.tencent.xweb.f1;
import com.tencent.xweb.s0;
import eg5.k;
import eo.h;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import js4.e;
import org.xwalk.core.XWalkEnvironment;
import qo4.i2;
import y45.c2;
import y45.f2;
import y45.g2;

/* loaded from: classes6.dex */
public class MMWebView extends WebView implements ma5.a {
    public static final CopyOnWriteArrayList E = new CopyOnWriteArrayList();
    public g2 A;
    public final CopyOnWriteArrayList B;
    public boolean C;
    public final List D;

    /* renamed from: s */
    public String f197974s;

    /* renamed from: t */
    public boolean f197975t;

    /* renamed from: u */
    public final i2 f197976u;

    /* renamed from: v */
    public int f197977v;

    /* renamed from: w */
    public final String f197978w;

    /* renamed from: x */
    public boolean f197979x;

    /* renamed from: y */
    public View.OnTouchListener f197980y;

    /* renamed from: z */
    public final Set f197981z;

    public MMWebView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, f1.WV_KIND_NONE);
    }

    public static void S0(boolean z16) {
        Iterator it = E.iterator();
        while (it.hasNext()) {
            MMWebView mMWebView = (MMWebView) ((WeakReference) it.next()).get();
            if (mMWebView != null) {
                if (z16) {
                    mMWebView.getSettings().B(2);
                } else {
                    mMWebView.getSettings().B(0);
                }
            }
        }
    }

    @Override // com.tencent.xweb.WebView
    public void M0(int i16, int i17, int i18, int i19) {
        g2 g2Var = this.A;
        if (g2Var != null) {
            g2Var.B3(i16, i17, i18, i19);
        }
        Iterator it = this.B.iterator();
        while (it.hasNext()) {
            ((g2) it.next()).B3(i16, i17, i18, i19);
        }
    }

    public void O0(g2 g2Var) {
        this.B.add(g2Var);
    }

    public void P0() {
    }

    public void Q0() {
        super.setOnTouchListener(new c2(this));
    }

    public void R0() {
        setScrollbarFadingEnabled(true);
        setScrollBarStyle(0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0023, code lost:
    
        r1.remove(r3);
     */
    @Override // com.tencent.xweb.WebView, zf5.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void destroy() {
        /*
            r5 = this;
            r0 = 1
            super.destroy()     // Catch: java.lang.Throwable -> L29
            java.util.Set r1 = r5.f197981z     // Catch: java.lang.Throwable -> L29
            r1.clear()     // Catch: java.lang.Throwable -> L29
            java.util.concurrent.CopyOnWriteArrayList r1 = com.tencent.mm.ui.widget.MMWebView.E     // Catch: java.lang.Throwable -> L29
            java.util.Iterator r2 = r1.iterator()     // Catch: java.lang.Throwable -> L29
        Lf:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L29
            if (r3 == 0) goto L26
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L29
            java.lang.ref.WeakReference r3 = (java.lang.ref.WeakReference) r3     // Catch: java.lang.Throwable -> L29
            java.lang.Object r4 = r3.get()     // Catch: java.lang.Throwable -> L29
            com.tencent.mm.ui.widget.MMWebView r4 = (com.tencent.mm.ui.widget.MMWebView) r4     // Catch: java.lang.Throwable -> L29
            if (r4 != r5) goto Lf
            r1.remove(r3)     // Catch: java.lang.Throwable -> L29
        L26:
            r5.f197979x = r0
            goto L35
        L29:
            r1 = move-exception
            java.lang.String r2 = "MicroMsg.MMWebView"
            java.lang.String r3 = "catch in destroy()"
            r4 = 0
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L36
            com.tencent.mm.sdk.platformtools.m2.n(r2, r1, r3, r4)     // Catch: java.lang.Throwable -> L36
            goto L26
        L35:
            return
        L36:
            r1 = move-exception
            r5.f197979x = r0
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.widget.MMWebView.destroy():void");
    }

    @Override // com.tencent.xweb.WebView, zf5.f
    public void evaluateJavascript(String str, ValueCallback valueCallback) {
        boolean z16;
        if (x8.K0(str)) {
            return;
        }
        if (this.f197979x) {
            m2.s("MicroMsg.MMWebView", "EvaluateJavascript can not after destroy. %s", new c4());
            z16 = false;
        } else {
            z16 = true;
        }
        if (z16) {
            if (h.c(19)) {
                super.evaluateJavascript(str, valueCallback);
                return;
            }
            try {
                if (!str.startsWith("javascript:")) {
                    str = "javascript:".concat(str);
                }
                super.loadUrl(str);
            } catch (Exception e16) {
                m2.j("MicroMsg.MMWebView", "evaluateJavascript failed : %s", e16.getMessage());
            }
        }
    }

    public void f(Context context) {
        if (context instanceof VASActivity) {
            context = ((VASActivity) context).getContainerActivity();
        }
        if (getContext() instanceof MutableContextWrapper) {
            MutableContextWrapper mutableContextWrapper = (MutableContextWrapper) getContext();
            if (mutableContextWrapper.getBaseContext() == context) {
                return;
            }
            mutableContextWrapper.setBaseContext(context);
        }
    }

    public Context getActivityContextIfHas() {
        return getContext() instanceof MutableContextWrapper ? ((MutableContextWrapper) getContext()).getBaseContext() : getContext();
    }

    public float getMMDensity() {
        float f16 = e.f();
        f1 currentInstanceWebCoreType = getCurrentInstanceWebCoreType();
        f1 f1Var = f1.WV_KIND_CW;
        f1 f1Var2 = f1.WV_KIND_PINUS;
        if (currentInstanceWebCoreType != f1Var && getCurrentInstanceWebCoreType() != f1Var2) {
            return f16;
        }
        k kVar = XWalkEnvironment.f321767a;
        return WebView.getCurrentModuleWebCoreType() == f1Var2 && XWalkEnvironment.o() && XWalkEnvironment.f(TXLiveConstants.PUSH_EVT_ROOM_USERLIST) ? XWalkEnvironment.f321774h : false ? getResources().getDisplayMetrics().density : f16;
    }

    public i2 getPerformanceHelper() {
        return this.f197976u;
    }

    public String getRandomStr() {
        return this.f197974s;
    }

    public int getWebViewContextType() {
        Context context = getContext();
        if (context instanceof MutableContextWrapper) {
            context = ((MutableContextWrapper) context).getBaseContext();
        }
        if (context == null) {
            return 0;
        }
        return context instanceof Activity ? 1 : 2;
    }

    @Override // ma5.a
    public boolean h0(Canvas canvas) {
        if (isXWalkKernel()) {
            E0(canvas);
            return true;
        }
        draw(canvas);
        return true;
    }

    @Override // com.tencent.xweb.WebView, zf5.f
    public void loadUrl(String str) {
        super.loadUrl(str);
    }

    @Override // com.tencent.xweb.WebView, zf5.f
    public final void onHide() {
        if (this.C) {
            return;
        }
        super.onHide();
        this.C = true;
    }

    @Override // com.tencent.xweb.WebView, zf5.f
    public final void onShow() {
        super.onShow();
        this.C = false;
    }

    public void setCleanOnDetached(boolean z16) {
    }

    @Override // com.tencent.xweb.WebView, android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.f197980y = onTouchListener;
    }

    public void setPreload(boolean z16) {
        this.f197975t = z16;
    }

    public void setRandomStr(String str) {
        this.f197974s = str;
    }

    @Override // com.tencent.xweb.WebView, zf5.f
    public void setWebChromeClient(s0 s0Var) {
        boolean z16 = s0Var instanceof f2;
        List list = this.D;
        if (z16) {
            ((f2) s0Var).f429826a = list;
        }
        if (s0Var == null) {
            ((ArrayList) list).clear();
        }
        super.setWebChromeClient(s0Var);
    }

    public MMWebView(Context context, AttributeSet attributeSet, int i16) {
        this(context, attributeSet, i16, f1.WV_KIND_NONE);
    }

    public MMWebView(Context context, AttributeSet attributeSet, int i16, f1 f1Var) {
        super(context, attributeSet, i16, f1Var);
        this.f197976u = new i2();
        this.f197977v = 0;
        this.f197978w = "MMWebView_" + System.currentTimeMillis();
        this.f197981z = new HashSet();
        this.A = null;
        this.B = new CopyOnWriteArrayList();
        this.C = false;
        this.D = new ArrayList();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.MMWebView", "MMWebView create not in main thread, stack: %s", new c4());
            String str = z.f182616a;
        }
        setBackgroundColor(context.getResources().getColor(R.color.aaw));
        try {
            removeJavascriptInterface("searchBoxJavaBridge_");
        } catch (Exception e16) {
            m2.e("MicroMsg.MMWebView", "removeConfigJsInterface, ex = %s", e16.getMessage());
        }
        E.add(new WeakReference(this));
    }
}
