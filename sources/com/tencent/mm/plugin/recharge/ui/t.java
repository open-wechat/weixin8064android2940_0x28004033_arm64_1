package com.tencent.mm.plugin.recharge.ui;

import android.content.DialogInterface;
import com.tencent.mm.modelbase.n1;
import rg0.j1;

/* loaded from: classes13.dex */
public class t implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ n1 f146006d;

    public t(PhoneRechargeUI phoneRechargeUI, n1 n1Var) {
        this.f146006d = n1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        j1.d().d(this.f146006d);
    }
}
