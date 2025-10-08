package com.tencent.mm.pluginsdk.model;

import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class a0 implements j11.p0 {

    /* renamed from: e, reason: collision with root package name */
    public int f178563e;

    /* renamed from: d, reason: collision with root package name */
    public String f178562d = "";

    /* renamed from: f, reason: collision with root package name */
    public String f178564f = "";

    @Override // j11.p0
    public String a() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            String str = this.f178562d;
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            jSONObject.put("dataBuffer", str);
            jSONObject.put("enterScene", this.f178563e);
            jSONObject.put("bypass", this.f178564f);
            String string = new JSONObject().put("bizFinderLiveInfo", jSONObject).toString();
            kotlin.jvm.internal.o.d(string);
            return string;
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.BizFinderLiveNativeExtraData", e16, "", new Object[0]);
            return "{}";
        }
    }
}
