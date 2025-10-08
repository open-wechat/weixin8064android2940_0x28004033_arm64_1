package com.tencent.mm.plugin.finder.webview;

import com.tencent.mm.plugin.webview.core.c3;
import wq4.am;
import yb0.m2;

/* loaded from: classes6.dex */
public final class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderWebViewHelper f128649d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f128650e;

    public b0(FinderWebViewHelper finderWebViewHelper, String str) {
        this.f128649d = finderWebViewHelper;
        this.f128650e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderWebViewHelper finderWebViewHelper = this.f128649d;
        am amVar = finderWebViewHelper.homeContext;
        String str = this.f128650e;
        if (amVar != null) {
            amVar.f394892f = str;
        }
        m2 m2Var = finderWebViewHelper.webViewController;
        if (m2Var != null) {
            ((c3) m2Var).x1(str, null, false);
        }
    }
}
