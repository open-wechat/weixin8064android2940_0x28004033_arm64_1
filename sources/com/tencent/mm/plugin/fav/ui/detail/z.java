package com.tencent.mm.plugin.fav.ui.detail;

import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes13.dex */
public class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r3 f95224d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f95225e;

    public z(a0 a0Var, r3 r3Var) {
        this.f95225e = a0Var;
        this.f95224d = r3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        a0 a0Var = this.f95225e;
        a0Var.f95096d.f95100d.f95108g.f95016h.f387322p = true;
        this.f95224d.dismiss();
        long j16 = a0Var.f95096d.f95100d.f95108g.F.field_localId;
        int i16 = a0Var.f95096d.f95100d.f95108g.F.field_id;
        a0Var.f95096d.f95100d.f95108g.finish();
    }
}
