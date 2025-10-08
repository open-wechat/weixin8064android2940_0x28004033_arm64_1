package com.tencent.mm.plugin.remittance.ui;

import android.view.View;

/* loaded from: classes3.dex */
public class z1 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ a2 f148730d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(a2 a2Var) {
        super(false);
        this.f148730d = a2Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        a2 a2Var = this.f148730d;
        View.OnClickListener onClickListener = a2Var.f148310f;
        if (onClickListener != null) {
            onClickListener.onClick(view);
            a2Var.dismiss();
        }
    }
}
