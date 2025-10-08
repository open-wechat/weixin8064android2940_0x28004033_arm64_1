package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class u3 extends w3 {

    /* renamed from: e */
    public final /* synthetic */ v3 f177403e;

    public u3(v3 v3Var) {
        this.f177403e = v3Var;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.w3, com.tencent.mm.plugin.webview.stub.z0
    public void b(Bundle bundle) {
        w1 w1Var = this.f177403e.C;
        if (w1Var instanceof x1) {
            ((x1) w1Var).b(bundle);
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.w3, com.tencent.mm.plugin.webview.stub.z0
    public boolean callback(int i16, Bundle bundle) {
        w1 w1Var = this.f177403e.C;
        if (w1Var != null) {
            return w1Var.callback(i16, bundle);
        }
        return false;
    }
}
