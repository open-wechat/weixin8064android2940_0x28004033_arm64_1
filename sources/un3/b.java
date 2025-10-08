package un3;

import bv4.n0;
import com.tencent.mm.repairer.config.scan.RepairerConfigScanOcrReport;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import iw1.c0;
import iw1.e0;
import kotlin.jvm.internal.q;
import v55.c1;

/* loaded from: classes.dex */
public final class b extends q implements di5.a {

    /* renamed from: d */
    public static final b f374413d = new b();

    public b() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = false;
        if (((oy1.e) ((e0) n0.c(e0.class))).sa(c0.clicfg_scan_code_enable_ocr_report_for_all, 0) == 1 || c1.f378898a.h(new RepairerConfigScanOcrReport(), 0) == 1) {
            z16 = true;
        } else {
            String str = z.f182616a;
        }
        Boolean boolValueOf = Boolean.valueOf(z16);
        m2.j("MicroMsg.ScanCodeOcrNormalReporter", "enableScanCodeOcrNormalReport " + boolValueOf.booleanValue(), null);
        return boolValueOf;
    }
}
