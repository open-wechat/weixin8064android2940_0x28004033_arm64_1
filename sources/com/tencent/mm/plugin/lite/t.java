package com.tencent.mm.plugin.lite;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class t implements vz2.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppInfo f135629a;

    public t(WxaLiteAppInfo wxaLiteAppInfo) {
        this.f135629a = wxaLiteAppInfo;
    }

    @Override // vz2.h
    public void a() {
        m2.s("MicroMsg.WxaLiteAppTaskPreloadReceiver", "geta8key fail: " + this.f135629a.appId, null);
    }

    @Override // vz2.h
    public void b(vz2.g info) {
        kotlin.jvm.internal.o.g(info, "info");
        StringBuilder sb6 = new StringBuilder("geta8key success:");
        WxaLiteAppInfo wxaLiteAppInfo = this.f135629a;
        sb6.append(wxaLiteAppInfo.appId);
        m2.j("MicroMsg.WxaLiteAppTaskPreloadReceiver", sb6.toString(), null);
        LiteAppCenter.setAuthInfo(wxaLiteAppInfo.appId, info.f387503a, info.f387505c, info.f387506d, true);
        LiteAppCenter.setAuthInfo(wxaLiteAppInfo.appId, info.f387503a, info.f387505c, info.f387506d, false);
    }
}
