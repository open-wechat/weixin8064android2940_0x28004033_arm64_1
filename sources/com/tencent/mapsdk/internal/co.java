package com.tencent.mapsdk.internal;

import android.text.TextUtils;
import com.tencent.map.tools.json.JsonUtils;
import org.json.JSONObject;

/* loaded from: classes11.dex */
final class co extends ci {

    /* renamed from: f, reason: collision with root package name */
    static final String f30581f = "name";

    /* renamed from: g, reason: collision with root package name */
    static final String f30582g = "host";

    /* renamed from: h, reason: collision with root package name */
    static final String f30583h = "host_test";

    /* renamed from: i, reason: collision with root package name */
    static final String f30584i = "https";

    /* renamed from: j, reason: collision with root package name */
    static final String f30585j = "status";

    private void b(JSONObject jSONObject) {
        cq cqVar = (cq) JsonUtils.parseToModel(jSONObject, cq.class, new Object[0]);
        cs csVar = this.f30570b;
        csVar.f30596a = cqVar.f30594a;
        csVar.f30597b = cqVar.f30595b;
    }

    public final void a(JSONObject jSONObject) {
        dn dnVar;
        if (jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString("name", null);
        if (TextUtils.isEmpty(strOptString) || (dnVar = (dn) b(strOptString)) == null) {
            return;
        }
        int iOptInt = jSONObject.optInt("status", 1);
        String strOptString2 = jSONObject.optString(f30582g, null);
        String strOptString3 = jSONObject.optString(f30583h, null);
        boolean zOptBoolean = jSONObject.optBoolean(f30584i, true);
        dnVar.f30641c = iOptInt != 0;
        dnVar.f30640b = zOptBoolean;
        if (!TextUtils.isEmpty(strOptString2)) {
            dnVar.f30660d = strOptString2;
        }
        if (!TextUtils.isEmpty(strOptString3)) {
            dnVar.f30661e = strOptString3;
        }
        dnVar.f30639a = iOptInt == 2;
    }
}
