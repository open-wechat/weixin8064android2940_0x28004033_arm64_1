package ia1;

import android.net.NetworkRequest;

/* loaded from: classes11.dex */
public final class q1 extends y1 {

    /* renamed from: h, reason: collision with root package name */
    public static final q1 f268824h = new q1();

    /* renamed from: i, reason: collision with root package name */
    public static final NetworkRequest f268825i;

    static {
        NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addCapability(12).addTransportType(0).build();
        kotlin.jvm.internal.o.f(networkRequestBuild, "build(...)");
        f268825i = networkRequestBuild;
    }

    public q1() {
        super(null);
    }

    @Override // ia1.y1
    public NetworkRequest a() {
        return f268825i;
    }
}
