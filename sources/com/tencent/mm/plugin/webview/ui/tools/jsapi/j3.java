package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import java.util.HashMap;

/* loaded from: classes.dex */
public class j3 implements com.tencent.mm.plugin.appbrand.service.p4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175085a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y0 f175086b;

    public j3(y0 y0Var, gj4.y2 y2Var) {
        this.f175086b = y0Var;
        this.f175085a = y2Var;
    }

    public void a(boolean z16, String str, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "success:%b, data:%s", Boolean.valueOf(z16), str);
        y0 y0Var = this.f175086b;
        gj4.y2 y2Var = this.f175085a;
        if (!z16) {
            y0Var.j5(y2Var, y2Var.f247564i + ":fail", null);
            return;
        }
        HashMap map = new HashMap(1);
        map.put("data", str);
        map.put("status", Integer.valueOf(i16));
        y0Var.j5(y2Var, y2Var.f247564i + ":ok", map);
    }
}
