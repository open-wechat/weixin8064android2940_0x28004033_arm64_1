package sg1;

import android.net.ConnectivityManager;
import android.net.Network;

/* loaded from: classes11.dex */
public final class u0 extends ConnectivityManager.NetworkCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f355954a;

    public u0(di5.l lVar) {
        this.f355954a = lVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        kotlin.jvm.internal.o.g(network, "network");
        super.onAvailable(network);
        this.f355954a.invoke("onAvailable");
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        kotlin.jvm.internal.o.g(network, "network");
        super.onLost(network);
        this.f355954a.invoke("onLost");
    }
}
