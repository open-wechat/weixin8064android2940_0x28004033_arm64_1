package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class i5 implements i13.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f138396a;

    public i5(q5 q5Var, c75.s0 s0Var) {
        this.f138396a = s0Var;
    }

    @Override // i13.e
    public void onComplete(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyHistoryEnvelopeUI", "load ok: %s", Boolean.valueOf(z16));
        h5 h5Var = new h5(this, z16);
        if (com.tencent.mm.sdk.platformtools.x3.e()) {
            h5Var.run();
        } else {
            this.f138396a.n(R.id.ikz).post(h5Var);
        }
    }
}
