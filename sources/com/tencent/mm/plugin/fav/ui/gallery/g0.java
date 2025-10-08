package com.tencent.mm.plugin.fav.ui.gallery;

import com.tencent.mm.ui.widget.dialog.t1;
import vz1.d2;
import vz1.s3;

/* loaded from: classes13.dex */
public class g0 implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d2 f95370a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i0 f95371b;

    public g0(i0 i0Var, d2 d2Var) {
        this.f95371b = i0Var;
        this.f95370a = d2Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        i0 i0Var = this.f95371b;
        i0Var.f95387n.f412607f = -1;
        s3 s3Var = (s3) bv4.n0.c(s3.class);
        ((b12.i) s3Var).aa(i0Var.f95385l, this.f95370a, i0Var.f95387n);
    }
}
