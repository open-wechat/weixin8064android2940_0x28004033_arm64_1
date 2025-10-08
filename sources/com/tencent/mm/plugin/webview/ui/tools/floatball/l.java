package com.tencent.mm.plugin.webview.ui.tools.floatball;

import android.webkit.ValueCallback;

/* loaded from: classes.dex */
public final class l implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f174157a;

    public l(di5.l lVar) {
        this.f174157a = lVar;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        this.f174157a.invoke(Boolean.valueOf(Boolean.parseBoolean((String) obj)));
    }
}
