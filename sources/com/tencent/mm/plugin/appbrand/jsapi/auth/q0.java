package com.tencent.mm.plugin.appbrand.jsapi.auth;

import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class q0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 874;
    public static final String NAME = "adOperateWXData";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) lVar;
        B(yVar, jSONObject, i16, yVar.getF139120e());
    }

    public final String C(com.tencent.mm.plugin.appbrand.y yVar) {
        String strQ8 = ((q90.g) ((r90.q3) bv4.n0.c(r90.q3.class))).q8();
        ((q90.g) ((r90.q3) bv4.n0.c(r90.q3.class))).fa();
        String strDa = ((q90.g) ((r90.q3) bv4.n0.c(r90.q3.class))).da();
        String str = ((ia1.a) yVar.b(ia1.a.class)).B;
        HashMap map = new HashMap();
        map.put("oaid", strQ8);
        map.put("imei", "");
        map.put("devIdInfo", strDa);
        map.put("ua", str);
        return new JSONObject(map).toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0057  */
    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void B(com.tencent.mm.plugin.appbrand.y r11, org.json.JSONObject r12, int r13, com.tencent.mm.plugin.appbrand.jsruntime.c0 r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 310
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.auth.q0.B(com.tencent.mm.plugin.appbrand.y, org.json.JSONObject, int, com.tencent.mm.plugin.appbrand.jsruntime.c0):void");
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.j0
    public boolean m() {
        return true;
    }
}
