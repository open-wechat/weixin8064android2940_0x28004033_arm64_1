package com.tencent.mm.ui;

/* loaded from: classes7.dex */
public class g0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h0 f195517d;

    public g0(h0 h0Var) {
        this.f195517d = h0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        h0 h0Var = this.f195517d;
        h0Var.f195615e.f195729d.f184977e.setVisibility(0);
        h0Var.f195615e.f195729d.f184978f.setVisibility(8);
        h0Var.f195615e.f195729d.f184980h.notifyDataSetChanged();
    }
}
