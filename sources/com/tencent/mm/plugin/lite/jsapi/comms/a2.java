package com.tencent.mm.plugin.lite.jsapi.comms;

import com.tencent.mm.autogen.events.DealQBarStrEvent;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class a2 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) {
        new DealQBarStrEvent();
        String strOptString = jSONObject.optString("codeString");
        int iOptInt = jSONObject.optInt("codeType");
        ((v80.q2) ((w80.n2) bv4.n0.c(w80.n2.class))).getClass();
        new com.tencent.mm.plugin.scanner.x().a(iOptInt, new w80.x1(strOptString)).b(new z1(this));
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
