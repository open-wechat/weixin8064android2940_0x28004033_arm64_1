package com.tencent.mm.plugin.lite.logic;

import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.liteapp.gen.OtherAction;
import com.tencent.liteapp.storage.WxaLiteAppBaselibInfo;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes12.dex */
public class t1 implements hj1.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c2 f135408a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LiteAppReporter f135409b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.lite.api.f f135410c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppBaselibInfo f135411d;

    public t1(z0 z0Var, c2 c2Var, LiteAppReporter liteAppReporter, com.tencent.mm.plugin.lite.api.f fVar, WxaLiteAppBaselibInfo wxaLiteAppBaselibInfo) {
        this.f135408a = c2Var;
        this.f135409b = liteAppReporter;
        this.f135410c = fVar;
        this.f135411d = wxaLiteAppBaselibInfo;
    }

    @Override // hj1.p
    public void a(hj1.q qVar) {
        c2 c2Var = this.f135408a;
        if (c2Var != null) {
            c2Var.f135300e = System.currentTimeMillis();
            c2Var.f135301f = c2Var.f135300e;
        }
        boolean zK0 = x8.K0(qVar.f262091d);
        LiteAppReporter liteAppReporter = this.f135409b;
        if (!zK0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "start to download liteapp baselib filesize:%d url:%s", Integer.valueOf(qVar.f262095h), qVar.f262091d);
            if (liteAppReporter != null) {
                liteAppReporter.logOther(OtherAction.CHECK_BASE_LIBRARY_UPDATE_SUCCESS, "Tinker");
            }
            y0.INSTANCE.c(qVar, "release", this.f135408a, this.f135409b, this.f135410c);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "checkLiteAppBaselib, url is null errorCode:%d responseState:%d", Integer.valueOf(qVar.f262096i), qVar.f262089b);
        WxaLiteAppBaselibInfo wxaLiteAppBaselibInfo = this.f135411d;
        if (liteAppReporter != null) {
            liteAppReporter.logOther(wxaLiteAppBaselibInfo != null ? OtherAction.CHECK_BASE_LIBRARY_UPDATE_NO_NEED : OtherAction.CHECK_BASE_LIBRARY_UPDATE_FAILED, "Tinker");
        }
        com.tencent.mm.plugin.lite.api.f fVar = this.f135410c;
        if (fVar != null) {
            if (wxaLiteAppBaselibInfo != null) {
                fVar.b(wxaLiteAppBaselibInfo, 1);
            } else {
                fVar.a(2);
            }
        }
    }
}
