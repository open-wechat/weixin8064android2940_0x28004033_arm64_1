package com.tencent.mm.plugin.lite.logic;

import com.tencent.liteapp.storage.WxaLiteAppInfo;

/* loaded from: classes12.dex */
public class e1 implements ec0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.lite.api.h f135313a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f135314b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f135315c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f135316d;

    public e1(z0 z0Var, com.tencent.mm.plugin.lite.api.h hVar, String str, String str2) {
        this.f135316d = z0Var;
        this.f135313a = hVar;
        this.f135314b = str;
        this.f135315c = str2;
    }

    @Override // ec0.e
    public void a(String str) {
        com.tencent.mm.plugin.lite.api.h hVar = this.f135313a;
        if (hVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "checkCustomDownloadLiteApp fail: %s", this.f135314b);
        } else {
            hVar.fail(this.f135315c, 5);
        }
    }

    @Override // ec0.e
    public void onSuccess(String str) {
        WxaLiteAppInfo wxaLiteAppInfoX = this.f135316d.x(str, null);
        com.tencent.mm.plugin.lite.api.h hVar = this.f135313a;
        if (hVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "checkCustomDownloadLiteApp success: %s", str);
        } else if (wxaLiteAppInfoX != null) {
            hVar.success(wxaLiteAppInfoX, 0);
        } else {
            hVar.fail(str, 5);
        }
    }
}
