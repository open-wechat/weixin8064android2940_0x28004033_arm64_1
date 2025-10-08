package com.tencent.mm.plugin.multitalk.ilinkservice;

import android.net.ConnectivityManager;
import android.net.Network;
import android.os.Parcel;
import java.io.IOException;

/* loaded from: classes13.dex */
public class t3 extends ConnectivityManager.NetworkCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i4 f140999a;

    public t3(i4 i4Var) {
        this.f140999a = i4Var;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) throws IllegalAccessException, NoSuchFieldException, SecurityException, IOException, IllegalArgumentException {
        super.onAvailable(network);
        Parcel parcelObtain = Parcel.obtain();
        network.writeToParcel(parcelObtain, 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "found requested network. netid: " + parcelObtain.readInt() + " toString: " + network.toString(), null);
        if (eo.h.c(28)) {
            ConnectivityManager connectivityManager = (ConnectivityManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("connectivity");
            try {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "getMultipathPreference ret " + connectivityManager.getMultipathPreference(network), null);
            } catch (Exception unused) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "getMultipathPreference  Error", null);
                try {
                    connectivityManager.unregisterNetworkCallback(this);
                    return;
                } catch (Exception unused2) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "unregisterNetworkCallback Error", null);
                    return;
                }
            }
        }
        i4 i4Var = this.f140999a;
        i4Var.N1 = network;
        if (i4Var.P1 != null) {
            for (int i16 = 0; i16 < i4Var.P1.size(); i16++) {
                i4Var.n(((Integer) i4Var.P1.get(i16)).intValue(), true);
            }
        }
        i4Var.O1 = this;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "networkcallback hashCode: " + i4Var.O1.hashCode(), null);
    }
}
