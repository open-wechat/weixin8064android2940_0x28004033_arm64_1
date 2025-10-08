package com.tencent.mm.plugin.appbrand.debugger;

import android.content.DialogInterface;

/* loaded from: classes8.dex */
public class e2 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l2 f73314d;

    public e2(l2 l2Var) {
        this.f73314d = l2Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        k2 k2Var = this.f73314d.f73373v;
        if (k2Var != null) {
            g1 g1Var = ((c1) k2Var).f73214a;
            g1Var.destroy();
            com.tencent.mm.plugin.appbrand.x0.g(g1Var.f73330i.getAppId(), com.tencent.mm.plugin.appbrand.w0.CLOSE);
            if (g1Var.f73330i.getRuntime() != null) {
                g1Var.f73330i.getRuntime().O();
            }
        }
    }
}
