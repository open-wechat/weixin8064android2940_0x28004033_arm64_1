package lb1;

import com.tencent.mm.plugin.appbrand.phonenumber.PhoneItem;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.fr3;
import wq4.js3;
import wq4.o6;
import wq4.vi5;

/* loaded from: classes8.dex */
public final class k implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.r f297196a;

    public k(di5.r rVar) {
        this.f297196a = rVar;
    }

    @Override // a65.a
    public Object call(Object obj) throws JSONException {
        js3 js3Var = (js3) obj;
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.FULL.CgiPhoneNumber", "getPhoneNumber success", null);
        fr3 fr3Var = js3Var.f402659d;
        int i16 = fr3Var.f399330d;
        String str = fr3Var.f399331e;
        di5.r rVar = this.f297196a;
        if (i16 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("Luggage.FULL.CgiPhoneNumber", "jsErrcode:" + i16 + ", jsErrmsg:" + str, null);
            if (rVar != null) {
                Boolean bool = Boolean.FALSE;
                if (str == null) {
                    str = "";
                }
                rVar.E(bool, str, null, null);
            }
        } else {
            JSONObject jSONObject = new JSONObject(js3Var.f402660e.i());
            ArrayList arrayList = new ArrayList();
            m0 m0Var = PhoneItem.f82301q;
            String strOptString = jSONObject.optString("wx_phone");
            kotlin.jvm.internal.o.f(strOptString, "optString(...)");
            PhoneItem phoneItemA = m0Var.a(strOptString);
            if (phoneItemA != null) {
                phoneItemA.f82309n = true;
                arrayList.add(phoneItemA);
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("custom_phone_list");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                int length = jSONArrayOptJSONArray.length();
                for (int i17 = 0; i17 < length; i17++) {
                    String string = jSONArrayOptJSONArray.getString(i17);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                    PhoneItem phoneItemA2 = m0Var.a(string);
                    if (phoneItemA2 != null) {
                        arrayList.add(phoneItemA2);
                    }
                }
            }
            if (rVar != null) {
                Boolean bool2 = Boolean.TRUE;
                vi5 vi5Var = js3Var.f402661f;
                o6 o6Var = js3Var.f402670r;
                String str2 = js3Var.f402668p;
                if (str2 == null) {
                    str2 = "";
                }
                rVar.E(bool2, "", arrayList, new y31.i(vi5Var, o6Var, str2, js3Var.f402671s));
            }
        }
        return oh5.f0.f319900a;
    }
}
