package com.tencent.mm.plugin.recharge.ui;

import android.content.DialogInterface;
import com.tencent.mm.modelbase.n1;
import rg0.j1;

/* loaded from: classes3.dex */
public class q0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f146000d;

    public q0(RechargeUI rechargeUI, n1 n1Var) {
        this.f146000d = n1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        j1.i();
        j1.n().f345592b.d(this.f146000d);
    }
}
