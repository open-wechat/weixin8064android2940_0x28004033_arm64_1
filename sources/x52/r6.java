package x52;

/* loaded from: classes6.dex */
public final class r6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final r6 f420683d = new r6();

    public r6() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(15, "\u89c6\u9891\u53f7\u76f4\u64ad\u5386\u53f2\u591a\u5c11\u7684\u505c\u7559\u65f6\u957f\u80fd\u52a0\u5165\u5230\u5386\u53f2\u5217\u8868(ms)", null);
        o32.g.d(aVar, iw1.d0.clicfg_finder_live_expire_watch_history_duration, false, 2, null);
        aVar.a("FINDER_LIVE_EXPIRE_WATCH_HISTORY_DURATION", ph5.c0.i(5, 15, 30), ph5.c0.i("5s", "15s", "30s"));
        return aVar;
    }
}
