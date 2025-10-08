package com.tencent.mm.plugin.webview.ui.tools.newjsapi.wechatpay;

import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class m implements mq4.m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f176499a;

    public m(r rVar) {
        this.f176499a = rVar;
    }

    @Override // mq4.m
    public final void onSessionId(String str) {
        if (str == null) {
            m2.e("MicroMsg.JsApiReportCrossPlatformPay", "onSessionId is null", null);
            return;
        }
        m2.j("MicroMsg.JsApiReportCrossPlatformPay", "onSessionId: ".concat(str), null);
        r rVar = this.f176499a;
        if (rVar != null) {
            rVar.a(new JsApiReportCrossPlatformPayResponse(str));
        }
    }
}
