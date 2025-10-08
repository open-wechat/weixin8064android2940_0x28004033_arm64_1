package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import org.json.JSONObject;

/* loaded from: classes.dex */
public class n4 implements hx.z1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175175a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y0 f175176b;

    public n4(y0 y0Var, gj4.y2 y2Var) {
        this.f175176b = y0Var;
        this.f175175a = y2Var;
    }

    @Override // hx.z1
    public void a(String str, JSONObject jSONObject) {
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(str);
        y0 y0Var = this.f175176b;
        gj4.y2 y2Var = this.f175175a;
        if (zK0) {
            y0Var.j5(y2Var, y2Var.f247564i + ":ok", y0.F3(y0Var, jSONObject));
            return;
        }
        y0Var.j5(y2Var, y2Var.f247564i + ":fail_" + str, null);
    }
}
