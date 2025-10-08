package ll;

import com.tencent.mm.autogen.mmdata.rpt.MsgRefactorReportStruct;
import com.tencent.mm.sdk.platformtools.z;

/* loaded from: classes7.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f298660d;

    public k(o oVar) {
        this.f298660d = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e eVar = new e(0, 0, 0, 7, null);
        ph5.h hVar = (ph5.h) j.f298659a;
        hVar.getClass();
        ph5.e eVar2 = new ph5.e(hVar);
        while (eVar2.hasNext()) {
            v55.m mVar = (v55.m) eVar2.next();
            if (mVar != v55.m.f378943p) {
                o oVar = this.f298660d;
                o.Ca(oVar, mVar, false, eVar);
                o.Ca(oVar, mVar, true, eVar);
            }
        }
        MsgRefactorReportStruct msgRefactorReportStruct = new MsgRefactorReportStruct();
        msgRefactorReportStruct.p("calc_c2c_media_info");
        msgRefactorReportStruct.q(z.f182620e);
        msgRefactorReportStruct.f56381n = eVar.f298650b;
        msgRefactorReportStruct.f56382o = eVar.f298649a;
        msgRefactorReportStruct.f56383p = eVar.f298651c;
        msgRefactorReportStruct.k();
    }
}
