package com.tencent.mm.plugin.lite.api;

import com.tencent.mm.ipcinvoker.r;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class n implements r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f134943d;

    public n(p pVar) {
        this.f134943d = pVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) throws JSONException {
        IPCCallbackData iPCCallbackData = (IPCCallbackData) obj;
        boolean z16 = iPCCallbackData.f134913d;
        JSONObject jSONObject = null;
        p pVar = this.f134943d;
        if (!z16) {
            pVar.f134946e.c(iPCCallbackData.f134915f, null, iPCCallbackData.f134914e);
            return;
        }
        qc.c cVar = pVar.f134946e;
        if (iPCCallbackData.f134916g != null) {
            try {
                jSONObject = new JSONObject(iPCCallbackData.f134916g);
            } catch (JSONException unused) {
            }
        }
        cVar.f(jSONObject, iPCCallbackData.f134914e);
    }
}
