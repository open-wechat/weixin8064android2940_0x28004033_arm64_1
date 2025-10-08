package qe4;

import org.json.JSONObject;

/* loaded from: classes10.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public int f336355a;

    /* renamed from: b, reason: collision with root package name */
    public String f336356b;

    /* renamed from: c, reason: collision with root package name */
    public String f336357c;

    /* renamed from: d, reason: collision with root package name */
    public String f336358d;

    /* renamed from: e, reason: collision with root package name */
    public String f336359e;

    public static d a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        int iOptInt = jSONObject.optInt("notify_flag", 0);
        String strOptString = jSONObject.optString("notify_wording", "");
        String strOptString2 = jSONObject.optString("left_button_wording", "");
        String strOptString3 = jSONObject.optString("right_button_wording", "");
        String strOptString4 = jSONObject.optString("confirm_button_wording", "");
        if (iOptInt == 0) {
            return null;
        }
        d dVar = new d();
        dVar.f336355a = iOptInt;
        dVar.f336356b = strOptString;
        dVar.f336357c = strOptString2;
        dVar.f336358d = strOptString3;
        dVar.f336359e = strOptString4;
        return dVar;
    }
}
