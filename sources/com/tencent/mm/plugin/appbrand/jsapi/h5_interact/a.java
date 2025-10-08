package com.tencent.mm.plugin.appbrand.jsapi.h5_interact;

import com.tencent.mm.plugin.appbrand.ipc.i0;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.l;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class a implements i0 {
    @Override // com.tencent.mm.plugin.appbrand.ipc.i0
    public void a(Object obj) throws JSONException {
        k6 k6VarB;
        if (obj instanceof SendDataToMiniProgramFromH5Event) {
            SendDataToMiniProgramFromH5Event sendDataToMiniProgramFromH5Event = (SendDataToMiniProgramFromH5Event) obj;
            String str = sendDataToMiniProgramFromH5Event.f76494d;
            String str2 = sendDataToMiniProgramFromH5Event.f76495e;
            int i16 = sendDataToMiniProgramFromH5Event.f76496f;
            if (x8.K0(str) || (k6VarB = l.b(str)) == null || !k6VarB.o0()) {
                return;
            }
            try {
                JSONObject jSONObjectPut = new JSONObject().put("data", str2).put("webviewId", String.valueOf(i16));
                c cVar = new c();
                cVar.u((c0) k6VarB.f70473p);
                cVar.f76779f = jSONObjectPut.toString();
                cVar.m();
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrand.EventOnH5Data", "dispatch ex = %s", e16);
            }
        }
    }
}
