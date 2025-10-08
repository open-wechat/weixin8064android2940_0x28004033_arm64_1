package com.tencent.mm.plugin.webview.luggage;

import android.os.Bundle;
import com.tencent.xweb.internal.ProxyWebViewClientExtension;

/* loaded from: classes6.dex */
public abstract class q1 extends ProxyWebViewClientExtension {

    /* renamed from: a, reason: collision with root package name */
    public ProxyWebViewClientExtension f172570a = new ProxyWebViewClientExtension();

    @Override // com.tencent.xweb.internal.ProxyWebViewClientExtension
    public Object onMiscCallBack(String str, Bundle bundle) {
        return this.f172570a.onMiscCallBack(str, bundle);
    }
}
