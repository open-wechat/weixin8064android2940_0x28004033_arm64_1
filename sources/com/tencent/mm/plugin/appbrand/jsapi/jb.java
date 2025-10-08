package com.tencent.mm.plugin.appbrand.jsapi;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class jb extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f76550d;

    /* renamed from: e */
    public final /* synthetic */ int f76551e;

    /* renamed from: f */
    public final /* synthetic */ kb f76552f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jb(com.tencent.mm.plugin.appbrand.service.c0 c0Var, int i16, kb kbVar) {
        super(3);
        this.f76550d = c0Var;
        this.f76551e = i16;
        this.f76552f = kbVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws JSONException {
        e64.w wVar;
        int iIntValue = ((Number) obj).intValue();
        e64.r0 r0Var = (e64.r0) obj3;
        JSONObject jSONObject = new JSONObject();
        if (r0Var != null && (wVar = r0Var.f219323e) != null) {
            String str = wVar.f219363f;
            if (!(str == null || wk5.n0.K(str))) {
                jSONObject.put("tailType", wVar.f219363f);
            }
            String str2 = wVar.f219364g;
            if (!(str2 == null || wk5.n0.K(str2))) {
                jSONObject.put("tailUserName", wVar.f219364g);
            }
            String str3 = wVar.f219365h;
            if (!(str3 == null || wk5.n0.K(str3))) {
                jSONObject.put("tailPath", wVar.f219365h);
            }
            String str4 = wVar.f219366i;
            if (!(str4 == null || wk5.n0.K(str4))) {
                jSONObject.put("tailUrl", wVar.f219366i);
            }
        }
        this.f76550d.a(this.f76551e, this.f76552f.q(null, iIntValue != 0 ? iIntValue != 1 ? iIntValue != 2 ? f51.f.f225949d : f51.f.f225947b : f51.f.f225961p : f51.f.f225946a, jSONObject));
        return oh5.f0.f319900a;
    }
}
