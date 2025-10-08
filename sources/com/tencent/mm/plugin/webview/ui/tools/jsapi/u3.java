package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import com.tencent.mm.protocal.JsapiPermissionWrapper;

/* loaded from: classes.dex */
public class u3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f175324d;

    /* renamed from: e */
    public final /* synthetic */ v3 f175325e;

    public u3(v3 v3Var, int i16) {
        this.f175325e = v3Var;
        this.f175324d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f175324d;
        v3 v3Var = this.f175325e;
        if (i16 != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "EU user failed", null);
            v3Var.f175358c.j5(v3Var.f175356a, "add_contact:fail  EU user failed", null);
            return;
        }
        y0 y0Var = v3Var.f175358c;
        gj4.y2 y2Var = v3Var.f175356a;
        JsapiPermissionWrapper jsapiPermissionWrapper = v3Var.f175357b;
        char[] cArr = y0.f175424t1;
        y0Var.s5(y2Var, jsapiPermissionWrapper);
    }
}
