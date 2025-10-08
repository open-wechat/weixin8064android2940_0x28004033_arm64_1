package com.tencent.mm.plugin.fav.ui.detail;

import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes13.dex */
public class i2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ r3 f95146d;

    /* renamed from: e */
    public final /* synthetic */ j2 f95147e;

    public i2(j2 j2Var, r3 r3Var, long j16, long j17) {
        this.f95147e = j2Var;
        this.f95146d = r3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        j2 j2Var = this.f95147e;
        j2Var.f95152d.f95156d.f95163d.f95016h.f387322p = true;
        this.f95146d.dismiss();
        j2Var.f95152d.f95156d.f95163d.finish();
    }
}
