package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.DialogInterface;
import android.view.Window;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.webview.FinderWebViewHelper;
import com.tencent.mm.plugin.finder.webview.RelativeInterceptScrollLayout;
import com.tencent.mm.plugin.scanner.MultiCodeMaskView;
import com.tencent.mm.ui.widget.MMWebView;
import java.util.UUID;

/* loaded from: classes6.dex */
public final class m implements com.tencent.mm.plugin.finder.webview.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final ep2.g f124592a;

    /* renamed from: b, reason: collision with root package name */
    public final String f124593b;

    /* renamed from: c, reason: collision with root package name */
    public MMWebView f124594c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f124595d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f124596e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f124597f;

    /* renamed from: g, reason: collision with root package name */
    public DialogInterface.OnDismissListener f124598g;

    /* renamed from: h, reason: collision with root package name */
    public final h f124599h;

    /* renamed from: i, reason: collision with root package name */
    public final FinderWebViewHelper f124600i;

    public m(ep2.g dialog, String url) {
        kotlin.jvm.internal.o.g(dialog, "dialog");
        kotlin.jvm.internal.o.g(url, "url");
        this.f124592a = dialog;
        this.f124593b = url;
        h hVar = new h(dialog, dialog.e());
        this.f124599h = hVar;
        Context context = dialog.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        wq4.am amVar = new wq4.am();
        amVar.f394891e = UUID.randomUUID().toString();
        amVar.f394892f = url;
        FinderWebViewHelper finderWebViewHelper = new FinderWebViewHelper(context, amVar, null, 0, null, 28, null);
        finderWebViewHelper.setDialogWindow(dialog.getWindow());
        MultiCodeMaskView multiCodeMaskView = hVar.f124282h;
        if (multiCodeMaskView == null) {
            kotlin.jvm.internal.o.o("codeMaskView");
            throw null;
        }
        finderWebViewHelper.setCodeMaskView(multiCodeMaskView);
        this.f124600i = finderWebViewHelper;
        finderWebViewHelper.addWebViewStateListener(new k(this));
        this.f124594c = finderWebViewHelper.getWithInitWebView();
        ah0.v.V(new l(this));
        Window window = dialog.getWindow();
        if (window != null) {
            window.setWindowAnimations(R.style.f50206tb);
        }
        dialog.setOnDismissListener(new i(this));
        MMWebView mMWebView = this.f124594c;
        kotlin.jvm.internal.o.d(mMWebView);
        hVar.f124277c = mMWebView;
        mMWebView.O0(new d(hVar));
        RelativeInterceptScrollLayout relativeInterceptScrollLayout = hVar.f124276b;
        if (relativeInterceptScrollLayout == null) {
            kotlin.jvm.internal.o.o("mWebViewContainer");
            throw null;
        }
        relativeInterceptScrollLayout.addView(hVar.f124277c, new RelativeLayout.LayoutParams(-1, -1));
        MMWebView mMWebView2 = hVar.f124277c;
        if (mMWebView2 != null) {
            mMWebView2.setWebViewCallbackClient(hVar.f124285k);
        }
        hVar.f124284j = new j(this);
    }

    @Override // com.tencent.mm.plugin.finder.webview.n0
    public ep2.m a() {
        return this.f124592a;
    }
}
