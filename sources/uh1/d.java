package uh1;

import android.net.wifi.p2p.WifiP2pDevice;
import android.net.wifi.p2p.WifiP2pManager;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;

/* loaded from: classes14.dex */
public final class d implements WifiP2pManager.ActionListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f372967a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WifiP2pDevice f372968b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f372969c;

    public d(m mVar, WifiP2pDevice wifiP2pDevice, p pVar) {
        this.f372967a = mVar;
        this.f372968b = wifiP2pDevice;
        this.f372969c = pVar;
    }

    @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
    public void onFailure(int i16) {
        m2.e("MicroMsg.WifiDirectCore", "cancelConnect initiated", null);
    }

    @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
    public void onSuccess() {
        m2.j("MicroMsg.WifiDirectCore", "cancelConnect initiated", null);
        this.f372967a.a(this.f372968b, this.f372969c);
    }
}
