package com.tencent.mm.plugin.lite.logic;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes12.dex */
public class f2 implements hj1.p {

    /* renamed from: a */
    public final /* synthetic */ c2 f135328a;

    /* renamed from: b */
    public final /* synthetic */ String f135329b;

    /* renamed from: c */
    public final /* synthetic */ WxaLiteAppInfo f135330c;

    public f2(g2 g2Var, c2 c2Var, String str, WxaLiteAppInfo wxaLiteAppInfo) {
        this.f135328a = c2Var;
        this.f135329b = str;
        this.f135330c = wxaLiteAppInfo;
    }

    @Override // hj1.p
    public void a(hj1.q qVar) {
        c2 c2Var = this.f135328a;
        if (c2Var != null) {
            c2Var.f135300e = System.currentTimeMillis();
            c2Var.f135301f = c2Var.f135300e;
        }
        boolean zK0 = x8.K0(qVar.f262091d);
        String str = this.f135329b;
        if (!zK0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "start to download liteapp:%s fileSize:%d url:%s", str, Integer.valueOf(qVar.f262095h), qVar.f262091d);
            y0.INSTANCE.b(qVar, "release", this.f135328a, null, z0.r().f135456c);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "checkLiteApp, url is null, appId:%s errorCode:%d responseState:%d", str, Integer.valueOf(qVar.f262096i), qVar.f262089b);
        if (z0.r().f135456c != null) {
            WxaLiteAppInfo wxaLiteAppInfo = this.f135330c;
            if (wxaLiteAppInfo != null) {
                ((v1) z0.r().f135456c).success(wxaLiteAppInfo, 1);
            } else {
                ((v1) z0.r().f135456c).fail(str, 2);
            }
        }
    }
}
