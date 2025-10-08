package ia1;

import android.net.ConnectivityManager;
import android.net.Network;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes11.dex */
public final class t1 extends ConnectivityManager.NetworkCallback {

    /* renamed from: a */
    public final /* synthetic */ y1 f268860a;

    public t1(y1 y1Var) {
        this.f268860a = y1Var;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        kotlin.jvm.internal.o.g(network, "network");
        m2.j("MicroMsg.NetworkProvider", "onAvailable, network: " + network, null);
        super.onAvailable(network);
        this.f268860a.f268894b = network;
        y1 y1Var = this.f268860a;
        y1Var.getClass();
        m2.j("MicroMsg.NetworkProvider", "consumePendingCallbacks, network: " + network, null);
        CopyOnWriteArraySet copyOnWriteArraySet = y1Var.f268893a;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((p1) it.next()).a(network);
        }
        copyOnWriteArraySet.clear();
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        kotlin.jvm.internal.o.g(network, "network");
        m2.j("MicroMsg.NetworkProvider", "onLost, network: " + network, null);
        super.onLost(network);
        this.f268860a.f268894b = null;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onUnavailable() {
        m2.j("MicroMsg.NetworkProvider", "onUnavailable", null);
        super.onUnavailable();
        this.f268860a.f268894b = null;
    }
}
