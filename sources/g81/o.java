package g81;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.h0;

/* loaded from: classes10.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f236733d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f236734e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g f236735f;

    public o(h0 h0Var, di5.a aVar, g gVar) {
        this.f236733d = h0Var;
        this.f236734e = aVar;
        this.f236735f = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("MicroMsg.AppBrand.WifiConnector29Impl", "tryKeepConnectedWifi, timeout", null);
        this.f236733d.f292782d = null;
        this.f236734e.invoke();
        this.f236735f.b("fail to connect wifi:time out");
    }
}
