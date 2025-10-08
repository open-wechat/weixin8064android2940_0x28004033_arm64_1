package com.tencent.mm.plugin.voip.model;

import android.net.ConnectivityManager;
import android.net.Network;
import java.io.IOException;

/* loaded from: classes13.dex */
public class s0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Network f166749d;

    /* renamed from: e */
    public final /* synthetic */ ConnectivityManager.NetworkCallback f166750e;

    /* renamed from: f */
    public final /* synthetic */ t0 f166751f;

    public s0(t0 t0Var, Network network, ConnectivityManager.NetworkCallback networkCallback) {
        this.f166751f = t0Var;
        this.f166749d = network;
        this.f166750e = networkCallback;
    }

    @Override // java.lang.Runnable
    public void run() throws IllegalAccessException, NoSuchFieldException, SecurityException, IOException, IllegalArgumentException {
        t0 t0Var = this.f166751f;
        g1 g1Var = t0Var.f166753a;
        Network network = g1Var.P;
        Network network2 = this.f166749d;
        if (network != null) {
            g1Var.P = network2;
            if (g1Var.R != null) {
                for (int i16 = 0; i16 < t0Var.f166753a.R.size(); i16++) {
                    g1 g1Var2 = t0Var.f166753a;
                    g1Var2.j(((Integer) g1Var2.R.get(i16)).intValue(), true);
                }
            }
        } else {
            g1Var.P = network2;
        }
        g1 g1Var3 = t0Var.f166753a;
        ConnectivityManager.NetworkCallback networkCallback = this.f166750e;
        g1Var3.Q = networkCallback;
        if (networkCallback != null) {
            try {
                nd4.d0.c("MicroMsg.Voip.VoipContext", "networkcallback hashCode: " + t0Var.f166753a.Q.hashCode());
            } catch (Throwable unused) {
                nd4.d0.a("MicroMsg.Voip.VoipContext", "networkcallback is null");
            }
        }
        t0Var.f166753a.f166478x.f166833q0 = 1;
    }
}
