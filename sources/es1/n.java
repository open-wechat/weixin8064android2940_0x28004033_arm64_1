package es1;

import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class n {

    /* renamed from: a, reason: collision with root package name */
    public final Map f223630a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public String f223631b;

    public final void a(JSONObject jSONObject) throws JSONException {
        int iOptInt = jSONObject.optInt(d4.COL_ID);
        String strOptString = jSONObject.optJSONObject("params").optString("url");
        m2.j("MicroMsg.DevTools.DevtoolsSourcesDealer", "page on rev " + strOptString, null);
        String str = (String) ((HashMap) this.f223630a).get(strOptString);
        if (str != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(d4.COL_ID, iOptInt);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("content", str);
            jSONObject3.put("base64Encoded", true);
            jSONObject2.put("result", jSONObject3);
            this.f223631b = jSONObject2.toString();
        }
    }

    public final void b(JSONObject jSONObject) throws JSONException {
        int iOptInt = jSONObject.optInt(d4.COL_ID);
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        for (String str : ((HashMap) this.f223630a).keySet()) {
            JSONObject jSONObject6 = new JSONObject();
            try {
                jSONObject6.put("url", str);
                String[] strArrSplit = str.split("\\.");
                if (strArrSplit.length > 0) {
                    String str2 = strArrSplit[strArrSplit.length - 1];
                    if ("jpeg".equals(str2) || "jpg".equals(str2)) {
                        jSONObject6.put("mimeType", "image/jpeg");
                    }
                    if ("svg".equals(str2)) {
                        jSONObject6.put("mimeType", "image/svg+xml");
                    }
                }
                jSONObject6.put("type", "Image");
            } catch (JSONException unused) {
            }
            jSONArray.put(jSONObject6);
        }
        jSONObject5.put(d4.COL_ID, "1");
        jSONObject5.put("mimeType", "text/html");
        jSONObject5.put("loaderId", "1");
        jSONObject5.put("secureContextType", "Secure");
        jSONObject5.put("securityOrigin", "");
        jSONObject5.put("url", "");
        jSONObject4.put("frame", jSONObject5);
        jSONObject4.put("resources", jSONArray);
        jSONObject3.put("frameTree", jSONObject4);
        jSONObject2.put(d4.COL_ID, iOptInt);
        jSONObject2.put("result", jSONObject3);
        m2.j("spacex", jSONObject2.toString(), null);
        this.f223631b = jSONObject2.toString();
    }

    public m c(String str) throws JSONException {
        JSONObject jSONObject;
        String strOptString;
        boolean zEquals;
        m mVar;
        try {
            jSONObject = new JSONObject(str);
            strOptString = jSONObject.optString(oa.b.METHOD);
            zEquals = "Page.getResourceTree".equals(strOptString);
            mVar = m.DEAL_CLIENT_FRAMEWORK;
        } catch (JSONException unused) {
        }
        if (zEquals) {
            b(jSONObject);
            return mVar;
        }
        if ("Page.enable".equals(strOptString)) {
            int iOptInt = jSONObject.optInt(d4.COL_ID);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(d4.COL_ID, iOptInt);
            jSONObject2.put("result", new JSONObject());
            this.f223631b = jSONObject2.toString();
            return mVar;
        }
        if ("Page.getResourceContent".equals(strOptString)) {
            a(jSONObject);
            return mVar;
        }
        boolean zStartsWith = strOptString.startsWith("CSS");
        m mVar2 = m.DEAL_FRONT;
        if (zStartsWith || strOptString.startsWith("DOM") || strOptString.startsWith("Exparser")) {
            return mVar2;
        }
        boolean zStartsWith2 = strOptString.startsWith("Target");
        m mVar3 = m.DEAL_CLIENT_BIZ;
        if (zStartsWith2 || strOptString.startsWith("Overlay") || strOptString.startsWith("Emulation") || strOptString.startsWith("Page") || "Runtime.runIfWaitingForDebugger".equals(strOptString) || strOptString.startsWith("WeChat")) {
            return mVar3;
        }
        return m.DEAL_V8;
    }
}
