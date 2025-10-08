package ta1;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class d {
    public d(kotlin.jvm.internal.i iVar) {
    }

    public final e a(String jsonStr) throws JSONException {
        o.g(jsonStr, "jsonStr");
        try {
            JSONObject jSONObject = new JSONObject(jsonStr);
            String string = jSONObject.getString("mimeType");
            String string2 = jSONObject.getString("materialPath");
            String strOptString = jSONObject.optString("materialName", "");
            int iOptInt = jSONObject.optInt("materialSize", 0);
            o.d(string);
            o.d(string2);
            o.d(strOptString);
            return new e(string, string2, strOptString, iOptInt);
        } catch (Exception e16) {
            m2.s("MicroMsg.AppBrand.AppBrandOpenMaterialNativeExtraData", "fromJsonString fail since " + e16, null);
            return null;
        }
    }
}
