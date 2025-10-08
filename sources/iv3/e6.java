package iv3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class e6 {

    /* renamed from: a, reason: collision with root package name */
    public c6 f272787a;

    /* renamed from: b, reason: collision with root package name */
    public SnsInfo f272788b;

    public e6(int i16) {
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(android.app.Activity r15, android.view.View r16, com.tencent.mm.plugin.sns.storage.SnsInfo r17, mt3.a1 r18, com.tencent.mm.plugin.sns.ui.listener.i r19, com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.BaseViewHolder r20) {
        /*
            r14 = this;
            r0 = r14
            r1 = r15
            r2 = r17
            java.lang.String r3 = "bindAdSocialPatComponent"
            java.lang.String r4 = "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatLogic"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r4)
            if (r2 != 0) goto L11
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r4)
            return
        L11:
            iv3.c6 r5 = r0.f272787a
            r6 = 0
            java.lang.String r7 = "AdSocialPatLogic"
            if (r5 != 0) goto L3e
            boolean r5 = r17.isPatAd()
            if (r5 == 0) goto L3e
            kotlin.jvm.internal.h0 r9 = new kotlin.jvm.internal.h0
            r9.<init>()
            boolean r5 = r1 instanceof androidx.lifecycle.y
            if (r5 == 0) goto L29
            r9.f292782d = r1
        L29:
            iv3.d6 r1 = new iv3.d6
            r8 = r1
            r10 = r16
            r11 = r18
            r12 = r19
            r13 = r20
            r8.<init>(r9, r10, r11, r12, r13)
            r0.f272787a = r1
            java.lang.String r1 = "create ad social pat component"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r1, r6)
        L3e:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r5 = "refresh ad social pat component, oldSnsId is "
            r1.<init>(r5)
            com.tencent.mm.plugin.sns.storage.SnsInfo r5 = r0.f272788b
            if (r5 == 0) goto L4d
            long r8 = r5.field_snsId
            goto L4f
        L4d:
            r8 = 0
        L4f:
            java.lang.String r5 = pw3.x0.t0(r8)
            r1.append(r5)
            java.lang.String r5 = ", newSnsId is "
            r1.append(r5)
            long r8 = r2.field_snsId
            java.lang.String r5 = pw3.x0.t0(r8)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r7, r1, r6)
            r0.f272788b = r2
            iv3.c6 r1 = r0.f272787a
            if (r1 == 0) goto L74
            r1.f(r2)
        L74:
            com.tencent.mm.plugin.sns.storage.SnsInfo r1 = r0.f272788b
            r2 = 0
            if (r1 == 0) goto L81
            boolean r1 = r1.isSocialAttitudeAd()
            r5 = 1
            if (r1 != r5) goto L81
            goto L82
        L81:
            r5 = r2
        L82:
            if (r5 == 0) goto L8e
            iv3.c6 r1 = r0.f272787a
            if (r1 == 0) goto L95
            r2 = 8
            r1.F(r2)
            goto L95
        L8e:
            iv3.c6 r1 = r0.f272787a
            if (r1 == 0) goto L95
            r1.F(r2)
        L95:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: iv3.e6.a(android.app.Activity, android.view.View, com.tencent.mm.plugin.sns.storage.SnsInfo, mt3.a1, com.tencent.mm.plugin.sns.ui.listener.i, com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$BaseViewHolder):void");
    }

    public final void b() {
        c6 c6Var;
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatLogic");
        c6 c6Var2 = this.f272787a;
        boolean z16 = false;
        if (c6Var2 != null && c6Var2.n(this.f272788b)) {
            z16 = true;
        }
        if (z16 && (c6Var = this.f272787a) != null) {
            SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
            com.tencent.mm.sdk.platformtools.m2.j(c6Var.j(), "onPause", null);
            ((kotlinx.coroutines.flow.g3) c6Var.f272741J).i(Boolean.FALSE);
            SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        }
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatLogic");
    }

    public final void c() {
        c6 c6Var;
        SnsMethodCalculate.markStartTimeMs("onPlay", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatLogic");
        c6 c6Var2 = this.f272787a;
        boolean z16 = false;
        if (c6Var2 != null && c6Var2.n(this.f272788b)) {
            z16 = true;
        }
        if (z16 && (c6Var = this.f272787a) != null) {
            SnsMethodCalculate.markStartTimeMs("onPlay", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
            com.tencent.mm.sdk.platformtools.m2.j(c6Var.j(), "onPlay", null);
            ((kotlinx.coroutines.flow.g3) c6Var.f272741J).i(Boolean.TRUE);
            SnsMethodCalculate.markEndTimeMs("onPlay", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        }
        SnsMethodCalculate.markEndTimeMs("onPlay", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatLogic");
    }
}
