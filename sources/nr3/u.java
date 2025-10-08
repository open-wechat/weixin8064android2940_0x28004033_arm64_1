package nr3;

import android.widget.CheckBox;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class u extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f313859d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f313860e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f313861f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.p f313862g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ CheckBox f313863h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.sns.ad.landingpage.component.comp.i2 f313864i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ js3.w f313865m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ CheckBox f313866n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(com.tencent.mm.ui.widget.dialog.r3 r3Var, di5.p pVar, CheckBox checkBox, com.tencent.mm.plugin.sns.ad.landingpage.component.comp.i2 i2Var, js3.w wVar, CheckBox checkBox2, Continuation continuation) {
        super(2, continuation);
        this.f313861f = r3Var;
        this.f313862g = pVar;
        this.f313863h = checkBox;
        this.f313864i = i2Var;
        this.f313865m = wVar;
        this.f313866n = checkBox2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$7$1");
        u uVar = new u(this.f313861f, this.f313862g, this.f313863h, this.f313864i, this.f313865m, this.f313866n, continuation);
        uVar.f313860e = obj;
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$7$1");
        return uVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$7$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$7$1");
        Object objInvokeSuspend = ((u) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$7$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$7$1");
        return objInvokeSuspend;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00c4  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            r20 = this;
            r0 = r20
            java.lang.String r1 = "invokeSuspend"
            java.lang.String r2 = "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$7$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r1, r2)
            uh5.a r3 = uh5.a.f373049d
            int r4 = r0.f313859d
            r5 = 2
            r6 = 1
            r7 = 0
            if (r4 == 0) goto L36
            if (r4 == r6) goto L2c
            if (r4 != r5) goto L21
            java.lang.Object r3 = r0.f313860e
            nr3.l r3 = (nr3.l) r3
            kotlin.ResultKt.throwOnFailure(r21)
            r4 = r21
            goto L96
        L21:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
            throw r3
        L2c:
            java.lang.Object r4 = r0.f313860e
            kotlinx.coroutines.e1 r4 = (kotlinx.coroutines.e1) r4
            kotlin.ResultKt.throwOnFailure(r21)
            r5 = r21
            goto L84
        L36:
            kotlin.ResultKt.throwOnFailure(r21)
            java.lang.Object r4 = r0.f313860e
            kotlinx.coroutines.x0 r4 = (kotlinx.coroutines.x0) r4
            r14 = 0
            r15 = 0
            nr3.s r11 = new nr3.s
            android.widget.CheckBox r8 = r0.f313863h
            com.tencent.mm.plugin.sns.ad.landingpage.component.comp.i2 r13 = r0.f313864i
            js3.w r12 = r0.f313865m
            r11.<init>(r8, r13, r12, r7)
            r16 = 3
            r17 = 0
            r9 = 0
            r10 = 0
            r18 = 3
            r19 = 0
            r8 = r4
            r5 = r12
            r12 = r18
            r6 = r13
            r13 = r19
            kotlinx.coroutines.e1 r19 = kotlinx.coroutines.l.b(r8, r9, r10, r11, r12, r13)
            nr3.t r11 = new nr3.t
            android.widget.CheckBox r8 = r0.f313866n
            r11.<init>(r8, r6, r5, r7)
            r8 = r4
            r9 = r14
            r10 = r15
            r12 = r16
            r13 = r17
            kotlinx.coroutines.e1 r4 = kotlinx.coroutines.l.b(r8, r9, r10, r11, r12, r13)
            r0.f313860e = r4
            r5 = 1
            r0.f313859d = r5
            r5 = r19
            kotlinx.coroutines.f1 r5 = (kotlinx.coroutines.f1) r5
            java.lang.Object r5 = r5.f(r0)
            if (r5 != r3) goto L84
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
            return r3
        L84:
            nr3.l r5 = (nr3.l) r5
            r0.f313860e = r5
            r6 = 2
            r0.f313859d = r6
            java.lang.Object r4 = r4.f(r0)
            if (r4 != r3) goto L95
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
            return r3
        L95:
            r3 = r5
        L96:
            nr3.l r4 = (nr3.l) r4
            kotlinx.coroutines.q0 r5 = nr3.y.f313923a
            java.lang.String r5 = "getTAG"
            java.lang.String r6 = "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r5, r6)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r6)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "scope result called "
            r5.<init>(r6)
            r5.append(r3)
            r6 = 32
            r5.append(r6)
            r5.append(r4)
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = "AdCombineFollowHfScreenHelper"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r5, r7)
            com.tencent.mm.ui.widget.dialog.r3 r5 = r0.f313861f
            if (r5 == 0) goto Lc7
            r5.cancel()
        Lc7:
            di5.p r5 = r0.f313862g
            r5.invoke(r3, r4)
            oh5.f0 r3 = oh5.f0.f319900a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: nr3.u.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
