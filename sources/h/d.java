package h;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;

/* loaded from: classes11.dex */
public class d extends ConnectivityManager.NetworkCallback {

    /* renamed from: a */
    public final /* synthetic */ Context f257185a;

    /* renamed from: b */
    public final /* synthetic */ e f257186b;

    public d(e eVar, Context context) {
        this.f257186b = eVar;
        this.f257185a = context;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        super.onAvailable(network);
        g.b.b("Network onAvailable(%s)", network);
        this.f257186b.a(this.f257185a);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        super.onCapabilitiesChanged(network, networkCapabilities);
        g.b.b("Network onCapabilitiesChanged(%s)", network);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        super.onLinkPropertiesChanged(network, linkProperties);
        g.b.b("Network onLinkPropertiesChanged(%s)", network);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLosing(Network network, int i16) {
        super.onLosing(network, i16);
        g.b.b("Network onLosing(%s)", network);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        super.onLost(network);
        g.b.b("Network onLost(%s)", network);
        this.f257186b.a(this.f257185a);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onUnavailable() {
        super.onUnavailable();
        g.b.b("Network onUnavailable", new Object[0]);
    }
}
