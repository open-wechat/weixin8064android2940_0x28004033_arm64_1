package ay3;

import com.tencent.mm.autogen.mmdata.rpt.SnsCoverReportStruct;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.r;
import oh5.f0;
import wk5.i0;
import wq4.rw5;
import yy0.j1;

/* loaded from: classes4.dex */
public final class b extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f10328d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f10329e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f10330f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m f10331g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(long j16, m mVar, Continuation continuation) {
        super(2, continuation);
        this.f10330f = j16;
        this.f10331g = mVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel$updateUserCoverFromDetail$1$1");
        b bVar = new b(this.f10330f, this.f10331g, continuation);
        bVar.f10329e = obj;
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel$updateUserCoverFromDetail$1$1");
        return bVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel$updateUserCoverFromDetail$1$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel$updateUserCoverFromDetail$1$1");
        Object objInvokeSuspend = ((b) create((kotlinx.coroutines.flow.k) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel$updateUserCoverFromDetail$1$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel$updateUserCoverFromDetail$1$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.flow.k kVar;
        Object objI;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel$updateUserCoverFromDetail$1$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f10328d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kVar = (kotlinx.coroutines.flow.k) this.f10329e;
            by3.a aVar2 = new by3.a(this.f10330f);
            this.f10329e = kVar;
            this.f10328d = 1;
            SnsMethodCalculate.markStartTimeMs("await", "com.tencent.mm.plugin.sns.storage.cover.cgi.SnsCgi");
            r rVar = new r(uh5.f.b(this), 1);
            rVar.j();
            ma5.g gVarJ = aVar2.j();
            gVarJ.K(new by3.d(aVar2, rVar));
            rVar.l(new by3.c(gVarJ));
            objI = rVar.i();
            SnsMethodCalculate.markEndTimeMs("await", "com.tencent.mm.plugin.sns.storage.cover.cgi.SnsCgi");
            if (objI == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel$updateUserCoverFromDetail$1$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel$updateUserCoverFromDetail$1$1");
                    throw illegalStateException;
                }
                ResultKt.throwOnFailure(obj);
                m2.j(m.A3(this.f10331g), "updateUserCoverFromDetail emit resp", null);
                f0 f0Var = f0.f319900a;
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel$updateUserCoverFromDetail$1$1");
                return f0Var;
            }
            kVar = (kotlinx.coroutines.flow.k) this.f10329e;
            ResultKt.throwOnFailure(obj);
            objI = obj;
        }
        rw5 rw5Var = (rw5) objI;
        SnsObject snsObject = rw5Var.f409367d;
        SnsMethodCalculate.markStartTimeMs("reportGetFeedDetail", "com.tencent.mm.plugin.sns.cover.report.SnsCoverReporter");
        if (snsObject == null) {
            SnsMethodCalculate.markEndTimeMs("reportGetFeedDetail", "com.tencent.mm.plugin.sns.cover.report.SnsCoverReporter");
        } else {
            SnsCoverReportStruct snsCoverReportStruct = new SnsCoverReportStruct();
            String strF = j1.f(snsObject.ObjectDesc);
            snsCoverReportStruct.f57599d = 6;
            snsCoverReportStruct.f57601f = snsCoverReportStruct.b("UserName", snsObject.Username, true);
            snsCoverReportStruct.p(i0.t("xmlString:" + strF, ",", ";", false, 4, null));
            snsCoverReportStruct.f57609n = 0;
            snsCoverReportStruct.k();
            SnsMethodCalculate.markEndTimeMs("reportGetFeedDetail", "com.tencent.mm.plugin.sns.cover.report.SnsCoverReporter");
        }
        SnsObject Object = rw5Var.f409367d;
        o.f(Object, "Object");
        this.f10329e = null;
        this.f10328d = 2;
        if (kVar.emit(Object, this) == aVar) {
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel$updateUserCoverFromDetail$1$1");
            return aVar;
        }
        m2.j(m.A3(this.f10331g), "updateUserCoverFromDetail emit resp", null);
        f0 f0Var2 = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel$updateUserCoverFromDetail$1$1");
        return f0Var2;
    }
}
