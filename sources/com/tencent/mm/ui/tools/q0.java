package com.tencent.mm.ui.tools;

import android.app.Activity;
import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class q0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ vj.o f197349d;

    /* renamed from: e */
    public final /* synthetic */ Activity f197350e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.storage.d3 f197351f;

    /* renamed from: g */
    public final /* synthetic */ boolean f197352g;

    /* renamed from: h */
    public final /* synthetic */ int f197353h;

    /* renamed from: i */
    public final /* synthetic */ Runnable f197354i;

    public q0(vj.o oVar, Activity activity, com.tencent.mm.storage.d3 d3Var, boolean z16, int i16, Runnable runnable) {
        this.f197349d = oVar;
        this.f197350e = activity;
        this.f197351f = d3Var;
        this.f197352g = z16;
        this.f197353h = i16;
        this.f197354i = runnable;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        boolean z16 = this.f197352g;
        int i17 = this.f197353h;
        vj.o oVar = this.f197349d;
        Activity activity = this.f197350e;
        com.tencent.mm.storage.d3 d3Var = this.f197351f;
        u0.a(oVar, activity, d3Var, z16, i17);
        ((vj.w6) rg0.j1.s(vj.w6.class)).p6(oVar);
        Runnable runnable = this.f197354i;
        if (runnable != null) {
            runnable.run();
        }
        if (com.tencent.mm.storage.d3.t4(d3Var.h1())) {
            com.tencent.mm.plugin.exdevice.model.l3.Ma().R0(rg0.j1.b().k());
        }
    }
}
