package com.tencent.mm.app;

import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final /* synthetic */ class f3$$b implements b {
    @Override // com.tencent.mm.app.a
    public final void a(Object obj, Object obj2, String str) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj2;
        String str2 = (String) ((c3) obj).c(true);
        if (str2 == null) {
            return;
        }
        String[] strArrSplit = str2.split("\n");
        try {
            ArrayList arrayList = new ArrayList(strArrSplit.length);
            for (String str3 : strArrSplit) {
                if (str3.startsWith("\t")) {
                    arrayList.add(str3.substring(1));
                } else {
                    arrayList.add(str3);
                }
            }
            jSONObject.put("contents", JSONObject.wrap(arrayList));
        } catch (JSONException unused) {
        }
    }
}
