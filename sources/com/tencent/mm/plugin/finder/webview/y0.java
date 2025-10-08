package com.tencent.mm.plugin.finder.webview;

import com.tencent.mm.sdk.platformtools.x3;
import w80.e2;

/* loaded from: classes6.dex */
public class y0 implements e2 {

    /* renamed from: a */
    public final /* synthetic */ n1 f128741a;

    public y0(n1 n1Var) {
        this.f128741a = n1Var;
    }

    @Override // w80.e2
    public void a() {
        n1 n1Var = this.f128741a;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = n1Var.f128703f;
        if (i1Var == null || !i1Var.i()) {
            return;
        }
        x3.h(new z0(n1Var));
    }
}
