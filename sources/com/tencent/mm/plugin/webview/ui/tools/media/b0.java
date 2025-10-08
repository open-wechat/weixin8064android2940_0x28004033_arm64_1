package com.tencent.mm.plugin.webview.ui.tools.media;

import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;

/* loaded from: classes3.dex */
public final class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MPVideoPlayFullScreenView f175685d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup.LayoutParams f175686e;

    public b0(MPVideoPlayFullScreenView mPVideoPlayFullScreenView, ViewGroup.LayoutParams layoutParams) {
        this.f175685d = mPVideoPlayFullScreenView;
        this.f175686e = layoutParams;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MPVideoPlayFullScreenView mPVideoPlayFullScreenView = this.f175685d;
        Context context = mPVideoPlayFullScreenView.getContext();
        if ((context instanceof WebViewUI) && ((WebViewUI) context).f173760g != null) {
            Context context2 = mPVideoPlayFullScreenView.getContext();
            kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.ui.tools.WebViewUI");
            ((WebViewUI) context2).f173760g.m();
        }
        mPVideoPlayFullScreenView.f175649e.setLayoutParams(this.f175686e);
    }
}
