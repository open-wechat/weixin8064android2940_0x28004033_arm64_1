package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class c0 implements i40.a0 {

    /* renamed from: a */
    public final /* synthetic */ int f175907a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f175908b;

    public c0(int i16, com.tencent.mm.ipcinvoker.r rVar) {
        this.f175907a = i16;
        this.f175908b = rVar;
    }

    @Override // i40.a0
    public void onStoreSendResult(String str, int i16, String str2, Object obj) throws JSONException {
        if (i16 == this.f175907a) {
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Kd(this);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("err_msg", "dispatchLiteAppAction:ok");
            if (str2 == null) {
                str2 = "type";
            }
            jSONObject.put("type", str2);
            jSONObject.put("result", obj);
            com.tencent.mm.ipcinvoker.r rVar = this.f175908b;
            if (rVar != null) {
                rVar.a(jSONObject.toString());
            }
        }
    }

    @Override // i40.a0
    public void onStoreSetData(String str, Map map) {
    }
}
