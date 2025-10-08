package fa5;

import android.net.ConnectivityManager;
import android.net.Network;
import com.tencent.mm.weapp_core.CellularNetworkHandler;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class c extends ConnectivityManager.NetworkCallback {

    /* renamed from: a */
    public final /* synthetic */ a f227649a;

    public c(a aVar) {
        this.f227649a = aVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        ArrayList<b> arrayList;
        o.g(network, "network");
        super.onAvailable(network);
        a aVar = this.f227649a;
        synchronized (aVar.f227647d) {
            arrayList = new ArrayList(aVar.f227645b);
        }
        for (b bVar : arrayList) {
            long networkHandle = network.getNetworkHandle();
            ((ea5.c) bVar).getClass();
            CellularNetworkHandler cellularNetworkHandler = ea5.d.f220044e;
            if (cellularNetworkHandler == null) {
                o.o("cellularNetworkHandler");
                throw null;
            }
            cellularNetworkHandler.onNetworkAvailable(networkHandle);
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        ArrayList<b> arrayList;
        o.g(network, "network");
        super.onLost(network);
        a aVar = this.f227649a;
        synchronized (aVar.f227647d) {
            arrayList = new ArrayList(aVar.f227645b);
        }
        for (b bVar : arrayList) {
            long networkHandle = network.getNetworkHandle();
            ((ea5.c) bVar).getClass();
            CellularNetworkHandler cellularNetworkHandler = ea5.d.f220044e;
            if (cellularNetworkHandler == null) {
                o.o("cellularNetworkHandler");
                throw null;
            }
            cellularNetworkHandler.onNetworkLost(networkHandle);
        }
    }
}
