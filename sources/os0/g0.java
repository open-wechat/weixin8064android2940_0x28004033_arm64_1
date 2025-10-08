package os0;

import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import com.tencent.mm.mj_template.sns.compose.widget.l5;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class g0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public long f321869d;

    /* renamed from: e, reason: collision with root package name */
    public int f321870e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f321871f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l5 f321872g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ k0 f321873h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.l f321874i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f321875m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.e0 f321876n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(MaasSdkUIC maasSdkUIC, l5 l5Var, k0 k0Var, di5.l lVar, String str, kotlin.jvm.internal.e0 e0Var, Continuation continuation) {
        super(2, continuation);
        this.f321871f = maasSdkUIC;
        this.f321872g = l5Var;
        this.f321873h = k0Var;
        this.f321874i = lVar;
        this.f321875m = str;
        this.f321876n = e0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g0(this.f321871f, this.f321872g, this.f321873h, this.f321874i, this.f321875m, this.f321876n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00cc  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r11.f321870e
            java.lang.String r2 = r11.f321875m
            kotlin.jvm.internal.e0 r3 = r11.f321876n
            os0.k0 r4 = r11.f321873h
            r5 = 2
            r6 = 1
            r7 = 0
            com.tencent.mm.mj_template.maas.uic.MaasSdkUIC r8 = r11.f321871f
            if (r1 == 0) goto L28
            if (r1 == r6) goto L24
            if (r1 != r5) goto L1c
            long r0 = r11.f321869d
            kotlin.ResultKt.throwOnFailure(r12)
            goto Lae
        L1c:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L24:
            kotlin.ResultKt.throwOnFailure(r12)
            goto L3b
        L28:
            kotlin.ResultKt.throwOnFailure(r12)
            os0.f0 r12 = new os0.f0
            r12.<init>(r3, r8, r4, r2)
            r11.f321870e = r6
            com.tencent.mm.mj_template.sns.compose.widget.l5 r1 = r11.f321872g
            java.lang.Object r12 = r8.S3(r1, r12, r11)
            if (r12 != r0) goto L3b
            return r0
        L3b:
            java.lang.Number r12 = (java.lang.Number) r12
            int r12 = r12.intValue()
            if (r12 == 0) goto L9a
            ls0.e r0 = r4.f321927a
            if (r0 == 0) goto L4e
            java.lang.String r1 = r4.f321931e
            xs0.w1 r0 = (xs0.w1) r0
            r0.b(r1)
        L4e:
            di5.l r0 = r11.f321874i
            if (r0 == 0) goto L57
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.invoke(r1)
        L57:
            r0 = -8
            if (r12 != r0) goto L61
            r0 = 2131757771(0x7f100acb, float:1.9146487E38)
            r8.f4(r0)
            goto L67
        L61:
            r0 = 2131771783(0x7f104187, float:1.9174907E38)
            r8.f4(r0)
        L67:
            ls0.wb r0 = new ls0.wb
            r1 = 0
            r2 = 3
            r0.<init>(r1, r7, r2, r7)
            r0.f300142a = r1
            com.tencent.mm.autogen.mmdata.rpt.MaasAITemplateMakeReportStruct r1 = zr0.a.f447198a
            if (r1 != 0) goto L75
            goto L81
        L75:
            if (r12 == 0) goto L7e
            r3 = 1000(0x3e8, float:1.401E-42)
            if (r12 == r3) goto L7c
            goto L7f
        L7c:
            r5 = r2
            goto L7f
        L7e:
            r5 = r6
        L7f:
            r1.f56106d = r5
        L81:
            if (r1 != 0) goto L84
            goto L90
        L84:
            java.lang.String r12 = java.lang.String.valueOf(r12)
            java.lang.String r2 = "failReason"
            java.lang.String r12 = r1.b(r2, r12, r6)
            r1.f56114l = r12
        L90:
            com.tencent.mm.autogen.mmdata.rpt.MaasAITemplateMakeReportStruct r12 = zr0.a.f447198a
            if (r12 == 0) goto L97
            r12.k()
        L97:
            zr0.a.f447198a = r7
            return r0
        L9a:
            long r9 = java.lang.System.currentTimeMillis()
            ls0.e r12 = r4.f321927a
            float r1 = r3.f292774d
            r11.f321869d = r9
            r11.f321870e = r5
            java.lang.Object r12 = r8.G3(r2, r12, r1, r11)
            if (r12 != r0) goto Lad
            return r0
        Lad:
            r0 = r9
        Lae:
            ls0.wb r12 = (ls0.wb) r12
            long r2 = java.lang.System.currentTimeMillis()
            long r2 = r2 - r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "addMaasSwitchTemplateCostMs:"
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "MicroMsg.AITemplateReportUtils"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r7)
            com.tencent.mm.autogen.mmdata.rpt.MaasAITemplateMakeReportStruct r0 = zr0.a.f447198a
            if (r0 == 0) goto Ld1
            long r4 = r0.f56113k
            long r4 = r4 + r2
            r0.f56113k = r4
        Ld1:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: os0.g0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
