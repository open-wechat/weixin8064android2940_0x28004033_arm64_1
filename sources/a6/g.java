package a6;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import t5.a0;

/* loaded from: classes11.dex */
public class g extends ConnectivityManager.NetworkCallback {

    /* renamed from: a */
    public final /* synthetic */ h f1346a;

    public g(h hVar) {
        this.f1346a = hVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        a0.c().a(h.f1347i, String.format("Network capabilities changed: %s", networkCapabilities), new Throwable[0]);
        h hVar = this.f1346a;
        hVar.b(hVar.e());
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        a0.c().a(h.f1347i, "Network connection lost", new Throwable[0]);
        h hVar = this.f1346a;
        hVar.b(hVar.e());
    }
}
