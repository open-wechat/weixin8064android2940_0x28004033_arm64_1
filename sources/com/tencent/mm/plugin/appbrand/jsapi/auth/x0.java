package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.jsapi.auth.entity.MMAuthScopeRiskInfo;

/* loaded from: classes8.dex */
public class x0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ JsApiAuthorize$AuthorizeTask f75310d;

    public x0(JsApiAuthorize$AuthorizeTask jsApiAuthorize$AuthorizeTask) {
        this.f75310d = jsApiAuthorize$AuthorizeTask;
    }

    @Override // java.lang.Runnable
    public void run() {
        JsApiAuthorize$AuthorizeTask jsApiAuthorize$AuthorizeTask = this.f75310d;
        Context f139119d = jsApiAuthorize$AuthorizeTask.f74868g.getF139119d();
        MMAuthScopeRiskInfo mMAuthScopeRiskInfo = jsApiAuthorize$AuthorizeTask.H;
        m0.f75169a.a(f139119d, mMAuthScopeRiskInfo.f74989f, mMAuthScopeRiskInfo.f74991h, mMAuthScopeRiskInfo.f74990g, l0.f75159a.a(jsApiAuthorize$AuthorizeTask.f74868g.getF139119d(), jsApiAuthorize$AuthorizeTask.H), new w0(this));
    }
}
