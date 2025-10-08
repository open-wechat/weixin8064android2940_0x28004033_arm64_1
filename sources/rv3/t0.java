package rv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class t0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f350207d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k1 f350208e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(k1 k1Var, Continuation continuation) {
        super(2, continuation);
        this.f350208e = k1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$initIconView$1$1");
        t0 t0Var = new t0(this.f350208e, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$initIconView$1$1");
        return t0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$initIconView$1$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$initIconView$1$1");
        Object objInvokeSuspend = ((t0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$initIconView$1$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$initIconView$1$1");
        return objInvokeSuspend;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0096  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.String r0 = "invokeSuspend"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$initIconView$1$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            uh5.a r2 = uh5.a.f373049d
            int r3 = r10.f350207d
            r4 = 1
            if (r3 == 0) goto L20
            if (r3 != r4) goto L15
            kotlin.ResultKt.throwOnFailure(r11)
            goto L9a
        L15:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r2)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            throw r11
        L20:
            kotlin.ResultKt.throwOnFailure(r11)
            boolean r11 = com.tencent.mm.ui.oj.C()
            java.lang.String r3 = "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarInfo"
            rv3.k1 r5 = r10.f350208e
            if (r11 != 0) goto L4b
            rv3.m1 r11 = rv3.k1.x(r5)
            if (r11 == 0) goto L68
            java.lang.String r6 = "getJumpLinkIconLight"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r6, r3)
            com.tencent.mm.plugin.sns.storage.c1 r7 = r11.f350160h
            ki5.v[] r8 = rv3.m1.f350152n
            r9 = 0
            r8 = r8[r9]
            com.tencent.mm.plugin.sns.storage.n0 r7 = (com.tencent.mm.plugin.sns.storage.n0) r7
            java.lang.Object r11 = r7.a(r11, r8)
            java.lang.String r11 = (java.lang.String) r11
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r3)
            goto L69
        L4b:
            rv3.m1 r11 = rv3.k1.x(r5)
            if (r11 == 0) goto L68
            java.lang.String r6 = "getJumpLinkIconDark"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r6, r3)
            com.tencent.mm.plugin.sns.storage.c1 r7 = r11.f350161i
            ki5.v[] r8 = rv3.m1.f350152n
            r8 = r8[r4]
            com.tencent.mm.plugin.sns.storage.n0 r7 = (com.tencent.mm.plugin.sns.storage.n0) r7
            java.lang.Object r11 = r7.a(r11, r8)
            java.lang.String r11 = (java.lang.String) r11
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r3)
            goto L69
        L68:
            r11 = 0
        L69:
            qu3.r r3 = qu3.r.f340370a
            if (r11 != 0) goto L6f
            java.lang.String r11 = ""
        L6f:
            java.lang.String r6 = "access$getMStateSettingIcon"
            java.lang.String r7 = "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r6, r7)
            r5.getClass()
            java.lang.String r8 = "getMStateSettingIcon"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r8, r7)
            oh5.g r5 = r5.f350133z
            oh5.n r5 = (oh5.n) r5
            java.lang.Object r5 = r5.getValue()
            com.tencent.mm.ui.widget.imageview.WeImageView r5 = (com.tencent.mm.ui.widget.imageview.WeImageView) r5
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r8, r7)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r7)
            r10.f350207d = r4
            java.lang.Object r11 = r3.e(r11, r5, r10)
            if (r11 != r2) goto L9a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        L9a:
            oh5.f0 r11 = oh5.f0.f319900a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: rv3.t0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
