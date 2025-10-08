package cv;

/* loaded from: classes.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final j0 f206245d = new j0();

    public j0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Boolean boolValueOf = Boolean.valueOf(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_magic_brandservice_rec_ad, 1) == 1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizFlutterDynamicCardHelper", "openAdRecBrandServiceCard," + boolValueOf.booleanValue(), null);
        return boolValueOf;
    }
}
