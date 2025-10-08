package jc;

import gl.d4;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;

/* loaded from: classes10.dex */
public final class e implements bq2.a {

    /* renamed from: a */
    public final /* synthetic */ JSONObject f279057a;

    /* renamed from: b */
    public final /* synthetic */ a f279058b;

    public e(JSONObject jSONObject, a aVar) {
        this.f279057a = jSONObject;
        this.f279058b = aVar;
    }

    @Override // bq2.a
    public void onAuthCancel() throws JSONException {
        b bVar = b.f279053g;
        JSONObject jSONObject = this.f279057a;
        jSONObject.put("operationStatus", bVar);
        this.f279058b.onCall(jSONObject);
    }

    @Override // bq2.a
    public void onAuthFail(int i16) throws JSONException {
        b bVar = b.f279051e;
        JSONObject jSONObject = this.f279057a;
        jSONObject.put("operationStatus", bVar);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("errCode", i16);
        jSONObject.put("authInfo", jSONObject2);
        this.f279058b.onCall(jSONObject);
    }

    @Override // bq2.a
    public void onAuthSuccess(int i16, int i17) throws JSONException {
        b bVar = b.f279050d;
        JSONObject jSONObject = this.f279057a;
        jSONObject.put("operationStatus", bVar);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(d4.COL_ID, i16);
        jSONObject2.put("verifyCount", i17);
        jSONObject.put("authInfo", jSONObject2);
        String strX9 = ((fq2.a) j1.s(fq2.a.class)).x9();
        if (strX9 == null) {
            strX9 = "";
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("use_touch", true);
        jSONObject3.put("encrypted_pay_info", "");
        jSONObject3.put("encrypted_rsa_sign", "");
        jSONObject3.put("soter_req", strX9);
        jSONObject.put("authenTouchPayInfo", jSONObject3);
        this.f279058b.onCall(jSONObject);
    }
}
