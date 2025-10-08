package sn3;

import com.tencent.mm.modelbase.i;
import com.tencent.mm.modelbase.l;
import kotlin.jvm.internal.o;
import un3.e;
import wq4.ji5;
import wq4.ki5;

/* loaded from: classes7.dex */
public final class a extends i {
    public a(e ocrReportRequest, oe0.a aVar) {
        String str;
        o.g(ocrReportRequest, "ocrReportRequest");
        l lVar = new l();
        lVar.f66576c = "/cgi-bin/micromsg-bin/scan_qrcode_event_report_cgi";
        lVar.f66577d = 8887;
        lVar.f66575b = new ki5();
        ji5 ji5Var = new ji5();
        ji5Var.f402407e = ocrReportRequest.f374417a;
        ji5Var.f402410h = ocrReportRequest.f374419c;
        ji5Var.f402406d = ocrReportRequest.f374420d;
        ji5Var.f402411i = (aVar == null || (str = aVar.f318872a) == null) ? "" : str;
        ji5Var.f402412m = aVar != null ? aVar.f318873b : -1;
        ji5Var.f402413n = (aVar != null ? Float.valueOf(aVar.f318874c) : 0).toString();
        ji5Var.f402414o = aVar != null ? aVar.f318875d : -1;
        ji5Var.f402415p = (aVar != null ? Float.valueOf(aVar.f318876e) : 0).toString();
        String str2 = ocrReportRequest.f374422f;
        ji5Var.f402409g = str2 != null ? str2 : "";
        ji5Var.f402408f = ocrReportRequest.f374418b;
        lVar.f66574a = ji5Var;
        k(lVar.a());
    }
}
