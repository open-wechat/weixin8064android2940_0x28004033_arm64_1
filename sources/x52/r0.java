package x52;

/* loaded from: classes6.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final r0 f420677d = new r0();

    public r0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(-1, "client_samll_refresh_max_time", null);
        aVar.a("FINDER_LIVE_SQUARE_SMALL_CACHE_TIME", ph5.c0.i(10, 60, 120, 240, -1), ph5.c0.i("10s", "60s", "120s", "240s", "\u9ed8\u8ba4(-1)"));
        return aVar;
    }
}
