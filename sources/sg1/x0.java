package sg1;

import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public final class x0 implements com.tencent.wechat.aff.migration.h {

    /* renamed from: a, reason: collision with root package name */
    public final String f355972a = "MM.Mig.MigrationPlatformImpl";

    /* renamed from: b, reason: collision with root package name */
    public com.tencent.wechat.aff.migration.g f355973b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f355974c;

    public x0() {
        try {
            m2.s("MM.Mig.MigrationPlatformImpl", "Try to register network listener", null);
            a();
        } catch (Exception e16) {
            m2.s(this.f355972a, "Fail to register network listener, e=" + e16, null);
        }
    }

    public final void a() {
        u0 u0Var = new u0(new w0(this));
        Object systemService = a3.f181960a.getSystemService("connectivity");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ((ConnectivityManager) systemService).registerNetworkCallback(new NetworkRequest.Builder().addTransportType(0).addTransportType(1).addTransportType(6).build(), u0Var);
    }
}
