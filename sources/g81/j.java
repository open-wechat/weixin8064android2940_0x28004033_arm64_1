package g81;

import android.net.ConnectivityManager;
import android.net.Network;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.h0;

/* loaded from: classes11.dex */
public final class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Network f236710d;

    /* renamed from: e */
    public final /* synthetic */ h0 f236711e;

    /* renamed from: f */
    public final /* synthetic */ h0 f236712f;

    /* renamed from: g */
    public final /* synthetic */ m f236713g;

    /* renamed from: h */
    public final /* synthetic */ ConnectivityManager f236714h;

    /* renamed from: i */
    public final /* synthetic */ l f236715i;

    public j(Network network, h0 h0Var, h0 h0Var2, m mVar, ConnectivityManager connectivityManager, l lVar) {
        this.f236710d = network;
        this.f236711e = h0Var;
        this.f236712f = h0Var2;
        this.f236713g = mVar;
        this.f236714h = connectivityManager;
        this.f236715i = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("MicroMsg.AppBrand.WifiConnector29Impl", "onLost, network: " + this.f236710d + ", timeout", null);
        de5.c cVar = (de5.c) this.f236711e.f292782d;
        if (cVar != null) {
            cVar.cancel(true);
        }
        f81.d.c((f81.c) this.f236712f.f292782d);
        g.c(this.f236713g, null, 1, null);
        ConnectivityManager connectivityManager = this.f236714h;
        connectivityManager.bindProcessToNetwork(null);
        connectivityManager.unregisterNetworkCallback(this.f236715i);
    }
}
