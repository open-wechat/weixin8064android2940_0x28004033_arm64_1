package com.tencent.xweb;

import android.view.View;

/* loaded from: classes6.dex */
public class b1 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebView f204204d;

    public b1(WebView webView) {
        this.f204204d = webView;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        WebView webView = this.f204204d;
        View.OnLongClickListener onLongClickListener = webView.f204186g;
        if (onLongClickListener != null) {
            return onLongClickListener.onLongClick(webView);
        }
        return false;
    }
}
