package com.tencent.mm.plugin.lite.api;

import com.tencent.mm.ipcinvoker.r;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    public qc.c f134944a;

    /* renamed from: b, reason: collision with root package name */
    public r f134945b = null;

    public void a(String str) throws JSONException {
        qc.c cVar = this.f134944a;
        if (cVar != null) {
            cVar.c(str, null, false);
            return;
        }
        IPCCallbackData iPCCallbackData = new IPCCallbackData();
        iPCCallbackData.f134913d = false;
        iPCCallbackData.f134914e = false;
        iPCCallbackData.f134915f = str;
        this.f134945b.a(iPCCallbackData);
    }

    public void b() throws JSONException {
        d(new JSONObject(), false);
    }

    public void c(Map map) throws JSONException {
        d(new JSONObject(map), false);
    }

    public void d(JSONObject jSONObject, boolean z16) throws JSONException {
        qc.c cVar = this.f134944a;
        if (cVar != null) {
            cVar.f(jSONObject, z16);
            return;
        }
        IPCCallbackData iPCCallbackData = new IPCCallbackData();
        iPCCallbackData.f134913d = true;
        iPCCallbackData.f134914e = z16;
        if (jSONObject != null) {
            iPCCallbackData.f134916g = jSONObject.toString();
        }
        this.f134945b.a(iPCCallbackData);
    }
}
