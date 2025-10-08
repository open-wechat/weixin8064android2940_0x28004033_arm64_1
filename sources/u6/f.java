package u6;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import k6.p;
import kotlin.jvm.internal.o;
import z6.l;

/* loaded from: classes12.dex */
public final class f implements d {

    /* renamed from: b, reason: collision with root package name */
    public final ConnectivityManager f370184b;

    /* renamed from: c, reason: collision with root package name */
    public final c f370185c;

    /* renamed from: d, reason: collision with root package name */
    public final e f370186d;

    public f(ConnectivityManager connectivityManager, c listener) {
        o.g(connectivityManager, "connectivityManager");
        o.g(listener, "listener");
        this.f370184b = connectivityManager;
        this.f370185c = listener;
        e eVar = new e(this);
        this.f370186d = eVar;
        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).build(), eVar);
    }

    public static final void b(f fVar, Network network, boolean z16) {
        boolean z17;
        Network[] allNetworks = fVar.f370184b.getAllNetworks();
        o.f(allNetworks, "connectivityManager.allNetworks");
        int length = allNetworks.length;
        boolean z18 = false;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                break;
            }
            Network it = allNetworks[i16];
            if (o.b(it, network)) {
                z17 = z16;
            } else {
                o.f(it, "it");
                NetworkCapabilities networkCapabilities = fVar.f370184b.getNetworkCapabilities(it);
                z17 = networkCapabilities != null && networkCapabilities.hasCapability(12);
            }
            if (z17) {
                z18 = true;
                break;
            }
            i16++;
        }
        l lVar = (l) fVar.f370185c;
        if (((p) lVar.f442027e.get()) == null) {
            lVar.a();
        } else {
            lVar.f442029g = z18;
        }
    }

    @Override // u6.d
    public boolean a() {
        ConnectivityManager connectivityManager = this.f370184b;
        Network[] allNetworks = connectivityManager.getAllNetworks();
        o.f(allNetworks, "connectivityManager.allNetworks");
        for (Network it : allNetworks) {
            o.f(it, "it");
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(it);
            if (networkCapabilities != null && networkCapabilities.hasCapability(12)) {
                return true;
            }
        }
        return false;
    }

    @Override // u6.d
    public void shutdown() {
        this.f370184b.unregisterNetworkCallback(this.f370186d);
    }
}
