package h05;

import com.tencent.mm.autogen.mmdata.rpt.MvvmOptimizeReportStruct;
import com.tencent.mm.sdk.platformtools.x8;
import nt0.kc;

/* loaded from: classes.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    public long f257284a;

    /* renamed from: b, reason: collision with root package name */
    public String f257285b = "";

    /* renamed from: c, reason: collision with root package name */
    public String f257286c = "";

    public final void a() {
        if (x8.K0(this.f257286c)) {
            return;
        }
        MvvmOptimizeReportStruct mvvmOptimizeReportStruct = new MvvmOptimizeReportStruct();
        mvvmOptimizeReportStruct.f56710d = mvvmOptimizeReportStruct.b("Type", this.f257285b, true);
        mvvmOptimizeReportStruct.f56711e = mvvmOptimizeReportStruct.b("SessionId", this.f257286c, true);
        mvvmOptimizeReportStruct.f56713g = 0L;
        mvvmOptimizeReportStruct.f56712f = kc.c() - this.f257284a;
        mvvmOptimizeReportStruct.k();
        mvvmOptimizeReportStruct.o();
        this.f257286c = "";
    }
}
