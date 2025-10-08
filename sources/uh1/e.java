package uh1;

import android.net.wifi.p2p.WifiP2pDevice;
import android.net.wifi.p2p.WifiP2pInfo;
import android.net.wifi.p2p.WifiP2pManager;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class e implements WifiP2pManager.ConnectionInfoListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f372970a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WifiP2pDevice f372971b;

    public e(p pVar, WifiP2pDevice wifiP2pDevice) {
        this.f372970a = pVar;
        this.f372971b = wifiP2pDevice;
    }

    @Override // android.net.wifi.p2p.WifiP2pManager.ConnectionInfoListener
    public final void onConnectionInfoAvailable(WifiP2pInfo wifiP2pInfo) {
        if ((wifiP2pInfo != null ? wifiP2pInfo.groupOwnerAddress : null) == null) {
            m2.e("MicroMsg.WifiDirectCore", "Connect onSuccess:info is null " + wifiP2pInfo, null);
            return;
        }
        p pVar = this.f372970a;
        if (pVar != null) {
            String hostAddress = wifiP2pInfo.groupOwnerAddress.getHostAddress();
            String deviceAddress = this.f372971b.deviceAddress;
            o.f(deviceAddress, "deviceAddress");
        }
        m2.j("MicroMsg.WifiDirectCore", "Connect onSuccess:" + wifiP2pInfo + " hostAddress:" + wifiP2pInfo.groupOwnerAddress.getHostAddress(), null);
    }
}
