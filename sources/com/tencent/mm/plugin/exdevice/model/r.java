package com.tencent.mm.plugin.exdevice.model;

import android.os.RemoteException;

/* loaded from: classes10.dex */
public class r extends yv1.q {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f93505b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ yv1.j0 f93506c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(d0 d0Var, int i16, long j16, yv1.j0 j0Var) {
        super(i16);
        this.f93505b = j16;
        this.f93506c = j0Var;
    }

    @Override // yv1.q
    public void a() {
        yv1.n0 n0Var = yv1.h1.c().f93461a;
        yv1.j0 j0Var = this.f93506c;
        yv1.k1 k1Var = (yv1.k1) n0Var;
        long j16 = this.f93505b;
        k1Var.getClass();
        boolean zFe = false;
        try {
            zFe = k1Var.f439925a.Fe(j16, 0, j0Var);
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.exdevice.RDeviceTaskDispatcher", e16, "", new Object[0]);
        }
        if (zFe) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceConnectManager", "connect failed!!!", null);
    }
}
