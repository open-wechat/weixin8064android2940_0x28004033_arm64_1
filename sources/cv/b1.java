package cv;

/* loaded from: classes.dex */
public final class b1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final b1 f206184d = new b1();

    public b1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Boolean boolValueOf = Boolean.valueOf(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_biz_manual_move_digest_msg_to_first, 1) == 1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizFlutterInstantsHelper", "manualMoveDigestMsg " + boolValueOf.booleanValue(), null);
        return boolValueOf;
    }
}
