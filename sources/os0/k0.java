package os0;

import com.tencent.mm.autogen.mmdata.rpt.MaasAITemplateMakeReportStruct;
import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import com.tencent.mm.mj_template.sns.compose.widget.l5;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.b3;

/* loaded from: classes6.dex */
public final class k0 implements ls0.d {

    /* renamed from: a, reason: collision with root package name */
    public final ls0.e f321927a;

    /* renamed from: b, reason: collision with root package name */
    public kotlinx.coroutines.q2 f321928b;

    /* renamed from: c, reason: collision with root package name */
    public kotlinx.coroutines.e1 f321929c;

    /* renamed from: d, reason: collision with root package name */
    public kotlinx.coroutines.e1 f321930d;

    /* renamed from: e, reason: collision with root package name */
    public String f321931e = "";

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f321932f;

    public k0(MaasSdkUIC maasSdkUIC, ls0.e eVar) {
        this.f321932f = maasSdkUIC;
        this.f321927a = eVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Object c(Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MaasMultiTemplate.MaasSdkUIC", "awaitActiveSwitchingJob: ready templateId=" + this.f321931e, null);
        kotlinx.coroutines.e1 e1Var = this.f321930d;
        if (e1Var != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MaasMultiTemplate.MaasSdkUIC", "awaitSwitchTemplateJob: templateId=" + this.f321931e + ", isActive=" + e1Var.a() + ", isCancelled=" + ((b3) e1Var).P(), null);
            if (e1Var.a()) {
                return e1Var.f(continuation);
            }
        }
        return Boolean.TRUE;
    }

    public void d(String skipCancelTemplateId) {
        kotlin.jvm.internal.o.g(skipCancelTemplateId, "skipCancelTemplateId");
        com.tencent.mm.sdk.platformtools.m2.j("MaasMultiTemplate.MaasSdkUIC", "cancel buildTemplateNonBlockingJob cur:" + this.f321931e + ", skipCancel:" + skipCancelTemplateId, null);
        MaasAITemplateMakeReportStruct maasAITemplateMakeReportStruct = zr0.a.f447198a;
        if (maasAITemplateMakeReportStruct != null) {
            maasAITemplateMakeReportStruct.f56106d = 3;
        }
        if (maasAITemplateMakeReportStruct != null) {
            maasAITemplateMakeReportStruct.f56114l = maasAITemplateMakeReportStruct.b("failReason", String.valueOf(1000), true);
        }
        MaasAITemplateMakeReportStruct maasAITemplateMakeReportStruct2 = zr0.a.f447198a;
        if (maasAITemplateMakeReportStruct2 != null) {
            maasAITemplateMakeReportStruct2.k();
        }
        zr0.a.f447198a = null;
        kotlinx.coroutines.e1 e1Var = this.f321929c;
        if (e1Var != null) {
            if (!(e1Var.a() && !kotlin.jvm.internal.o.b(skipCancelTemplateId, this.f321931e))) {
                e1Var = null;
            }
            if (e1Var != null) {
                kotlinx.coroutines.o2.a(e1Var, null, 1, null);
            }
        }
    }

    public void e(String skipCancelTemplateId) {
        kotlin.jvm.internal.o.g(skipCancelTemplateId, "skipCancelTemplateId");
        com.tencent.mm.sdk.platformtools.m2.j("MaasMultiTemplate.MaasSdkUIC", "cancel selectTemplateNonBlockingJob cur:" + this.f321931e + ", skipCancel:" + skipCancelTemplateId, null);
        if (this.f321928b != null) {
            MaasAITemplateMakeReportStruct maasAITemplateMakeReportStruct = zr0.a.f447198a;
            if (maasAITemplateMakeReportStruct != null) {
                maasAITemplateMakeReportStruct.f56106d = 3;
            }
            if (maasAITemplateMakeReportStruct != null) {
                maasAITemplateMakeReportStruct.f56114l = maasAITemplateMakeReportStruct.b("failReason", String.valueOf(1000), true);
            }
            MaasAITemplateMakeReportStruct maasAITemplateMakeReportStruct2 = zr0.a.f447198a;
            if (maasAITemplateMakeReportStruct2 != null) {
                maasAITemplateMakeReportStruct2.k();
            }
            zr0.a.f447198a = null;
        }
        ls0.e eVar = this.f321927a;
        if (eVar != null) {
            ((xs0.w1) eVar).b(this.f321931e);
        }
        kotlinx.coroutines.q2 q2Var = this.f321928b;
        if (q2Var != null) {
            if (!(((kotlinx.coroutines.a) q2Var).a() && !kotlin.jvm.internal.o.b(skipCancelTemplateId, this.f321931e))) {
                q2Var = null;
            }
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
        }
    }

    public void f(l5 data, di5.l lVar) {
        kotlin.jvm.internal.o.g(data, "data");
        String str = data.f65955a;
        com.tencent.mm.sdk.platformtools.m2.j("MaasMultiTemplate.MaasSdkUIC", "startSelectTemplateNonBlockingJob ready " + str, null);
        this.f321928b = kotlinx.coroutines.l.d(this.f321932f.getMainScope(), null, null, new j0(this, str, lVar, this.f321932f, data, null), 3, null);
    }
}
