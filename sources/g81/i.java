package g81;

import android.net.ConnectivityManager;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.h0;

/* loaded from: classes11.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f236704d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f236705e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f236706f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ConnectivityManager f236707g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ l f236708h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ m f236709i;

    public i(h0 h0Var, h0 h0Var2, h0 h0Var3, ConnectivityManager connectivityManager, l lVar, m mVar) {
        this.f236704d = h0Var;
        this.f236705e = h0Var2;
        this.f236706f = h0Var3;
        this.f236707g = connectivityManager;
        this.f236708h = lVar;
        this.f236709i = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("MicroMsg.AppBrand.WifiConnector29Impl", "timeout", null);
        de5.c cVar = (de5.c) this.f236704d.f292782d;
        if (cVar != null) {
            cVar.cancel(true);
        }
        de5.c cVar2 = (de5.c) this.f236705e.f292782d;
        if (cVar2 != null) {
            cVar2.cancel(true);
        }
        f81.d.c((f81.c) this.f236706f.f292782d);
        this.f236707g.unregisterNetworkCallback(this.f236708h);
        this.f236709i.b("fail to connect wifi:time out");
    }
}
