package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Intent;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class h1 implements com.tencent.mm.ui.v9 {

    /* renamed from: d */
    public final /* synthetic */ gj4.j f176082d;

    /* renamed from: e */
    public final /* synthetic */ gj4.y2 f176083e;

    public h1(gj4.j jVar, gj4.y2 y2Var) {
        this.f176082d = jVar;
        this.f176083e = y2Var;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i1.f176100e == i16) {
            gj4.j jVar = this.f176082d;
            gj4.y2 y2Var = this.f176083e;
            if (i17 == -1) {
                af0.c.b("MicroMsg.JsApiGetEncryptHKPasswd", "get hk encrypt passwd succ", new Object[0]);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String stringExtra = intent.getStringExtra("encryptPasswd");
                if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
                    kotlin.jvm.internal.o.e(stringExtra, "null cannot be cast to non-null type kotlin.String");
                    linkedHashMap.put("encryptPasswd", stringExtra);
                }
                String stringExtra2 = intent.getStringExtra("signature");
                if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra2)) {
                    kotlin.jvm.internal.o.e(stringExtra2, "null cannot be cast to non-null type kotlin.String");
                    linkedHashMap.put("signature", stringExtra2);
                }
                jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok", linkedHashMap);
                return;
            }
            int intExtra = intent.getIntExtra("retcode", 0);
            af0.c.b("MicroMsg.JsApiGetEncryptHKPasswd", "get hk encrypt passwd fail, retcode is " + intExtra, new Object[0]);
            if (intExtra == 3) {
                jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail_user cancel", null);
                return;
            }
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail", null);
        }
    }
}
