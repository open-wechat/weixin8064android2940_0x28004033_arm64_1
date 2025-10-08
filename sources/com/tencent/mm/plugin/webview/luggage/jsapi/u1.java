package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Intent;
import com.tencent.mm.ui.v9;

/* loaded from: classes.dex */
public class u1 implements v9 {

    /* renamed from: d */
    public final /* synthetic */ q5 f172439d;

    /* renamed from: e */
    public final /* synthetic */ v1 f172440e;

    public u1(v1 v1Var, q5 q5Var) {
        this.f172440e = v1Var;
        this.f172439d = q5Var;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i16 == (this.f172440e.hashCode() & 65535)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiJumpToBizProfile", "request jumpToBizProfile, resultCode = " + i17, null);
            q5 q5Var = this.f172439d;
            if (i17 == -1) {
                q5Var.a(null, null);
                return;
            }
            if (i17 == 0) {
                q5Var.a("cancel", null);
            } else if (i17 == 2 || i17 == 3) {
                q5Var.a("check_fail", null);
            } else {
                q5Var.a("fail", null);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiJumpToBizProfile", "unknown resultCode", null);
            }
        }
    }
}
