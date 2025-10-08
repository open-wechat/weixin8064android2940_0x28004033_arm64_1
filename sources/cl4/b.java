package cl4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import com.tencent.wevision2.modules.ocr.PaymentCodeDetector;
import com.tencent.wevision2.modules.ocr.Reporter;
import com.tencent.wevision2.modules.ocr.TextRecognizer;
import oh5.g;
import oh5.h;
import ql3.f;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public TextRecognizer f25031a;

    /* renamed from: b, reason: collision with root package name */
    public PaymentCodeDetector f25032b;

    /* renamed from: c, reason: collision with root package name */
    public Reporter f25033c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f25034d = new Object();

    /* renamed from: e, reason: collision with root package name */
    public final g f25035e = h.a(a.f25030d);

    public final boolean a(String str) {
        return !(str == null || str.length() == 0) && w6.k(str);
    }

    public final void b() {
        Reporter reporter = this.f25033c;
        if (reporter != null) {
            String strPurgeData = reporter.purgeData();
            if (strPurgeData == null || strPurgeData.length() == 0) {
                m2.j("MicroMsg.ScanCodeOcrClsManager", "Nothing to report to 28950", null);
                return;
            }
            f.INSTANCE.kvStat(28950, "Cpu,INT8," + strPurgeData + ",2");
        }
    }
}
