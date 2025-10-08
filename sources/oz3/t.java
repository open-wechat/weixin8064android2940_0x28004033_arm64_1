package oz3;

import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import nt0.b2;
import oh5.f0;

/* loaded from: classes4.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ u f323525d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(u uVar, Continuation continuation) {
        super(2, continuation);
        this.f323525d = uVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.report.Report12076$onCreate$1");
        t tVar = new t(this.f323525d, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.report.Report12076$onCreate$1");
        return tVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.report.Report12076$onCreate$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.report.Report12076$onCreate$1");
        t tVar = (t) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        tVar.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.report.Report12076$onCreate$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.report.Report12076$onCreate$1");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.report.Report12076$onCreate$1");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        SnsMethodCalculate.markStartTimeMs("access$initFirstFeedId", "com.tencent.mm.plugin.sns.ui.improve.report.Report12076");
        u uVar = this.f323525d;
        uVar.getClass();
        SnsMethodCalculate.markStartTimeMs("initFirstFeedId", "com.tencent.mm.plugin.sns.ui.improve.report.Report12076");
        uVar.f323527f = l4.ic().m3(0L, 1, true);
        SnsMethodCalculate.markEndTimeMs("initFirstFeedId", "com.tencent.mm.plugin.sns.ui.improve.report.Report12076");
        SnsMethodCalculate.markEndTimeMs("access$initFirstFeedId", "com.tencent.mm.plugin.sns.ui.improve.report.Report12076");
        int iN = b2.n();
        SnsMethodCalculate.markStartTimeMs("access$setContactCount$cp", "com.tencent.mm.plugin.sns.ui.improve.report.Report12076");
        u.f323526m = iN;
        SnsMethodCalculate.markEndTimeMs("access$setContactCount$cp", "com.tencent.mm.plugin.sns.ui.improve.report.Report12076");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.report.Report12076$onCreate$1");
        return f0Var;
    }
}
