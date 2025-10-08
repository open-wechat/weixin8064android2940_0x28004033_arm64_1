package com.tencent.mm.plugin.luckymoney.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes7.dex */
public final class on extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public rn f138650d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public on(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean B3() {
        /*
            r10 = this;
            long r0 = com.tencent.mm.plugin.luckymoney.model.z4.h()
            r2 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 / r2
            androidx.appcompat.app.AppCompatActivity r2 = r10.getActivity()
            java.lang.String r3 = "null cannot be cast to non-null type com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPickEnvelopeUI"
            kotlin.jvm.internal.o.e(r2, r3)
            com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPickEnvelopeUI r2 = (com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPickEnvelopeUI) r2
            wq4.ja5 r2 = r2.T6()
            r3 = 0
            java.lang.String r4 = "MicroMsg.LuckyMoneyPickEnvelopeUIRedDotUIC"
            r5 = 0
            if (r2 != 0) goto L22
            java.lang.String r0 = "[shouldShowSelectSkinPlazaNewRedDot] redDotData == null"
            com.tencent.mm.sdk.platformtools.m2.e(r4, r0, r3)
            return r5
        L22:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "[shouldShowSelectSkinPlazaNewRedDot] version\uff1a "
            r6.<init>(r7)
            java.lang.String r7 = r2.f402205e
            r6.append(r7)
            java.lang.String r7 = ", type\uff1a"
            r6.append(r7)
            int r7 = r2.f402204d
            r6.append(r7)
            java.lang.String r7 = " , is_show\uff1a"
            r6.append(r7)
            boolean r7 = r2.f402210m
            r6.append(r7)
            java.lang.String r7 = " , currentTime\uff1a "
            r6.append(r7)
            r6.append(r0)
            java.lang.String r7 = ",  invalidateTimes\uff1a "
            r6.append(r7)
            long r7 = r2.f402212o
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r4, r6, r3)
            int r6 = r2.f402204d
            r7 = 1
            if (r6 == r7) goto L75
            r8 = 2
            if (r6 == r8) goto L69
            java.lang.String r0 = "[shouldShowSelectSkinPlazaNewRedDot] unknown type"
            com.tencent.mm.sdk.platformtools.m2.e(r4, r0, r3)
            goto La5
        L69:
            long r8 = r2.f402212o
            int r0 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r0 >= 0) goto La5
            boolean r0 = r2.f402210m
            if (r0 == 0) goto La5
        L73:
            r5 = r7
            goto La5
        L75:
            rg0.b0 r6 = rg0.j1.u()
            com.tencent.mm.storage.r2 r6 = r6.d()
            com.tencent.mm.storage.y2 r8 = com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_ENVELOPE_SELECT_SKIN_REDDOT_CLICKEDSKIN_INT_SYNC
            java.lang.Integer r9 = java.lang.Integer.valueOf(r5)
            java.lang.Object r6 = r6.m(r8, r9)
            java.lang.String r8 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.o.e(r6, r8)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            if (r6 != r7) goto L9a
            java.lang.String r0 = "[shouldShowSelectSkinPlazaNewRedDot] user has clicked select skin entry, ignore show reddot"
            com.tencent.mm.sdk.platformtools.m2.e(r4, r0, r3)
            return r5
        L9a:
            long r8 = r2.f402212o
            int r0 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r0 >= 0) goto La5
            boolean r0 = r2.f402210m
            if (r0 == 0) goto La5
            goto L73
        La5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[shouldShowSelectSkinPlazaNewRedDot] shouldShow\uff1a"
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.on.B3():boolean");
    }
}
