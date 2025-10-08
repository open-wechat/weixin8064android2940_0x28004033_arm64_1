package com.tencent.mm.plugin.webview.ui.tools.media;

import android.app.Activity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;

/* loaded from: classes3.dex */
public final class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f175734d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n0 f175735e;

    public k0(Activity activity, n0 n0Var) {
        this.f175734d = activity;
        this.f175735e = n0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gj4.m mVar;
        Activity activity = this.f175734d;
        tw4.e1.S(activity, activity.getString(R.string.anq));
        boolean z16 = activity instanceof WebViewUI;
        n0 n0Var = this.f175735e;
        if (z16 && (mVar = ((WebViewUI) activity).f173806x0) != null) {
            rn0.g1 g1Var = n0Var.f175745a;
            kotlin.jvm.internal.o.d(g1Var);
            mVar.C(g1Var.f399816f, oa.b.SUCCESS);
        }
        x0 x0Var = y0.f175772k;
        rn0.g1 g1Var2 = n0Var.f175745a;
        kotlin.jvm.internal.o.d(g1Var2);
        String videoVid = g1Var2.f399816f;
        kotlin.jvm.internal.o.f(videoVid, "videoVid");
        rn0.g1 g1Var3 = n0Var.f175745a;
        kotlin.jvm.internal.o.d(g1Var3);
        String mpUrl = g1Var3.f399814d;
        kotlin.jvm.internal.o.f(mpUrl, "mpUrl");
        rn0.g1 g1Var4 = n0Var.f175745a;
        kotlin.jvm.internal.o.d(g1Var4);
        x0Var.d(1, 101, videoVid, mpUrl, 0, g1Var4.f347282y);
    }
}
