package md2;

/* loaded from: classes13.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ kotlin.jvm.internal.c0 f303946d;

    /* renamed from: e */
    public final /* synthetic */ long f303947e;

    /* renamed from: f */
    public final /* synthetic */ String f303948f;

    /* renamed from: g */
    public final /* synthetic */ d f303949g;

    /* renamed from: h */
    public final /* synthetic */ kotlinx.coroutines.q f303950h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(kotlin.jvm.internal.c0 c0Var, long j16, String str, d dVar, kotlinx.coroutines.q qVar) {
        super(0);
        this.f303946d = c0Var;
        this.f303947e = j16;
        this.f303948f = str;
        this.f303949g = dVar;
        this.f303950h = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        long jT = rg0.j1.u().d().t(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_PERMISSION_DIALOG_SHOWTIME_LONG_SYNC, 0L);
        kotlin.jvm.internal.c0 c0Var = this.f303946d;
        if (!c0Var.f292771d && jT <= this.f303947e) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCoroutineUtil", "onQuickCheck", null);
            ah0.z.a(np2.b.f313277b, this.f303948f + "_notshow_quickcheck", false, null, null, false, false, null, 124, null);
            ((g70.f) ((h70.i) bv4.n0.c(h70.i.class))).Ba(this.f303949g);
            e.a(c0Var, this.f303950h, new com.tencent.mm.plugin.finder.assist.v0(null));
        }
        return oh5.f0.f319900a;
    }
}
