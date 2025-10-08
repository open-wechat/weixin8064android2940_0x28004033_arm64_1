package com.tencent.mm.plugin.lite.logic;

import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.liteapp.gen.StartAction;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes12.dex */
public class y1 implements hj1.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c2 f135446a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f135447b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LiteAppReporter f135448c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppInfo f135449d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z0 f135450e;

    public y1(z0 z0Var, c2 c2Var, String str, LiteAppReporter liteAppReporter, WxaLiteAppInfo wxaLiteAppInfo) {
        this.f135450e = z0Var;
        this.f135446a = c2Var;
        this.f135447b = str;
        this.f135448c = liteAppReporter;
        this.f135449d = wxaLiteAppInfo;
    }

    @Override // hj1.p
    public void a(hj1.q qVar) {
        c2 c2Var = this.f135446a;
        if (c2Var != null) {
            c2Var.f135300e = System.currentTimeMillis();
            c2Var.f135301f = c2Var.f135300e;
        }
        boolean zK0 = x8.K0(qVar.f262091d);
        z0 z0Var = this.f135450e;
        String str = this.f135447b;
        LiteAppReporter liteAppReporter = this.f135448c;
        if (!zK0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "start to download liteapp:%s fileSize:%d url:%s", str, Integer.valueOf(qVar.f262095h), qVar.f262091d);
            if (liteAppReporter != null) {
                liteAppReporter.logStart(StartAction.CHECK_PACKAGE_UPDATE_SUCCESS, "Tinker");
            }
            y0.INSTANCE.b(qVar, "release", this.f135446a, this.f135448c, z0Var.f135456c);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "checkLiteApp boots, url is null errorCode:%d responseState:%d", Integer.valueOf(qVar.f262096i), qVar.f262089b);
        if (liteAppReporter != null) {
            int i16 = qVar.f262096i;
            if (5 == i16) {
                liteAppReporter.logStart(StartAction.CHECK_PACKAGE_UPDATE_FAILED, "Tinker", i16);
            } else if (2 == i16) {
                liteAppReporter.logStart(StartAction.CHECK_PACKAGE_UPDATE_NO_NEED, "Tinker");
            }
        }
        com.tencent.mm.plugin.lite.api.h hVar = z0Var.f135456c;
        if (hVar != null) {
            WxaLiteAppInfo wxaLiteAppInfo = this.f135449d;
            if (wxaLiteAppInfo != null) {
                ((v1) hVar).success(wxaLiteAppInfo, 1);
            } else {
                ((v1) hVar).fail(str, 2);
            }
        }
    }
}
