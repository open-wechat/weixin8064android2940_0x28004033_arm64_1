package com.tencent.mm.plugin.voip.model;

import android.net.ConnectivityManager;
import android.net.Network;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes13.dex */
public class t0 extends ConnectivityManager.NetworkCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g1 f166753a;

    public t0(g1 g1Var) {
        this.f166753a = g1Var;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        super.onAvailable(network);
        g1 g1Var = this.f166753a;
        g1Var.f166478x.f166836r0++;
        nd4.d0.c("MicroMsg.Voip.VoipContext", "found requested network, toString: " + network.toString());
        if (eo.h.c(28)) {
            ConnectivityManager connectivityManager = (ConnectivityManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("connectivity");
            try {
                int multipathPreference = connectivityManager.getMultipathPreference(network);
                nd4.d0.c("MicroMsg.Voip.VoipContext", "getMultipathPreference ret " + multipathPreference);
                if (multipathPreference == 0) {
                    g1Var.f166478x.f166833q0 = 3;
                }
            } catch (Exception unused) {
                nd4.d0.c("MicroMsg.Voip.VoipContext", "getMultipathPreference  Error");
                g1Var.f166478x.f166833q0 = 2;
                try {
                    connectivityManager.unregisterNetworkCallback(this);
                    return;
                } catch (Exception unused2) {
                    nd4.d0.c("MicroMsg.Voip.VoipContext", "unregisterNetworkCallback Error");
                    return;
                }
            }
        }
        x3.h(new s0(this, network, this));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        super.onLost(network);
        this.f166753a.f166478x.f166839s0++;
        nd4.d0.c("MicroMsg.Voip.VoipContext", "network onLost, toString: " + network.toString());
    }
}
