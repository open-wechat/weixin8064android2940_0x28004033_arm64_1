package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Bundle;
import com.tencent.mm.autogen.events.JsApiOfflineUserBindQueryResultCallBackEvent;

/* loaded from: classes10.dex */
public class k8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ JsApiOfflineUserBindQueryResultCallBackEvent f76562d;

    /* renamed from: e */
    public final /* synthetic */ Bundle f76563e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f76564f;

    public k8(l8 l8Var, JsApiOfflineUserBindQueryResultCallBackEvent jsApiOfflineUserBindQueryResultCallBackEvent, Bundle bundle, com.tencent.mm.ipcinvoker.r rVar) {
        this.f76562d = jsApiOfflineUserBindQueryResultCallBackEvent;
        this.f76563e = bundle;
        this.f76564f = rVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        JsApiOfflineUserBindQueryResultCallBackEvent jsApiOfflineUserBindQueryResultCallBackEvent = this.f76562d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCLoadPayOfflineUserBindQuery", "event.data.callback\uff0cresult \uff1a%s", jsApiOfflineUserBindQueryResultCallBackEvent.f51793h.f214468a);
        String str = jsApiOfflineUserBindQueryResultCallBackEvent.f51793h.f214468a;
        Bundle bundle = this.f76563e;
        bundle.putString("errMsg", str);
        this.f76564f.a(bundle);
    }
}
