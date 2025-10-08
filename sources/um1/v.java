package um1;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* loaded from: classes9.dex */
public abstract class v {
    /* JADX WARN: Removed duplicated region for block: B:32:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.ArrayList a(java.lang.String r9, int r10) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r9)
            java.lang.String r1 = "MicroMsg.CardListItemParser"
            r2 = 0
            if (r0 == 0) goto L10
            java.lang.String r9 = "parseCardListItemArray jsonContent is null"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r9, r2)
            return r2
        L10:
            r0 = 8
            r3 = 0
            r4 = 26
            if (r10 == r0) goto L28
            if (r10 != 0) goto L1a
            goto L28
        L1a:
            if (r10 != r4) goto L22
            org.json.JSONArray r0 = new org.json.JSONArray     // Catch: org.json.JSONException -> L99
            r0.<init>(r9)     // Catch: org.json.JSONException -> L99
            goto L33
        L22:
            org.json.JSONArray r0 = new org.json.JSONArray     // Catch: org.json.JSONException -> L99
            r0.<init>(r9)     // Catch: org.json.JSONException -> L99
            goto L33
        L28:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: org.json.JSONException -> L99
            r0.<init>(r9)     // Catch: org.json.JSONException -> L99
            java.lang.String r9 = "card_list"
            org.json.JSONArray r0 = r0.optJSONArray(r9)     // Catch: org.json.JSONException -> L99
        L33:
            if (r0 == 0) goto L92
            int r9 = r0.length()     // Catch: org.json.JSONException -> L99
            if (r9 != 0) goto L3c
            goto L92
        L3c:
            java.util.ArrayList r9 = new java.util.ArrayList     // Catch: org.json.JSONException -> L99
            r9.<init>()     // Catch: org.json.JSONException -> L99
            r5 = r3
        L42:
            int r6 = r0.length()     // Catch: org.json.JSONException -> L99
            if (r5 >= r6) goto L91
            org.json.JSONObject r6 = r0.optJSONObject(r5)     // Catch: org.json.JSONException -> L99
            if (r6 != 0) goto L6c
            if (r10 != r4) goto L8e
            java.lang.Object r6 = r0.opt(r5)     // Catch: org.json.JSONException -> L99
            boolean r6 = r6 instanceof java.lang.String     // Catch: org.json.JSONException -> L99
            if (r6 == 0) goto L8e
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: org.json.JSONException -> L62
            java.lang.String r7 = r0.optString(r5)     // Catch: org.json.JSONException -> L62
            r6.<init>(r7)     // Catch: org.json.JSONException -> L62
            goto L6c
        L62:
            r6 = move-exception
            java.lang.String r7 = "protect itemJSON for AppBrand"
            java.lang.Object[] r8 = new java.lang.Object[r3]     // Catch: org.json.JSONException -> L99
            com.tencent.mm.sdk.platformtools.m2.n(r1, r6, r7, r8)     // Catch: org.json.JSONException -> L99
            goto L8e
        L6c:
            wq4.pr r7 = new wq4.pr     // Catch: org.json.JSONException -> L99
            r7.<init>()     // Catch: org.json.JSONException -> L99
            if (r10 != r4) goto L76
            java.lang.String r8 = "cardId"
            goto L78
        L76:
            java.lang.String r8 = "card_id"
        L78:
            java.lang.String r8 = r6.optString(r8)     // Catch: org.json.JSONException -> L99
            r7.f407578d = r8     // Catch: org.json.JSONException -> L99
            if (r10 != r4) goto L83
            java.lang.String r8 = "cardExt"
            goto L85
        L83:
            java.lang.String r8 = "card_ext"
        L85:
            java.lang.String r6 = r6.optString(r8)     // Catch: org.json.JSONException -> L99
            r7.f407579e = r6     // Catch: org.json.JSONException -> L99
            r9.add(r7)     // Catch: org.json.JSONException -> L99
        L8e:
            int r5 = r5 + 1
            goto L42
        L91:
            return r9
        L92:
            java.lang.String r9 = "parseCardListItemArray cardItemListJson is null"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r9, r2)     // Catch: org.json.JSONException -> L99
            return r2
        L99:
            r9 = move-exception
            java.lang.String r10 = ""
            java.lang.Object[] r0 = new java.lang.Object[r3]
            com.tencent.mm.sdk.platformtools.m2.n(r1, r9, r10, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: um1.v.a(java.lang.String, int):java.util.ArrayList");
    }

    public static String b(LinkedList linkedList, boolean z16, int i16) throws JSONException {
        if (linkedList == null || linkedList.size() == 0) {
            m2.e("MicroMsg.CardListItemParser", "parseCardListItemToJson list == null || list.size() == 0", null);
            return "";
        }
        m2.j("MicroMsg.CardListItemParser", "parseCardListItemToJson is_succ:" + z16 + " scene:" + i16, null);
        JSONStringer jSONStringer = new JSONStringer();
        if (i16 == 8) {
            try {
                jSONStringer.object();
                jSONStringer.key("card_list");
            } catch (Exception e16) {
                m2.n("MicroMsg.CardListItemParser", e16, "", new Object[0]);
                return "";
            }
        }
        jSONStringer.array();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            gm1.g gVar = (gm1.g) it.next();
            jSONStringer.object();
            jSONStringer.key(i16 == 26 ? "cardId" : "card_id");
            jSONStringer.value(gVar.f407578d);
            jSONStringer.key(i16 == 26 ? "cardExt" : "card_ext");
            String str = gVar.f407579e;
            if (str == null) {
                str = "";
            }
            jSONStringer.value(str);
            jSONStringer.key(i16 == 26 ? "isSuccess" : "is_succ");
            if (z16) {
                jSONStringer.value(i16 == 26 ? Boolean.TRUE : 1);
            } else {
                jSONStringer.value(i16 == 26 ? Boolean.FALSE : 0);
            }
            jSONStringer.key("code");
            String str2 = gVar.f254414f;
            if (str2 == null) {
                str2 = "";
            }
            jSONStringer.value(str2);
            jSONStringer.endObject();
        }
        jSONStringer.endArray();
        if (i16 == 8) {
            jSONStringer.endObject();
        }
        return jSONStringer.toString();
    }

    public static String c(String str, int i16) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            m2.e("MicroMsg.CardListItemParser", "parseCardListItemArray jsonContent is null", null);
            return null;
        }
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("card_list");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                JSONStringer jSONStringer = new JSONStringer();
                jSONStringer.array();
                for (int i17 = 0; i17 < jSONArrayOptJSONArray.length(); i17++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i17);
                    jSONStringer.object();
                    jSONStringer.key(i16 == 26 ? "cardId" : "card_id");
                    jSONStringer.value(jSONObjectOptJSONObject.optString("card_id"));
                    jSONStringer.key(i16 == 26 ? "cardExt" : "card_ext");
                    jSONStringer.value(jSONObjectOptJSONObject.optString("card_ext"));
                    String str2 = "isSuccess";
                    jSONStringer.key(i16 == 26 ? "isSuccess" : "is_succ");
                    if (i16 != 26) {
                        jSONStringer.value(jSONObjectOptJSONObject.optInt("is_succ"));
                    } else if (jSONObjectOptJSONObject.optInt("is_succ") == 1) {
                        jSONStringer.value(true);
                    } else {
                        jSONStringer.value(false);
                    }
                    jSONStringer.key("code");
                    if (TextUtils.isEmpty(jSONObjectOptJSONObject.optString("encrypt_code"))) {
                        jSONStringer.value(jSONObjectOptJSONObject.optString("code"));
                    } else {
                        jSONStringer.value(jSONObjectOptJSONObject.optString("encrypt_code"));
                    }
                    jSONStringer.endObject();
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append("parseJsonToArray item");
                    sb6.append(i17);
                    sb6.append("  is_succ:");
                    if (i16 != 26) {
                        str2 = "is_succ";
                    }
                    sb6.append(jSONObjectOptJSONObject.optInt(str2));
                    m2.j("MicroMsg.CardListItemParser", sb6.toString(), null);
                }
                jSONStringer.endArray();
                return jSONStringer.toString();
            }
            m2.e("MicroMsg.CardListItemParser", "parseCardListItemArray cardItemListJson is null", null);
            return null;
        } catch (JSONException e16) {
            m2.n("MicroMsg.CardListItemParser", e16, "", new Object[0]);
            return "";
        }
    }
}
