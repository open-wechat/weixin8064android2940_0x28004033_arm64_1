package tn3;

import com.tencent.qbar.ScanIdentifyReportInfo;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import rd5.t0;
import un3.e;

/* loaded from: classes7.dex */
public final class c {

    /* renamed from: a */
    public static final g f366042a = h.a(b.f366041d);

    public static final void a(e request) {
        o.g(request, "request");
        ScanIdentifyReportInfo scanIdentifyReportInfo = request.f374423g;
        if (scanIdentifyReportInfo == null || !scanIdentifyReportInfo.a()) {
            return;
        }
        ((t0) t0.f344539d).h(new a(request), "MicroMsg.ScanCodeOcrHandler");
    }
}
