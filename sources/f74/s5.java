package f74;

/* loaded from: classes.dex */
public final class s5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final s5 f226970d = new s5();

    public s5() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Boolean boolValueOf = Boolean.valueOf(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_ting_report_audio_panel_show, 1) == 1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingReportService", "tingConfig reportAudioTaskBarShow " + boolValueOf.booleanValue(), null);
        return boolValueOf;
    }
}
