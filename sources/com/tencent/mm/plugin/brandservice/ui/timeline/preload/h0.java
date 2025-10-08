package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import android.webkit.ValueCallback;

/* loaded from: classes3.dex */
public final class h0 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f88926a;

    public h0(di5.l lVar) {
        this.f88926a = lVar;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        String str = (String) obj;
        kotlin.jvm.internal.o.d(str);
        this.f88926a.invoke(str);
    }
}
