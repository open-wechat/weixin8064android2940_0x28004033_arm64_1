package u75;

import android.net.ConnectivityManager;
import android.net.Network;
import android.os.Parcel;
import java.io.IOException;

/* loaded from: classes13.dex */
public final class l4 extends ConnectivityManager.NetworkCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m4 f371042a;

    public l4(m4 m4Var) {
        this.f371042a = m4Var;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) throws IllegalAccessException, NoSuchFieldException, SecurityException, IOException, IllegalArgumentException {
        kotlin.jvm.internal.o.g(network, "network");
        super.onAvailable(network);
        Parcel parcelObtain = Parcel.obtain();
        kotlin.jvm.internal.o.f(parcelObtain, "obtain(...)");
        network.writeToParcel(parcelObtain, 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMP.CoreV1", "found requested network. netid: " + parcelObtain.readInt() + " toString: " + network, null);
        if (eo.h.c(28)) {
            Object systemService = com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("connectivity");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            try {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMP.CoreV1", "getMultipathPreference ret " + connectivityManager.getMultipathPreference(network), null);
            } catch (Exception unused) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMP.CoreV1", "getMultipathPreference  Error", null);
                try {
                    connectivityManager.unregisterNetworkCallback(this);
                    return;
                } catch (Exception unused2) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMP.CoreV1", "unregisterNetworkCallback Error", null);
                    return;
                }
            }
        }
        m4 m4Var = this.f371042a;
        m4Var.f371055e = network;
        int size = m4Var.f371057g.size();
        for (int i16 = 0; i16 < size; i16++) {
            Object obj = m4Var.f371057g.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            m4Var.x0(((Number) obj).intValue(), true);
        }
        m4Var.f371056f = this;
        StringBuilder sb6 = new StringBuilder("networkcallback hashCode: ");
        ConnectivityManager.NetworkCallback networkCallback = m4Var.f371056f;
        sb6.append(networkCallback != null ? networkCallback.hashCode() : 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMP.CoreV1", sb6.toString(), null);
    }
}
