package com.tencent.mm.plugin.webview.ui.tools.media;

import android.app.Activity;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.youtu.sdkkitframework.common.StateEvent;

/* loaded from: classes3.dex */
public final class l0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f175738d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n0 f175739e;

    public l0(Activity activity, n0 n0Var) {
        this.f175738d = activity;
        this.f175739e = n0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebViewUI webViewUI;
        gj4.m mVar;
        Activity activity = this.f175738d;
        if (!(activity instanceof WebViewUI) || (webViewUI = (WebViewUI) activity) == null || (mVar = webViewUI.f173806x0) == null) {
            return;
        }
        rn0.g1 g1Var = this.f175739e.f175745a;
        kotlin.jvm.internal.o.d(g1Var);
        mVar.C(g1Var.f399816f, StateEvent.ProcessResult.FAILED);
    }
}
