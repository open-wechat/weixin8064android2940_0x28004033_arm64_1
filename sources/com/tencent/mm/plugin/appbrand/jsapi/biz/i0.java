package com.tencent.mm.plugin.appbrand.jsapi.biz;

import android.webkit.ValueCallback;
import com.tencent.mm.ipcinvoker.type.IPCString;

/* loaded from: classes.dex */
public final class i0 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f75482a;

    public i0(com.tencent.mm.ipcinvoker.r rVar) {
        this.f75482a = rVar;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        this.f75482a.a(new JsApiOpenBizPublishImageForAppBrand$IPCBizPublishImageAppBrandRet(true, "", new IPCString((String) obj)));
    }
}
