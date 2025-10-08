package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Intent;
import com.tencent.mm.ui.v9;

/* loaded from: classes.dex */
public class w implements v9 {

    /* renamed from: d */
    public final /* synthetic */ q5 f172458d;

    /* renamed from: e */
    public final /* synthetic */ x f172459e;

    public w(x xVar, q5 q5Var) {
        this.f172459e = xVar;
        this.f172458d = q5Var;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i16 == (this.f172459e.hashCode() & 65535)) {
            q5 q5Var = this.f172458d;
            if (i17 == -1) {
                q5Var.a(null, null);
            } else {
                q5Var.a("fail", null);
            }
        }
    }
}
