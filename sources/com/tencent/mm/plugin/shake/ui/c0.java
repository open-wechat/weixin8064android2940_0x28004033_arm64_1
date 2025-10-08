package com.tencent.mm.plugin.shake.ui;

import android.content.DialogInterface;
import com.tencent.mm.autogen.mmdata.rpt.ShakeActionReportStruct;

/* loaded from: classes9.dex */
public class c0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ e0 f152494d;

    public c0(e0 e0Var) {
        this.f152494d = e0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        eq3.u uVar = this.f152494d.f152503d.f152350e;
        uVar.f223181d.delete(uVar.getTableName(), null, null);
        this.f152494d.f152503d.f152351f.q();
        this.f152494d.f152503d.K6();
        ShakeActionReportStruct shakeActionReportStruct = new ShakeActionReportStruct();
        rd5.u0 u0Var = rd5.t0.f344539d;
        aq3.a aVar = new aq3.a(shakeActionReportStruct, 202);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.w(aVar, 100L, null);
    }
}
