package g81;

import android.net.ConnectivityManager;
import android.net.Network;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.h0;
import rd5.t0;

/* loaded from: classes11.dex */
public final class l extends ConnectivityManager.NetworkCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h0 f236721a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h0 f236722b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h0 f236723c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f236724d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f236725e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ConnectivityManager f236726f;

    public l(h0 h0Var, h0 h0Var2, h0 h0Var3, h0 h0Var4, m mVar, ConnectivityManager connectivityManager, long j16) {
        this.f236721a = h0Var;
        this.f236722b = h0Var2;
        this.f236723c = h0Var3;
        this.f236724d = h0Var4;
        this.f236725e = mVar;
        this.f236726f = connectivityManager;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        kotlin.jvm.internal.o.g(network, "network");
        super.onAvailable(network);
        m2.j("MicroMsg.AppBrand.WifiConnector29Impl", "onAvailable, network: " + network, null);
        de5.c cVar = (de5.c) this.f236721a.f292782d;
        if (cVar != null) {
            cVar.cancel(true);
        }
        de5.c cVar2 = (de5.c) this.f236722b.f292782d;
        if (cVar2 != null) {
            cVar2.cancel(true);
        }
        de5.c cVar3 = (de5.c) this.f236723c.f292782d;
        if (cVar3 != null) {
            cVar3.cancel(true);
        }
        f81.d.c((f81.c) this.f236724d.f292782d);
        this.f236725e.a();
        m2.j("MicroMsg.AppBrand.WifiConnector29Impl", "onAvailable, success: " + this.f236726f.bindProcessToNetwork(network), null);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        kotlin.jvm.internal.o.g(network, "network");
        super.onLost(network);
        m2.j("MicroMsg.AppBrand.WifiConnector29Impl", "onLost, network: " + network, null);
        this.f236723c.f292782d = ((t0) t0.f344539d).j(new j(network, this.f236721a, this.f236724d, this.f236725e, this.f236726f, this), 3000L);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onUnavailable() {
        super.onUnavailable();
        m2.j("MicroMsg.AppBrand.WifiConnector29Impl", "onUnavailable", null);
        this.f236722b.f292782d = ((t0) t0.f344539d).j(new k(this.f236721a, this.f236724d, this.f236726f, this, this.f236725e), 3000L);
    }
}
