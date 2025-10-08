package um1;

/* loaded from: classes11.dex */
public abstract class x {
    /* JADX WARN: Removed duplicated region for block: B:25:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.LinkedList a(java.lang.String r8, int r9, java.lang.String r10) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            java.lang.String r1 = "MicroMsg.CardTpInfoItemParser"
            r2 = 0
            if (r0 == 0) goto Lf
            java.lang.String r8 = "parseCardTpInfoItemArray jsonContent is null"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r8, r2)
            return r2
        Lf:
            r0 = 0
            org.json.JSONArray r3 = new org.json.JSONArray     // Catch: org.json.JSONException -> L87
            r3.<init>(r8)     // Catch: org.json.JSONException -> L87
            int r8 = r3.length()     // Catch: org.json.JSONException -> L87
            if (r8 != 0) goto L21
            java.lang.String r8 = "parseCardTpInfoItemArray cardItemListJson is null"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r8, r2)     // Catch: org.json.JSONException -> L87
            return r2
        L21:
            java.util.LinkedList r8 = new java.util.LinkedList     // Catch: org.json.JSONException -> L87
            r8.<init>()     // Catch: org.json.JSONException -> L87
            r4 = r0
        L27:
            int r5 = r3.length()     // Catch: org.json.JSONException -> L87
            if (r4 >= r5) goto L86
            org.json.JSONObject r5 = r3.optJSONObject(r4)     // Catch: org.json.JSONException -> L87
            r6 = 26
            if (r5 != 0) goto L53
            if (r9 != r6) goto L83
            java.lang.Object r5 = r3.opt(r4)     // Catch: org.json.JSONException -> L87
            boolean r5 = r5 instanceof java.lang.String     // Catch: org.json.JSONException -> L87
            if (r5 == 0) goto L83
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: org.json.JSONException -> L49
            java.lang.String r7 = r3.optString(r4)     // Catch: org.json.JSONException -> L49
            r5.<init>(r7)     // Catch: org.json.JSONException -> L49
            goto L53
        L49:
            r5 = move-exception
            java.lang.String r6 = "protect itemJSON for AppBrand"
            java.lang.Object[] r7 = new java.lang.Object[r0]     // Catch: org.json.JSONException -> L87
            com.tencent.mm.sdk.platformtools.m2.n(r1, r5, r6, r7)     // Catch: org.json.JSONException -> L87
            goto L83
        L53:
            wq4.es r7 = new wq4.es     // Catch: org.json.JSONException -> L87
            r7.<init>()     // Catch: org.json.JSONException -> L87
            if (r9 != r6) goto L5d
            java.lang.String r6 = "cardId"
            goto L5f
        L5d:
            java.lang.String r6 = "card_id"
        L5f:
            java.lang.String r6 = r5.optString(r6)     // Catch: org.json.JSONException -> L87
            r7.f398452d = r6     // Catch: org.json.JSONException -> L87
            java.lang.String r6 = "code"
            java.lang.String r6 = r5.optString(r6)     // Catch: org.json.JSONException -> L87
            r7.f398453e = r6     // Catch: org.json.JSONException -> L87
            java.lang.String r6 = "openCardParams"
            java.lang.String r6 = r5.optString(r6)     // Catch: org.json.JSONException -> L87
            r7.f398454f = r6     // Catch: org.json.JSONException -> L87
            r7.f398455g = r10     // Catch: org.json.JSONException -> L87
            java.lang.String r6 = "userCardId"
            java.lang.String r5 = r5.optString(r6)     // Catch: org.json.JSONException -> L87
            r7.f398456h = r5     // Catch: org.json.JSONException -> L87
            r8.add(r7)     // Catch: org.json.JSONException -> L87
        L83:
            int r4 = r4 + 1
            goto L27
        L86:
            return r8
        L87:
            r8 = move-exception
            java.lang.String r9 = ""
            java.lang.Object[] r10 = new java.lang.Object[r0]
            com.tencent.mm.sdk.platformtools.m2.n(r1, r8, r9, r10)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: um1.x.a(java.lang.String, int, java.lang.String):java.util.LinkedList");
    }
}
