package go3;

import com.tencent.mm.repairer.config.scan.RepairerConfigScanEnableReverseCls;

/* loaded from: classes.dex */
public final class x1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final x1 f255075d = new x1();

    public x1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        int iTa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigScanEnableReverseCls());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanDebugUtil", "scanConfig enableQBarReverseCls: " + iTa, null);
        return Boolean.valueOf(iTa == 1);
    }
}
