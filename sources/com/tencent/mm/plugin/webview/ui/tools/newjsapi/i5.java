package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.webkit.ValueCallback;
import com.tencent.mm.ipcinvoker.type.IPCString;

/* loaded from: classes.dex */
public final class i5 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f176113a;

    public i5(com.tencent.mm.ipcinvoker.r rVar) {
        this.f176113a = rVar;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        this.f176113a.a(new JsApiOpenBizPublishImage$IPCBizPublishImageRet(true, "", new IPCString((String) obj)));
    }
}
