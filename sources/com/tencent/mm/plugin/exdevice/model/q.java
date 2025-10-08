package com.tencent.mm.plugin.exdevice.model;

import android.os.RemoteException;

/* loaded from: classes10.dex */
public class q extends yv1.q {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ yv1.g0 f93501b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(d0 d0Var, int i16, yv1.g0 g0Var) {
        super(i16);
        this.f93501b = g0Var;
    }

    @Override // yv1.q
    public void a() {
        yv1.n0 n0Var = yv1.h1.c().f93461a;
        yv1.g0 g0Var = this.f93501b;
        yv1.k1 k1Var = (yv1.k1) n0Var;
        k1Var.getClass();
        boolean zPe = false;
        try {
            zPe = k1Var.f439925a.pe(0, g0Var);
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.exdevice.RDeviceTaskDispatcher", e16, "", new Object[0]);
        }
        if (zPe) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceConnectManager", "scan failed!!!", null);
    }
}
