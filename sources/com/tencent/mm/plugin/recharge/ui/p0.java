package com.tencent.mm.plugin.recharge.ui;

import android.content.DialogInterface;
import com.tencent.mm.plugin.recharge.model.MallRechargeProduct;

/* loaded from: classes13.dex */
public class p0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RechargeUI f145995d;

    public p0(RechargeUI rechargeUI) {
        this.f145995d = rechargeUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        RechargeUI rechargeUI = this.f145995d;
        MallRechargeProduct mallRechargeProduct = rechargeUI.f145920w;
        rechargeUI.L6(new ih3.h(mallRechargeProduct.f145855e, mallRechargeProduct.f145854d, mallRechargeProduct.f145856f, rechargeUI.O6()));
    }
}
