package com.tencent.mm.plugin.wallet_core.ui;

import org.json.JSONException;
import org.json.JSONObject;
import wq4.wc3;

/* loaded from: classes7.dex */
public class j implements bu0.g2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f170318a;

    public j(k kVar) {
        this.f170318a = kVar;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0073 -> B:28:0x0081). Please report as a decompilation issue!!! */
    @Override // bu0.g2
    public void a(int i16, int i17, String str, bu0.f2 f2Var) throws JSONException {
        JSONObject jSONObject;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayCollection", "onSceneEnd errType = " + i16 + ", errCode = " + i17 + ",errMsg = " + str, null);
        if (i16 != 0 || i17 != 0) {
            f2Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxPay.ContactWidgetWxPayCollection", "scene.getType() = %s", 1769);
            return;
        }
        wc3 wc3Var = ((bu0.r2) f2Var).f17930f;
        if (wc3Var == null) {
            wc3Var = new wc3();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayCollection", "resp : %s", wc3Var.f413286d);
        yt.t2 t2VarDa = ((xt.q) ((yt.v2) bv4.n0.c(yt.v2.class))).da(this.f170318a.f170332e.h1());
        try {
            jSONObject = com.tencent.mm.sdk.platformtools.x8.K0(((vj.o) t2VarDa).field_extInfo) ? new JSONObject() : new JSONObject(((vj.o) t2VarDa).field_extInfo);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxPay.ContactWidgetWxPayCollection", "create Json object from extInfo error. %s.", e16);
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("MMBizMenu", wc3Var.f413286d);
        } catch (JSONException e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxPay.ContactWidgetWxPayCollection", "updateExtInfoAttrs MMBizMenu failed\uff1avalue(%s), exception : %s.", wc3Var.f413286d, e17);
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(wc3Var.f413286d)) {
            rg0.j1.i();
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WX_PAY_REVEIVE_PLUGIN_MENU_STRING_SYNC, wc3Var.f413286d);
        }
        ((vj.o) t2VarDa).field_extInfo = jSONObject.toString();
        ((xt.q) ((yt.v2) bv4.n0.c(yt.v2.class))).ga(t2VarDa);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayCollection", "Update bizInfo attributes successfully.", null);
    }
}
