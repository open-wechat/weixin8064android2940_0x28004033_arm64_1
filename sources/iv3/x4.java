package iv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class x4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f273094d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c6 f273095e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x4(c6 c6Var, Continuation continuation) {
        super(2, continuation);
        this.f273095e = c6Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$initCheerNormalIcon$1");
        x4 x4Var = new x4(this.f273095e, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$initCheerNormalIcon$1");
        return x4Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$initCheerNormalIcon$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$initCheerNormalIcon$1");
        Object objInvokeSuspend = ((x4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$initCheerNormalIcon$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$initCheerNormalIcon$1");
        return objInvokeSuspend;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0085  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.String r0 = "invokeSuspend"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$initCheerNormalIcon$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            uh5.a r2 = uh5.a.f373049d
            int r3 = r8.f273094d
            r4 = 1
            if (r3 == 0) goto L20
            if (r3 != r4) goto L15
            kotlin.ResultKt.throwOnFailure(r9)
            goto L89
        L15:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r2)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            throw r9
        L20:
            kotlin.ResultKt.throwOnFailure(r9)
            boolean r9 = com.tencent.mm.ui.oj.C()
            r3 = 0
            iv3.c6 r5 = r8.f273095e
            if (r9 != 0) goto L3d
            zx3.a r9 = iv3.c6.y(r5)
            if (r9 == 0) goto L4e
            zx3.k r9 = r9.a()
            if (r9 == 0) goto L4e
            java.lang.String r9 = r9.b()
            goto L4f
        L3d:
            zx3.a r9 = iv3.c6.y(r5)
            if (r9 == 0) goto L4e
            zx3.j r9 = r9.b()
            if (r9 == 0) goto L4e
            java.lang.String r9 = r9.b()
            goto L4f
        L4e:
            r9 = r3
        L4f:
            java.lang.String r6 = ""
            if (r9 != 0) goto L54
            r9 = r6
        L54:
            boolean r7 = com.tencent.mm.sdk.platformtools.x8.K0(r9)
            if (r7 != 0) goto L5c
            r3 = r9
            goto L73
        L5c:
            boolean r9 = com.tencent.mm.ui.oj.C()
            if (r9 != 0) goto L6b
            zx3.c r9 = iv3.c6.z(r5)
            if (r9 == 0) goto L73
            java.lang.String r3 = r9.cheerIcon
            goto L73
        L6b:
            zx3.c r9 = iv3.c6.z(r5)
            if (r9 == 0) goto L73
            java.lang.String r3 = r9.cheerIconDark
        L73:
            if (r3 != 0) goto L76
            goto L77
        L76:
            r6 = r3
        L77:
            qu3.r r9 = qu3.r.f340370a
            com.tencent.mm.ui.widget.imageview.WeImageView r3 = iv3.c6.B(r5)
            r8.f273094d = r4
            java.lang.Object r9 = r9.e(r6, r3, r8)
            if (r9 != r2) goto L89
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        L89:
            oh5.f0 r9 = oh5.f0.f319900a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: iv3.x4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
