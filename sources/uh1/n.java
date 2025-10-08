package uh1;

import android.net.wifi.p2p.WifiP2pInfo;
import android.net.wifi.p2p.WifiP2pManager;
import com.tencent.mm.plugin.backup.wifidirect.WifiDirectReceiver;
import com.tencent.mm.sdk.platformtools.m2;
import java.net.InetAddress;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class n implements WifiP2pManager.ConnectionInfoListener {

    /* renamed from: a */
    public final /* synthetic */ WifiDirectReceiver f372990a;

    public n(WifiDirectReceiver wifiDirectReceiver) {
        this.f372990a = wifiDirectReceiver;
    }

    @Override // android.net.wifi.p2p.WifiP2pManager.ConnectionInfoListener
    public final void onConnectionInfoAvailable(WifiP2pInfo wifiP2pInfo) {
        InetAddress inetAddress;
        String hostAddress;
        WifiDirectReceiver wifiDirectReceiver = this.f372990a;
        m mVar = wifiDirectReceiver.f87556a;
        String wifiDeviceName = wifiDirectReceiver.f87559d;
        mVar.getClass();
        o.g(wifiDeviceName, "wifiDeviceName");
        if (wifiP2pInfo != null && (inetAddress = wifiP2pInfo.groupOwnerAddress) != null && (hostAddress = inetAddress.getHostAddress()) != null && !o.b(hostAddress, mVar.f372987i)) {
            mVar.f372987i = hostAddress;
            a aVar = mVar.f372985g;
            if (aVar != null) {
                aVar.a(hostAddress, wifiDeviceName);
            }
        }
        m2.j("MicroMsg.WifiDirectReceiver", "p2p onConnectionInfoAvailable:" + wifiP2pInfo, null);
    }
}
