package com.tencent.mm.plugin.lite;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class q0 implements com.tencent.mm.plugin.lite.api.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f135532a;

    public q0(w wVar, di5.l lVar) {
        this.f135532a = lVar;
    }

    @Override // com.tencent.mm.plugin.lite.api.h
    public void fail(String str, int i16) {
        m2.e("MicroMsg.MMWxaLiteAppCenter", "checkLiteAppAndGetPath check fail, errCode: " + i16, null);
        this.f135532a.invoke("");
    }

    @Override // com.tencent.mm.plugin.lite.api.h
    public void success(WxaLiteAppInfo wxaLiteAppInfo, int i16) {
        m2.j("MicroMsg.MMWxaLiteAppCenter", "checkLiteAppAndGetPath check success, path: " + wxaLiteAppInfo.path, null);
        this.f135532a.invoke(wxaLiteAppInfo.path);
    }
}
