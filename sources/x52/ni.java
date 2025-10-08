package x52;

/* loaded from: classes6.dex */
public final class ni extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final ni f420398d = new ni();

    public ni() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(300, "\u76f4\u64adurl\u63d0\u524dDNS\u89e3\u6790\u65f6\u95f4\u95f4\u9694(s)", null);
        aVar.a("FINDER_LIVE_URL_DNS_PRELOAD_INTERVAL", ph5.c0.i(300, 60, 10), ph5.c0.i("5min", "60s", "10s"));
        o32.g.d(aVar, iw1.c0.clicfg_finder_live_url_dns_preload_interval_sec, false, 2, null);
        return aVar;
    }
}
