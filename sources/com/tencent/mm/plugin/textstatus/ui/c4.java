package com.tencent.mm.plugin.textstatus.ui;

import com.tencent.mm.plugin.textstatus.ui.card.TextStatusCardFeedUIC;

/* loaded from: classes10.dex */
public final class c4 implements p55.i {

    /* renamed from: d, reason: collision with root package name */
    public int f163822d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextStatusCardFeedsActivity f163823e;

    public c4(TextStatusCardFeedsActivity textStatusCardFeedsActivity) {
        this.f163823e = textStatusCardFeedsActivity;
    }

    @Override // p55.i
    public void e(int i16) {
        if (i16 != 0 && this.f163822d == 0 && i16 > 0) {
            c75.s0 s0VarD3 = ((TextStatusCardFeedUIC) this.f163823e.component(TextStatusCardFeedUIC.class)).D3();
            Object obj = s0VarD3 != null ? s0VarD3.f20434h : null;
            s44.n0 n0Var = obj instanceof s44.n0 ? (s44.n0) obj : null;
            if (n0Var != null) {
                n0Var.Z1(false);
            }
        }
        this.f163822d = i16;
    }

    @Override // p55.i
    public void v(int i16) {
    }
}
