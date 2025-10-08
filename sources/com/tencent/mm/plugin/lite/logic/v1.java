package com.tencent.mm.plugin.lite.logic;

import com.tencent.liteapp.storage.WxaLiteAppInfo;

/* loaded from: classes12.dex */
public class v1 implements com.tencent.mm.plugin.lite.api.h {

    /* renamed from: a */
    public final /* synthetic */ z0 f135414a;

    public v1(z0 z0Var) {
        this.f135414a = z0Var;
    }

    @Override // com.tencent.mm.plugin.lite.api.h
    public void fail(String str, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "checkLiteApp %s fail. errCode: %d", str, Integer.valueOf(i16));
        z0.a(this.f135414a, str, null, i16);
    }

    @Override // com.tencent.mm.plugin.lite.api.h
    public void success(WxaLiteAppInfo wxaLiteAppInfo, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "checkLiteApp %s success. info: %s, errCode: %d", wxaLiteAppInfo.appId, wxaLiteAppInfo, Integer.valueOf(i16));
        z0.a(this.f135414a, wxaLiteAppInfo.appId, wxaLiteAppInfo, i16);
    }
}
