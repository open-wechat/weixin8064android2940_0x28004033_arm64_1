package com.tencent.mm.plugin.webview.webcompt;

import android.webkit.ValueCallback;

/* loaded from: classes6.dex */
public final class y0 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f177760a;

    public y0(di5.l lVar) {
        this.f177760a = lVar;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        this.f177760a.invoke((String) obj);
    }
}
