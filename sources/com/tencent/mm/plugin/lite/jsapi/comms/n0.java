package com.tencent.mm.plugin.lite.jsapi.comms;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ String f135110d;

    /* renamed from: e */
    public final /* synthetic */ o0 f135111e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(String str, o0 o0Var) {
        super(1);
        this.f135110d = str;
        this.f135111e = o0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        String path = (String) obj;
        kotlin.jvm.internal.o.g(path, "path");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(this.f135110d, path);
        this.f135111e.f134947f.d(jSONObject, false);
        return oh5.f0.f319900a;
    }
}
