package com.tencent.mm.feature.lite;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public class n0 implements ec0.e {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.lite.api.h f63295a;

    /* renamed from: b */
    public final /* synthetic */ String f63296b;

    /* renamed from: c */
    public final /* synthetic */ i f63297c;

    public n0(i iVar, com.tencent.mm.plugin.lite.api.h hVar, String str) {
        this.f63297c = iVar;
        this.f63295a = hVar;
        this.f63296b = str;
    }

    @Override // ec0.e
    public void a(String str) {
        m2.j("MicroMsg.LiteAppFeatureService", "checkGameLiteApp onError: " + str, null);
        com.tencent.mm.plugin.lite.api.h hVar = this.f63295a;
        if (hVar != null) {
            hVar.fail(this.f63296b, 2);
        }
    }

    @Override // ec0.e
    public void onSuccess(String str) {
        m2.j("MicroMsg.LiteAppFeatureService", "checkGameLiteApp onSuccess: " + str, null);
        WxaLiteAppInfo wxaLiteAppInfoZb = this.f63297c.Zb(str);
        com.tencent.mm.plugin.lite.api.h hVar = this.f63295a;
        if (hVar != null) {
            hVar.success(wxaLiteAppInfoZb, 0);
        }
    }
}
