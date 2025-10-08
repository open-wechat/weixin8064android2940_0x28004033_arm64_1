package com.tencent.mm.plugin.game.luggage.jsapi;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class f5 implements vt2.w0 {

    /* renamed from: a */
    public final /* synthetic */ g5 f131230a;

    /* renamed from: b */
    public final /* synthetic */ zc.b f131231b;

    /* renamed from: c */
    public final /* synthetic */ String f131232c;

    public f5(g5 g5Var, zc.b bVar, String str) {
        this.f131230a = g5Var;
        this.f131231b = bVar;
        this.f131232c = str;
    }

    @Override // vt2.w0
    public void a(vt2.u0 u0Var) throws JSONException {
        zc.l0 runtime;
        if (u0Var == null) {
            return;
        }
        this.f131230a.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("showInputToolView", "GameInputStateChange onChanged state = " + u0Var, null);
        zc.a aVar = (zc.a) this.f131231b.f443391a;
        if (aVar == null || (runtime = aVar.getRuntime()) == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("gamecenter_identifier", this.f131232c);
        jSONObject.put("isShow", u0Var.f386121d);
        jSONObject.put("inputHeight", u0Var.f386120c);
        jSONObject.put("inputTop", u0Var.f386119b);
        jSONObject.put("contentText", u0Var.f386118a);
        runtime.b("GCInputStateChange", jSONObject);
    }

    @Override // vt2.w0
    public void b(JSONObject jSONObject) {
        zc.l0 runtime;
        vt2.x0.f386125a.f386126a.remove(this.f131232c);
        if (jSONObject != null) {
            this.f131230a.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("showInputToolView", "onFinish result = " + jSONObject, null);
            zc.a aVar = (zc.a) this.f131231b.f443391a;
            if (aVar == null || (runtime = aVar.getRuntime()) == null) {
                return;
            }
            runtime.b("GCInputDidCommit", jSONObject);
        }
    }
}
