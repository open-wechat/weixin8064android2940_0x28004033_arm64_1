package com.tencent.mm.plugin.webview.ui.tools.widget;

import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class l extends com.tencent.mm.plugin.webview.core.d3 {

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f177213b;

    public l(WeakReference commWebView) {
        kotlin.jvm.internal.o.g(commWebView, "commWebView");
        this.f177213b = commWebView;
    }

    @Override // com.tencent.mm.plugin.webview.core.d3
    public void b(int i16, String reqUrl, int i17, int i18, String errMsg) {
        o1 o1Var;
        kotlin.jvm.internal.o.g(reqUrl, "reqUrl");
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        if (i16 != 0 && i16 != 2) {
            switch (i16) {
            }
        }
        WeakReference weakReference = this.f177213b;
        if (weakReference == null || (o1Var = (o1) weakReference.get()) == null) {
            return;
        }
        ((n4) o1Var).u();
    }

    @Override // com.tencent.mm.plugin.webview.core.d3
    public void m() {
        o1 o1Var;
        WeakReference weakReference = this.f177213b;
        if (weakReference == null || (o1Var = (o1) weakReference.get()) == null) {
            return;
        }
        ((n4) o1Var).m();
    }
}
