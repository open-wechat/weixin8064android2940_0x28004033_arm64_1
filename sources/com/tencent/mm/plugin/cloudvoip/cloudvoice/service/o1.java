package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes13.dex */
public class o1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2 f90560d;

    public o1(o2 o2Var) {
        this.f90560d = o2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        o2 o2Var = this.f90560d;
        if (o2Var.Z) {
            return;
        }
        o2Var.Z = true;
        r4.H("" + o2Var.f90572p + "_wxa_voip").putBoolean("isCameraStart", o2Var.Z);
        g0.f90470c.SwitchAV(o2Var.Y ? 1 : 0, o2Var.Z ? 1 : 0, 0);
    }
}
