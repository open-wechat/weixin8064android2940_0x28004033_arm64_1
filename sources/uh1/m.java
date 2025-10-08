package uh1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.net.wifi.p2p.WifiP2pConfig;
import android.net.wifi.p2p.WifiP2pDevice;
import android.net.wifi.p2p.WifiP2pManager;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class m {

    /* renamed from: l, reason: collision with root package name */
    public static final c f372978l = new c(null);

    /* renamed from: a, reason: collision with root package name */
    public final Context f372979a;

    /* renamed from: b, reason: collision with root package name */
    public final WifiP2pManager f372980b;

    /* renamed from: c, reason: collision with root package name */
    public final WifiP2pManager.Channel f372981c;

    /* renamed from: d, reason: collision with root package name */
    public final IntentFilter f372982d;

    /* renamed from: e, reason: collision with root package name */
    public BroadcastReceiver f372983e;

    /* renamed from: f, reason: collision with root package name */
    public WifiP2pDevice f372984f;

    /* renamed from: g, reason: collision with root package name */
    public a f372985g;

    /* renamed from: h, reason: collision with root package name */
    public int f372986h;

    /* renamed from: i, reason: collision with root package name */
    public String f372987i;

    /* renamed from: j, reason: collision with root package name */
    public String f372988j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f372989k;

    public m(Context context) {
        o.g(context, "context");
        this.f372979a = context;
        Object systemService = context.getSystemService("wifip2p");
        o.e(systemService, "null cannot be cast to non-null type android.net.wifi.p2p.WifiP2pManager");
        WifiP2pManager wifiP2pManager = (WifiP2pManager) systemService;
        this.f372980b = wifiP2pManager;
        this.f372982d = new IntentFilter();
        this.f372987i = "";
        WifiP2pManager.Channel channelInitialize = wifiP2pManager.initialize(context, context.getMainLooper(), new b(this));
        o.f(channelInitialize, "initialize(...)");
        this.f372981c = channelInitialize;
    }

    public final void a(WifiP2pDevice device, p pVar) {
        o.g(device, "device");
        if (f372978l.a(this.f372979a)) {
            String str = device.deviceAddress;
            WifiP2pDevice wifiP2pDevice = this.f372984f;
            if (str.equals(wifiP2pDevice != null ? wifiP2pDevice.deviceAddress : null)) {
                m2.e("MicroMsg.WifiDirectCore", "Connect failed with same deviceName:" + device.deviceName + " deviceAddress:" + device.deviceAddress, null);
                return;
            }
            WifiP2pConfig wifiP2pConfig = new WifiP2pConfig();
            wifiP2pConfig.groupOwnerIntent = 15;
            wifiP2pConfig.deviceAddress = device.deviceAddress;
            wifiP2pConfig.wps.setup = 0;
            m2.j("MicroMsg.WifiDirectCore", "Connect deviceName:" + device.deviceName, null);
            this.f372980b.connect(this.f372981c, wifiP2pConfig, new f(this, device, pVar));
        }
    }

    public final void b() {
        this.f372986h = 0;
        h hVar = new h();
        WifiP2pManager wifiP2pManager = this.f372980b;
        WifiP2pManager.Channel channel = this.f372981c;
        wifiP2pManager.cancelConnect(channel, hVar);
        wifiP2pManager.stopPeerDiscovery(channel, new i());
        BroadcastReceiver broadcastReceiver = this.f372983e;
        if (broadcastReceiver != null) {
            this.f372979a.unregisterReceiver(broadcastReceiver);
        }
        this.f372984f = null;
        this.f372987i = "";
        wifiP2pManager.removeGroup(channel, new j(null));
        m2.j("MicroMsg.WifiDirectCore", "wifi-direct finish", null);
    }
}
