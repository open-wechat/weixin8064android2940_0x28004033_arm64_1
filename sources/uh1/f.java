package uh1;

import android.net.wifi.p2p.WifiP2pDevice;
import android.net.wifi.p2p.WifiP2pManager;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;

/* loaded from: classes14.dex */
public final class f implements WifiP2pManager.ActionListener {

    /* renamed from: a */
    public final /* synthetic */ m f372972a;

    /* renamed from: b */
    public final /* synthetic */ WifiP2pDevice f372973b;

    /* renamed from: c */
    public final /* synthetic */ p f372974c;

    public f(m mVar, WifiP2pDevice wifiP2pDevice, p pVar) {
        this.f372972a = mVar;
        this.f372973b = wifiP2pDevice;
        this.f372974c = pVar;
    }

    @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
    public void onFailure(int i16) {
        WifiP2pDevice wifiP2pDevice = this.f372973b;
        String str = wifiP2pDevice.deviceAddress;
        m mVar = this.f372972a;
        WifiP2pDevice wifiP2pDevice2 = mVar.f372984f;
        if (str.equals(wifiP2pDevice2 != null ? wifiP2pDevice2.deviceAddress : null)) {
            mVar.f372984f = null;
        }
        m2.e("MicroMsg.WifiDirectCore", "Connect onFailure:" + wifiP2pDevice.deviceName + " reason:" + i16, null);
        if (i16 == 2) {
            int i17 = mVar.f372986h;
            mVar.f372986h = i17 + 1;
            if (i17 > 5) {
                return;
            }
            mVar.f372980b.cancelConnect(mVar.f372981c, new d(mVar, wifiP2pDevice, this.f372974c));
        }
    }

    @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
    public void onSuccess() {
        m mVar = this.f372972a;
        WifiP2pDevice wifiP2pDevice = this.f372973b;
        mVar.f372984f = wifiP2pDevice;
        mVar.f372980b.requestConnectionInfo(mVar.f372981c, new e(this.f372974c, wifiP2pDevice));
        m2.j("MicroMsg.WifiDirectCore", "Connect onSuccess:" + wifiP2pDevice.deviceName, null);
    }
}
