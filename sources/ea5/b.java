package ea5;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import com.tencent.mm.weapp_core.CellularNetworkHandler;
import oh5.g;
import oh5.n;

/* loaded from: classes12.dex */
public final class b extends CellularNetworkHandler {
    @Override // com.tencent.mm.weapp_core.CellularNetworkHandler
    public long getActiveCellularNetworkHandle() {
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        fa5.a aVar = d.f220043d;
        aVar.getClass();
        g gVar = aVar.f227644a;
        try {
            activeNetwork = ((ConnectivityManager) ((n) gVar).getValue()).getActiveNetwork();
        } catch (SecurityException unused) {
        }
        if (activeNetwork != null && (networkCapabilities = ((ConnectivityManager) ((n) gVar).getValue()).getNetworkCapabilities(activeNetwork)) != null && networkCapabilities.hasTransport(0) && networkCapabilities.hasCapability(12)) {
            return activeNetwork.getNetworkHandle();
        }
        return -1L;
    }

    @Override // com.tencent.mm.weapp_core.CellularNetworkHandler
    public boolean startMonitoring() {
        fa5.a aVar = d.f220043d;
        synchronized (aVar.f227647d) {
            if (aVar.f227646c) {
                return true;
            }
            try {
                ((ConnectivityManager) ((n) aVar.f227644a).getValue()).requestNetwork(new NetworkRequest.Builder().addTransportType(0).addCapability(12).build(), aVar.f227648e);
                aVar.f227646c = true;
                return true;
            } catch (SecurityException unused) {
                return false;
            } catch (RuntimeException unused2) {
                return false;
            }
        }
    }

    @Override // com.tencent.mm.weapp_core.CellularNetworkHandler
    public void stopMonitoring() {
        fa5.a aVar = d.f220043d;
        synchronized (aVar.f227647d) {
            if (aVar.f227646c) {
                ((ConnectivityManager) ((n) aVar.f227644a).getValue()).unregisterNetworkCallback(aVar.f227648e);
                aVar.f227646c = false;
            }
        }
    }
}
