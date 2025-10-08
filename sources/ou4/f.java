package ou4;

import com.google.android.gms.dynamite.ProviderConstants;
import gl.d4;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class f extends a {

    /* renamed from: b, reason: collision with root package name */
    public double f322560b;

    /* renamed from: a, reason: collision with root package name */
    public String f322559a = "";

    /* renamed from: c, reason: collision with root package name */
    public String f322561c = "Sticker2D";

    /* renamed from: d, reason: collision with root package name */
    public String f322562d = "";

    /* renamed from: e, reason: collision with root package name */
    public k f322563e = new k();

    /* renamed from: f, reason: collision with root package name */
    public HashMap f322564f = new HashMap();

    @Override // ou4.a
    public a a(JSONObject jsonObj) throws JSONException {
        o.g(jsonObj, "jsonObj");
        String strOptString = jsonObj.optString(d4.COL_ID, "");
        o.f(strOptString, "optString(...)");
        this.f322559a = strOptString;
        this.f322560b = jsonObj.optDouble(ProviderConstants.API_COLNAME_FEATURE_VERSION, this.f322560b);
        String strOptString2 = jsonObj.optString("type", this.f322561c);
        o.f(strOptString2, "optString(...)");
        this.f322561c = strOptString2;
        JSONObject jSONObjectOptJSONObject = jsonObj.optJSONObject("params");
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONArray("elements") : null;
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i16 = 0; i16 < length; i16++) {
                String string = jSONArrayOptJSONArray.getString(i16);
                JSONObject jSONObject = jSONObjectOptJSONObject.getJSONObject(string);
                e eVar = new e();
                o.d(string);
                o.d(jSONObject);
                eVar.a(jSONObject);
                this.f322564f.put(string, eVar);
            }
        }
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0089  */
    @Override // ou4.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.json.JSONObject b() throws org.json.JSONException {
        /*
            r6 = this;
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            java.lang.String r1 = "id"
            java.lang.String r2 = r6.f322559a
            r0.put(r1, r2)
            java.lang.String r1 = "version"
            double r2 = r6.f322560b
            r0.put(r1, r2)
            java.lang.String r1 = "type"
            java.lang.String r2 = r6.f322561c
            r0.put(r1, r2)
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            org.json.JSONArray r2 = new org.json.JSONArray
            r2.<init>()
            java.util.HashMap r3 = r6.f322564f
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L30:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L57
            java.lang.Object r4 = r3.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getKey()
            r2.put(r5)
            java.lang.Object r5 = r4.getValue()
            ou4.e r5 = (ou4.e) r5
            org.json.JSONObject r5 = r5.b()
            java.lang.Object r4 = r4.getKey()
            java.lang.String r4 = (java.lang.String) r4
            r1.put(r4, r5)
            goto L30
        L57:
            java.lang.String r3 = "elements"
            r1.put(r3, r2)
            ou4.k r2 = r6.f322563e
            double[] r3 = r2.f322579a
            int r3 = r3.length
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L67
            r3 = r4
            goto L68
        L67:
            r3 = r5
        L68:
            if (r3 == 0) goto L89
            double[] r3 = r2.f322580b
            int r3 = r3.length
            if (r3 != 0) goto L71
            r3 = r4
            goto L72
        L71:
            r3 = r5
        L72:
            if (r3 == 0) goto L89
            double[] r3 = r2.f322581c
            int r3 = r3.length
            if (r3 != 0) goto L7b
            r3 = r4
            goto L7c
        L7b:
            r3 = r5
        L7c:
            if (r3 == 0) goto L89
            double[] r3 = r2.f322582d
            int r3 = r3.length
            if (r3 != 0) goto L85
            r3 = r4
            goto L86
        L85:
            r3 = r5
        L86:
            if (r3 == 0) goto L89
            goto L8a
        L89:
            r4 = r5
        L8a:
            if (r4 != 0) goto L96
            org.json.JSONObject r2 = r2.b()
            java.lang.String r3 = "template_trans_set"
            r1.put(r3, r2)
        L96:
            java.lang.String r2 = "params"
            r0.put(r2, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ou4.f.b():org.json.JSONObject");
    }
}
