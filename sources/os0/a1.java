package os0;

import com.tencent.mm.autogen.mmdata.rpt.MaasRecommendReportStruct;
import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import ls0.l7;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class a1 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f321792d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f321793e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f321794f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f321795g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(MaasSdkUIC maasSdkUIC, String str, String str2, Continuation continuation) {
        super(3, continuation);
        this.f321793e = maasSdkUIC;
        this.f321794f = str;
        this.f321795g = str2;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws JSONException {
        String str = this.f321795g;
        a1 a1Var = new a1(this.f321793e, this.f321794f, str, (Continuation) obj3);
        a1Var.f321792d = (Throwable) obj2;
        oh5.f0 f0Var = oh5.f0.f319900a;
        a1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        if (((Throwable) this.f321792d) == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MaasMultiTemplate.MaasSdkUIC", "release after export", null);
            MaasSdkUIC maasSdkUIC = this.f321793e;
            maasSdkUIC.b4();
            l7 l7Var = maasSdkUIC.f65677d;
            if (l7Var != null) {
                l7Var.k();
            }
            ms0.j jVar = ms0.j.f306493a;
            String templateId = this.f321794f;
            kotlin.jvm.internal.o.g(templateId, "templateId");
            String musicId = this.f321795g;
            kotlin.jvm.internal.o.g(musicId, "musicId");
            MaasRecommendReportStruct maasRecommendReportStruct = ms0.j.f306494b;
            maasRecommendReportStruct.f56128o = maasRecommendReportStruct.b("savetid", templateId, true);
            maasRecommendReportStruct.f56129p = maasRecommendReportStruct.b("savesid", musicId, true);
            jVar.c(1);
            maasSdkUIC.f65677d = null;
        }
        return oh5.f0.f319900a;
    }
}
