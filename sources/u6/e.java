package u6;

import android.net.ConnectivityManager;
import android.net.Network;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class e extends ConnectivityManager.NetworkCallback {

    /* renamed from: a */
    public final /* synthetic */ f f370183a;

    public e(f fVar) {
        this.f370183a = fVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        o.g(network, "network");
        f.b(this.f370183a, network, true);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        o.g(network, "network");
        f.b(this.f370183a, network, false);
    }
}
