package kc;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class m implements i40.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.p f288303a;

    public m(di5.p pVar) {
        this.f288303a = pVar;
    }

    @Override // i40.x
    public final void onActivityResult(int i16, int i17, Intent intent) throws JSONException {
        di5.p pVar = this.f288303a;
        try {
            JSONObject jSONObjectG = d.f288290a.g(intent, i17);
            if (jSONObjectG.getBoolean(oa.b.SUCCESS)) {
                JSONObject jSONObject = new JSONObject(jSONObjectG.getJSONObject("result").getString("card"));
                JSONObject jSONObject2 = new JSONObject();
                try {
                } catch (Exception e16) {
                    m2.m("safeGetString", "", e16);
                }
                String string = jSONObject.has("bank_logo_url") ? jSONObject.getString("bank_logo_url") : null;
                jSONObject2.put("bankLogoUrl", string);
                try {
                } catch (Exception e17) {
                    m2.m("safeGetString", "", e17);
                }
                String string2 = jSONObject.has("bank_name") ? jSONObject.getString("bank_name") : null;
                jSONObject2.put("bankName", string2);
                try {
                } catch (Exception e18) {
                    m2.m("safeGetString", "", e18);
                }
                String string3 = jSONObject.has("bank_type") ? jSONObject.getString("bank_type") : null;
                jSONObject2.put("bankType", string3);
                try {
                } catch (Exception e19) {
                    m2.m("safeGetString", "", e19);
                }
                String string4 = jSONObject.has("bankacc_type_name") ? jSONObject.getString("bankacc_type_name") : null;
                jSONObject2.put("bankaccTypeName", string4);
                try {
                } catch (Exception e26) {
                    m2.m("safeGetString", "", e26);
                }
                String string5 = jSONObject.has("bind_serial") ? jSONObject.getString("bind_serial") : null;
                jSONObject2.put("bindSerial", string5);
                try {
                } catch (Exception e27) {
                    m2.m("safeGetString", "", e27);
                }
                String string6 = jSONObject.has("bind_tail") ? jSONObject.getString("bind_tail") : null;
                jSONObject2.put("bindTail", string6);
                jSONObjectG.put("card", jSONObject2);
            }
            pVar.invoke(jSONObjectG, Boolean.FALSE);
        } catch (JSONException unused) {
            pVar.invoke(c.f(d.f288290a, null, null, 3, null), Boolean.FALSE);
        }
    }
}
