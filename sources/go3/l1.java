package go3;

/* loaded from: classes.dex */
public final class l1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final l1 f254934d = new l1();

    public l1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Integer numValueOf = Integer.valueOf(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_scan_camera_task_wx_thread_tag_max_num, 5));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanCameraThreadPoolManager", "scanConfig threadTagMaxNum " + numValueOf.intValue(), null);
        return numValueOf;
    }
}
