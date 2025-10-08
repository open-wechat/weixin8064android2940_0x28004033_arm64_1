package jc;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import pb0.a3;

/* loaded from: classes10.dex */
public final class f implements dq2.d {

    /* renamed from: a */
    public final /* synthetic */ JSONObject f279059a;

    /* renamed from: b */
    public final /* synthetic */ a f279060b;

    public f(JSONObject jSONObject, a aVar) {
        this.f279059a = jSONObject;
        this.f279060b = aVar;
    }

    @Override // dq2.d
    public void onFail(dq2.e eVar) throws JSONException {
        o.d(eVar);
        dq2.c cVar = eVar.f215473c;
        JSONObject jSONObject = new JSONObject();
        b bVar = b.f279051e;
        JSONObject jSONObject2 = this.f279059a;
        jSONObject2.put("operationStatus", bVar);
        jSONObject.put("errCode", cVar.f215465a);
        jSONObject.put("errMsg", (Object) null);
        jSONObject2.put("authInfo", jSONObject);
        this.f279060b.onCall(jSONObject2);
    }

    @Override // dq2.d
    public void onRetry(dq2.e eVar) throws JSONException {
        o.d(eVar);
        dq2.c cVar = eVar.f215473c;
        JSONObject jSONObject = new JSONObject();
        b bVar = b.f279052f;
        JSONObject jSONObject2 = this.f279059a;
        jSONObject2.put("operationStatus", bVar);
        jSONObject.put("errCode", cVar.f215465a);
        jSONObject.put("errMsg", (Object) null);
        jSONObject2.put("authInfo", jSONObject);
        this.f279060b.onCall(jSONObject2);
    }

    @Override // dq2.d
    public void onSuccess(dq2.e eVar) throws JSONException {
        JSONObject jSONObject = this.f279059a;
        o.d(eVar);
        m2.j("MicroMsg.WXPLiteAppBiometricService", "LiteApp FingerPrint success!, encrypted_pay_info: %s, retry count: %d", eVar.f215473c.f215467c, Integer.valueOf(eVar.f215472b));
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("json", eVar.f215473c.f215469e);
            jSONObject2.put("signature", eVar.f215473c.f215470f);
            jSONObject2.put("soter_type", ((a3) n0.c(a3.class)).Ma().G());
            jSONObject.put("operationStatus", b.f279050d);
            jSONObject.put("authInfo", jSONObject2);
            jSONObject.put("encrypted_pay_info", eVar.f215473c.f215467c);
            jSONObject.put("encrypted_rsa_sign", eVar.f215473c.f215468d);
            jSONObject.put("fp_identify_num", eVar.f215472b);
            jSONObject.put("use_touch", true);
            this.f279060b.onCall(jSONObject);
        } catch (JSONException e16) {
            m2.n("MicroMsg.WXPLiteAppBiometricService", e16, "json exception while construct json for soter_req. message: %s", e16.getMessage());
        }
    }
}
