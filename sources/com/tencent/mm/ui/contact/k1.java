package com.tencent.mm.ui.contact;

import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class k1 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f194049d;

    public k1(m1 m1Var) {
        this.f194049d = m1Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        m1 m1Var = this.f194049d;
        g4Var.f(0, m1Var.f194075d.getString(R.string.i8c));
        oq4.l.g("favorite");
        g4Var.f(1, m1Var.f194075d.getString(R.string.hjg));
        ContactRemarkImagePreviewUI contactRemarkImagePreviewUI = m1Var.f194075d;
        if (contactRemarkImagePreviewUI.f193434i) {
            return;
        }
        g4Var.f(2, contactRemarkImagePreviewUI.getString(R.string.f46338t0));
    }
}
