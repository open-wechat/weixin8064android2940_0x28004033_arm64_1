package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import java.util.HashMap;

/* loaded from: classes.dex */
public final class d implements r53.v2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f175929a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gj4.j f175930b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175931c;

    public d(String str, gj4.j jVar, gj4.y2 y2Var) {
        this.f175929a = str;
        this.f175930b = jVar;
        this.f175931c = y2Var;
    }

    @Override // r53.v2
    public final void a(boolean z16, String str, String str2) {
        gj4.y2 y2Var = this.f175931c;
        gj4.j jVar = this.f175930b;
        if (z16) {
            if (str2 == null || str2.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAppBindGroup.", "success:" + this.f175929a, null);
                HashMap map = new HashMap();
                map.put("openId", str2);
                jVar.f247399d.c(y2Var.f247558c, "bindGroup:success", map);
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAppBindGroup.", "fail:" + str, null);
        jVar.f247399d.c(y2Var.f247558c, "bindGroup:fail", null);
    }
}
