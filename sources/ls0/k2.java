package ls0;

/* loaded from: classes10.dex */
public final class k2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final k2 f299740d = new k2();

    public k2() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16;
        qa5.k.a("xeffect_xlog");
        j2 j2Var = j2.f299712a;
        synchronized (s7.a.class) {
            z16 = s7.a.f352738a != null;
        }
        if (!z16) {
            com.tencent.maas.b bVar = new com.tencent.maas.b(j2Var);
            synchronized (s7.a.class) {
                if (s7.a.f352738a != null) {
                    throw new IllegalStateException("Cannot re-initialize NativeLoader.");
                }
                s7.a.f352738a = bVar;
            }
        }
        s7.a.a("linkid");
        s7.a.a("ilink_protobuf");
        s7.a.a("ilink2");
        s7.a.a("ilink_network");
        s7.a.a("owl");
        s7.a.a("mmskia");
        s7.a.a("xffmpeg");
        s7.a.a("WeVision");
        s7.a.a("MaasSDK");
        return Boolean.TRUE;
    }
}
