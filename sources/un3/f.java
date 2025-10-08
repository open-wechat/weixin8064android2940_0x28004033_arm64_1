package un3;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import iw1.d0;
import iw1.e0;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class f extends q implements di5.a {

    /* renamed from: d */
    public static final f f374424d = new f();

    public f() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = false;
        if (((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_scan_code_enable_ocr_report_for_pay_code, 0) != 1) {
            String str = z.f182616a;
        } else {
            z16 = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z16);
        m2.j("MicroMsg.ScanPayCodeOcrReportReporter", "enablePayCodeOcrReport " + boolValueOf.booleanValue(), null);
        return boolValueOf;
    }
}
