package uh1;

import android.net.wifi.p2p.WifiP2pDevice;
import android.net.wifi.p2p.WifiP2pDeviceList;
import android.net.wifi.p2p.WifiP2pManager;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class l implements WifiP2pManager.PeerListListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f372977a;

    public l(m mVar) {
        this.f372977a = mVar;
    }

    @Override // android.net.wifi.p2p.WifiP2pManager.PeerListListener
    public final void onPeersAvailable(WifiP2pDeviceList wifiP2pDeviceList) {
        for (WifiP2pDevice wifiP2pDevice : wifiP2pDeviceList.getDeviceList()) {
            String str = wifiP2pDevice.deviceName;
            m mVar = this.f372977a;
            m2.j("MicroMsg.WifiDirectCore", "requestPeers deviceName:%s, wifiDeviceName:%s", str, mVar.f372988j);
            if (o.b(wifiP2pDevice.deviceName, mVar.f372988j)) {
                mVar.a(wifiP2pDevice, new k(mVar));
            }
            m2.j("MicroMsg.WifiDirectCore", "onPeersAvailable deivce:" + wifiP2pDevice.deviceName + ' ' + wifiP2pDevice.deviceAddress + ' ' + wifiP2pDevice.isGroupOwner() + " :" + wifiP2pDevice.status, null);
        }
    }
}
