package com.tencent.mm.plugin.fav.ui.detail;

import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes13.dex */
public class n1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ r3 f95170d;

    /* renamed from: e */
    public final /* synthetic */ o1 f95171e;

    public n1(o1 o1Var, r3 r3Var) {
        this.f95171e = o1Var;
        this.f95170d = r3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        o1 o1Var = this.f95171e;
        o1Var.f95176d.f95179d.f95183d.f95016h.f387322p = true;
        this.f95170d.dismiss();
        long j16 = o1Var.f95176d.f95179d.f95183d.f95069q;
        o1Var.f95176d.f95179d.f95183d.finish();
    }
}
