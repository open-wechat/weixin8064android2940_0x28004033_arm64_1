package g81;

import android.net.ConnectivityManager;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.h0;

/* loaded from: classes11.dex */
public final class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h0 f236716d;

    /* renamed from: e */
    public final /* synthetic */ h0 f236717e;

    /* renamed from: f */
    public final /* synthetic */ ConnectivityManager f236718f;

    /* renamed from: g */
    public final /* synthetic */ l f236719g;

    /* renamed from: h */
    public final /* synthetic */ m f236720h;

    public k(h0 h0Var, h0 h0Var2, ConnectivityManager connectivityManager, l lVar, m mVar) {
        this.f236716d = h0Var;
        this.f236717e = h0Var2;
        this.f236718f = connectivityManager;
        this.f236719g = lVar;
        this.f236720h = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("MicroMsg.AppBrand.WifiConnector29Impl", "onUnavailable, timeout", null);
        de5.c cVar = (de5.c) this.f236716d.f292782d;
        if (cVar != null) {
            cVar.cancel(true);
        }
        f81.d.c((f81.c) this.f236717e.f292782d);
        this.f236718f.unregisterNetworkCallback(this.f236719g);
        g.c(this.f236720h, null, 1, null);
    }
}
