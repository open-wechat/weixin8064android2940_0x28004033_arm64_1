package com.tencent.mm.plugin.webview.luggage.menu;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class b extends zc.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f172528a;

    public b(e eVar, boolean z16) {
        this.f172528a = z16;
    }

    @Override // zc.e
    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(oa.b.SUCCESS, this.f172528a);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    @Override // zc.e
    public String b() {
        return "onAddShortcutStatus";
    }
}
