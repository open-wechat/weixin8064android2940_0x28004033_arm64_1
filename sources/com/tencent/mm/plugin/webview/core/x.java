package com.tencent.mm.plugin.webview.core;

import android.webkit.ValueCallback;

/* loaded from: classes3.dex */
public final class x implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f171982a;

    public x(di5.l lVar) {
        this.f171982a = lVar;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        String str = (String) obj;
        kotlin.jvm.internal.o.d(str);
        this.f171982a.invoke(str);
    }
}
