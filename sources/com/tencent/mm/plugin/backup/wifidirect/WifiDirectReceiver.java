package com.tencent.mm.plugin.backup.wifidirect;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.NetworkInfo;
import android.net.wifi.p2p.WifiP2pDevice;
import android.net.wifi.p2p.WifiP2pManager;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import u3.j;
import uh1.l;
import uh1.m;
import uh1.n;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/backup/wifidirect/WifiDirectReceiver;", "Landroid/content/BroadcastReceiver;", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes14.dex */
public final class WifiDirectReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final m f87556a;

    /* renamed from: b, reason: collision with root package name */
    public final WifiP2pManager f87557b;

    /* renamed from: c, reason: collision with root package name */
    public final WifiP2pManager.Channel f87558c;

    /* renamed from: d, reason: collision with root package name */
    public String f87559d;

    public WifiDirectReceiver(m wifiDirectCore, WifiP2pManager wifiP2pManager, WifiP2pManager.Channel channel) {
        o.g(wifiDirectCore, "wifiDirectCore");
        o.g(channel, "channel");
        this.f87556a = wifiDirectCore;
        this.f87557b = wifiP2pManager;
        this.f87558c = channel;
        this.f87559d = "";
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        WifiP2pDevice wifiP2pDevice;
        o.g(context, "context");
        o.g(intent, "intent");
        String action = intent.getAction();
        m2.j("MicroMsg.WifiDirectReceiver", "p2p action: " + action, null);
        if (action != null) {
            int iHashCode = action.hashCode();
            WifiP2pManager wifiP2pManager = this.f87557b;
            switch (iHashCode) {
                case -1772632330:
                    if (action.equals("android.net.wifi.p2p.CONNECTION_STATE_CHANGE") && wifiP2pManager != null) {
                        NetworkInfo networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo");
                        o.d(networkInfo);
                        if (!networkInfo.isConnected()) {
                            m2.j("MicroMsg.WifiDirectReceiver", "p2p networkInfo disconnect:%s", networkInfo.getReason());
                            break;
                        } else {
                            wifiP2pManager.requestConnectionInfo(this.f87558c, new n(this));
                            break;
                        }
                    }
                    break;
                case -1566767901:
                    if (action.equals("android.net.wifi.p2p.THIS_DEVICE_CHANGED") && (wifiP2pDevice = (WifiP2pDevice) intent.getParcelableExtra("wifiP2pDevice")) != null) {
                        String deviceName = wifiP2pDevice.deviceName;
                        o.f(deviceName, "deviceName");
                        this.f87559d = deviceName;
                        m2.j("MicroMsg.WifiDirectReceiver", "p2p deivceName:%s, deviceAddress:%s, isGroupOwner:%b, status:%d ", wifiP2pDevice.deviceName, wifiP2pDevice.deviceAddress, Boolean.valueOf(wifiP2pDevice.isGroupOwner()), Integer.valueOf(wifiP2pDevice.status));
                        break;
                    }
                    break;
                case -1394739139:
                    if (action.equals("android.net.wifi.p2p.PEERS_CHANGED") && wifiP2pManager != null) {
                        m mVar = this.f87556a;
                        Context context2 = mVar.f372979a;
                        o.g(context2, "context");
                        if (j.a(context2, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                            mVar.f372980b.requestPeers(mVar.f372981c, new l(mVar));
                            break;
                        }
                    }
                    break;
                case 1695662461:
                    if (action.equals("android.net.wifi.p2p.STATE_CHANGED")) {
                        int intExtra = intent.getIntExtra("wifi_p2p_state", -1);
                        Object[] objArr = new Object[2];
                        objArr[0] = Integer.valueOf(intExtra);
                        objArr[1] = Boolean.valueOf(intExtra == 2);
                        m2.j("MicroMsg.WifiDirectReceiver", "p2p state: %s, enable:%b", objArr);
                        break;
                    }
                    break;
            }
        }
    }
}
