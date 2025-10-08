package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import org.json.JSONObject;

/* loaded from: classes.dex */
public class x4 implements hx.z1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175410a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y0 f175411b;

    public x4(y0 y0Var, gj4.y2 y2Var) {
        this.f175411b = y0Var;
        this.f175410a = y2Var;
    }

    @Override // hx.z1
    public void a(String str, JSONObject jSONObject) {
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(str);
        gj4.y2 y2Var = this.f175410a;
        y0 y0Var = this.f175411b;
        if (zK0) {
            y0Var.j5(y2Var, "pause_download_task:ok", null);
        } else {
            y0Var.j5(y2Var, "pause_download_task:fail", null);
        }
    }
}
