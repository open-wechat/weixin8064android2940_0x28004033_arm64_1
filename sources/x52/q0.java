package x52;

/* loaded from: classes6.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final q0 f420655d = new q0();

    public q0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(-1, "client_max_cache_time", null);
        aVar.a("FINDER_LIVE_SQUARE_MAX_CACHE_TIME", ph5.c0.i(5, 30, 60, 120, -1), ph5.c0.i("5s", "30s", "60s", "120s", "\u9ed8\u8ba4(-1)"));
        return aVar;
    }
}
