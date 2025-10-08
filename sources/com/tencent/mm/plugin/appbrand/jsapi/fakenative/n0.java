package com.tencent.mm.plugin.appbrand.jsapi.fakenative;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class n0 implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WxaOpenLiteAppBusinessViewTask f76205a;

    public n0(WxaOpenLiteAppBusinessViewTask wxaOpenLiteAppBusinessViewTask) {
        this.f76205a = wxaOpenLiteAppBusinessViewTask;
    }

    @Override // i40.f0
    public void fail() {
        m2.e("MicroMsg.WxaOpenLiteAppBusinessViewTask", "start liteApp fail", null);
        WxaOpenLiteAppBusinessViewResult wxaOpenLiteAppBusinessViewResult = new WxaOpenLiteAppBusinessViewResult();
        wxaOpenLiteAppBusinessViewResult.f76139d = 10002;
        wxaOpenLiteAppBusinessViewResult.f76140e = "fail: start liteApp fail";
        this.f76205a.finishProcess(wxaOpenLiteAppBusinessViewResult);
    }

    @Override // i40.f0
    public void success() {
        m2.j("MicroMsg.WxaOpenLiteAppBusinessViewTask", "start liteApp success", null);
    }
}
