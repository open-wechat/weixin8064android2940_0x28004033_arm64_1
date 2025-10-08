package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import org.json.JSONObject;

/* loaded from: classes.dex */
public class a5 implements hx.z1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f174856a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y0 f174857b;

    public a5(y0 y0Var, gj4.y2 y2Var) {
        this.f174857b = y0Var;
        this.f174856a = y2Var;
    }

    @Override // hx.z1
    public void a(String str, JSONObject jSONObject) {
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(str);
        gj4.y2 y2Var = this.f174856a;
        y0 y0Var = this.f174857b;
        if (zK0) {
            y0Var.j5(y2Var, "resume_download_task:ok", y0.F3(y0Var, jSONObject));
        } else {
            y0Var.j5(y2Var, "resume_download_task:false", y0.F3(y0Var, jSONObject));
        }
    }
}
