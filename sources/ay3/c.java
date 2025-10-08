package ay3;

import com.tencent.mm.autogen.mmdata.rpt.SnsCoverReportStruct;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import di5.q;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import oh5.f0;
import pw3.x0;
import wk5.i0;

/* loaded from: classes4.dex */
public final class c extends vh5.l implements q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f10332d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f10333e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m f10334f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(long j16, m mVar, Continuation continuation) {
        super(3, continuation);
        this.f10333e = j16;
        this.f10334f = mVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel$updateUserCoverFromDetail$1$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel$updateUserCoverFromDetail$1$2");
        c cVar = new c(this.f10333e, this.f10334f, (Continuation) obj3);
        cVar.f10332d = (Throwable) obj2;
        f0 f0Var = f0.f319900a;
        cVar.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel$updateUserCoverFromDetail$1$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel$updateUserCoverFromDetail$1$2");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel$updateUserCoverFromDetail$1$2");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Throwable th6 = (Throwable) this.f10332d;
        boolean z16 = th6 instanceof by3.b;
        long j16 = this.f10333e;
        if (z16) {
            by3.b bVar = (by3.b) th6;
            bVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getErrorCode", "com.tencent.mm.plugin.sns.storage.cover.cgi.SnsCgi$CgiException");
            SnsMethodCalculate.markEndTimeMs("getErrorCode", "com.tencent.mm.plugin.sns.storage.cover.cgi.SnsCgi$CgiException");
            String message = th6.getMessage();
            SnsMethodCalculate.markStartTimeMs("reportGetFeedDetailError", "com.tencent.mm.plugin.sns.cover.report.SnsCoverReporter");
            SnsCoverReportStruct snsCoverReportStruct = new SnsCoverReportStruct();
            snsCoverReportStruct.f57599d = 6;
            snsCoverReportStruct.p(i0.t("snsObjId:" + x0.t0(j16) + ";errorMsg:" + message, ",", ";", false, 4, null));
            snsCoverReportStruct.f57609n = bVar.f18655d;
            snsCoverReportStruct.k();
            SnsMethodCalculate.markEndTimeMs("reportGetFeedDetailError", "com.tencent.mm.plugin.sns.cover.report.SnsCoverReporter");
        }
        m2.n(m.A3(this.f10334f), th6, "GetSnsObjectDetailCgi error id:" + j16, new Object[0]);
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel$updateUserCoverFromDetail$1$2");
        return f0Var;
    }
}
