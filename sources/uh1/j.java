package uh1;

import android.net.wifi.p2p.WifiP2pManager;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes5.dex */
public final class j implements WifiP2pManager.ActionListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f372975a;

    public j(di5.l lVar) {
        this.f372975a = lVar;
    }

    @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
    public void onFailure(int i16) {
        di5.l lVar = this.f372975a;
        if (lVar != null) {
        }
        m2.e("MicroMsg.WifiDirectCore", "removeGroup faile reason: " + i16, null);
    }

    @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
    public void onSuccess() {
        di5.l lVar = this.f372975a;
        if (lVar != null) {
        }
        m2.j("MicroMsg.WifiDirectCore", "removeGroup onSuccess", null);
    }
}
