package uh1;

import android.net.wifi.p2p.WifiP2pManager;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public final class b implements WifiP2pManager.ChannelListener {

    /* renamed from: a */
    public final /* synthetic */ m f372966a;

    public b(m mVar) {
        this.f372966a = mVar;
    }

    @Override // android.net.wifi.p2p.WifiP2pManager.ChannelListener
    public final void onChannelDisconnected() {
        m2.e("MicroMsg.WifiDirectCore", "mChannel onChannelDisconnected", null);
        m mVar = this.f372966a;
        mVar.getClass();
        mVar.f372987i = "";
    }
}
