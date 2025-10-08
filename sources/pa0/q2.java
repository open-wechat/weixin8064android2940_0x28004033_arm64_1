package pa0;

/* loaded from: classes.dex */
public final class q2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final q2 f326054d = new q2();

    public q2() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_ting_music_play_app_android_v2, 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingEntryConfigService", "tingConfig enableTingMusicPlayApp: " + iSa, null);
        return Boolean.valueOf(iSa == 1);
    }
}
