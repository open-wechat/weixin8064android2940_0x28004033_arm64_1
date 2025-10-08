package com.tencent.mm.plugin.fav.ui.detail;

import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes13.dex */
public class l0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ r3 f95160d;

    /* renamed from: e */
    public final /* synthetic */ m0 f95161e;

    public l0(m0 m0Var, r3 r3Var) {
        this.f95161e = m0Var;
        this.f95160d = r3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        m0 m0Var = this.f95161e;
        m0Var.f95165d.f95169d.f95175e.f95016h.f387322p = true;
        this.f95160d.dismiss();
        long j16 = m0Var.f95165d.f95169d.f95175e.f95043p.field_localId;
        m0Var.f95165d.f95169d.f95175e.finish();
    }
}
