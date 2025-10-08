package com.tencent.mm.plugin.webview.luggage;

import android.webkit.WebView;

/* loaded from: classes6.dex */
public class k0 implements WebView.FindListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f172513a;

    public k0(e0 e0Var) {
        this.f172513a = e0Var;
    }

    @Override // android.webkit.WebView.FindListener
    public void onFindResultReceived(int i16, int i17, boolean z16) {
        this.f172513a.f172160w.d(i16, i17, z16);
    }
}
