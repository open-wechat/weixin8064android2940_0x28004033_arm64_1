package xs0;

import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.MaasAITemplateMakeReportStruct;
import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class b1 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f427292d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b2 f427293e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ os0.l f427294f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(b2 b2Var, os0.l lVar, Continuation continuation) {
        super(3, continuation);
        this.f427293e = b2Var;
        this.f427294f = lVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        b1 b1Var = new b1(this.f427293e, this.f427294f, (Continuation) obj3);
        b1Var.f427292d = (Throwable) obj2;
        oh5.f0 f0Var = oh5.f0.f319900a;
        b1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Template.TemplateControlUIC", (Throwable) this.f427292d, "maas error", new Object[0]);
        this.f427293e.T3().dismiss();
        MaasAITemplateMakeReportStruct maasAITemplateMakeReportStruct = zr0.a.f447198a;
        if (maasAITemplateMakeReportStruct != null) {
            maasAITemplateMakeReportStruct.f56106d = 2;
        }
        if (maasAITemplateMakeReportStruct != null) {
            maasAITemplateMakeReportStruct.f56114l = maasAITemplateMakeReportStruct.b("failReason", String.valueOf(4), true);
        }
        MaasAITemplateMakeReportStruct maasAITemplateMakeReportStruct2 = zr0.a.f447198a;
        if (maasAITemplateMakeReportStruct2 != null) {
            maasAITemplateMakeReportStruct2.k();
        }
        zr0.a.f447198a = null;
        ((MaasSdkUIC) this.f427294f).f4(R.string.m6j);
        return oh5.f0.f319900a;
    }
}
