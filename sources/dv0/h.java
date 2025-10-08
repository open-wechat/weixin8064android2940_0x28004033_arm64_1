package dv0;

import com.tencent.mm.autogen.mmdata.rpt.DoCmdErrorReportStruct;
import wq4.b20;
import wq4.kh0;

/* loaded from: classes4.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b20 f216326d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kh0 f216327e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f216328f;

    public h(b20 b20Var, kh0 kh0Var, String str) {
        this.f216326d = b20Var;
        this.f216327e = kh0Var;
        this.f216328f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DoCmdErrorReportStruct doCmdErrorReportStruct = new DoCmdErrorReportStruct();
        doCmdErrorReportStruct.f53133f = this.f216326d.f395256d;
        kh0 kh0Var = this.f216327e;
        doCmdErrorReportStruct.f53132e = doCmdErrorReportStruct.b("reversion", kh0Var.f403125f, true);
        doCmdErrorReportStruct.f53134g = kh0Var.f403126g;
        doCmdErrorReportStruct.f53135h = kh0Var.f403128i;
        doCmdErrorReportStruct.f53131d = doCmdErrorReportStruct.b("wholeStack", this.f216328f, true);
        doCmdErrorReportStruct.f53136i = kh0Var.f403129m;
        doCmdErrorReportStruct.k();
    }
}
