package ia1;

import android.net.NetworkRequest;

/* loaded from: classes11.dex */
public final class r1 extends y1 {

    /* renamed from: h, reason: collision with root package name */
    public static final r1 f268852h = new r1();

    /* renamed from: i, reason: collision with root package name */
    public static final NetworkRequest f268853i;

    static {
        NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addTransportType(1).build();
        kotlin.jvm.internal.o.f(networkRequestBuild, "build(...)");
        f268853i = networkRequestBuild;
    }

    public r1() {
        super(null);
    }

    @Override // ia1.y1
    public NetworkRequest a() {
        return f268853i;
    }
}
