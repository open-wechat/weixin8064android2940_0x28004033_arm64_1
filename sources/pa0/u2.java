package pa0;

/* loaded from: classes.dex */
public final class u2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final u2 f326080d = new u2();

    public u2() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Boolean boolValueOf = Boolean.valueOf(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_ting_enable_music_color_bg, 1) == 1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingEntryConfigService", "tingConfig openMusicItemColorBg: " + boolValueOf.booleanValue(), null);
        return boolValueOf;
    }
}
