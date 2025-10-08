package ry3;

import android.view.View;

/* loaded from: classes4.dex */
public class i0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f350723d;

    public i0(l0 l0Var) {
        this.f350723d = l0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x006c A[Catch: Exception -> 0x0077, TryCatch #0 {Exception -> 0x0077, blocks: (B:3:0x002e, B:7:0x004a, B:15:0x006c, B:16:0x006f, B:9:0x0057, B:11:0x005d, B:13:0x0062), top: B:25:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009b  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onClick(android.view.View r14) throws org.json.JSONException {
        /*
            r13 = this;
            ry3.l0 r0 = r13.f350723d
            java.lang.String r1 = "onClick"
            java.lang.String r2 = "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew$5"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r1, r2)
            java.lang.String r3 = "com/tencent/mm/plugin/sns/ui/detail/item/FullCardAdDetailItemNew$5"
            java.lang.String r4 = "android/view/View$OnClickListener"
            java.lang.String r5 = "onClick"
            java.lang.String r6 = "(Landroid/view/View;)V"
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r7.add(r14)
            java.lang.Object[] r8 = r7.toArray()
            r7.clear()
            r7 = r13
            ie0.a.b(r3, r4, r5, r6, r7, r8)
            java.lang.String r3 = "MicroMsg.FullCardAdDetailItemNew"
            java.lang.String r4 = "ProxyCardClickListener onClick"
            r5 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r5)
            com.tencent.mm.plugin.sns.storage.SnsInfo r4 = r0.f350792e     // Catch: java.lang.Exception -> L77
            vu3.d r6 = ry3.l0.l(r0)     // Catch: java.lang.Exception -> L77
            com.tencent.mm.plugin.sns.ui.listener.i r7 = r0.f350798n     // Catch: java.lang.Exception -> L77
            java.lang.String r8 = "createFullCardAdLandingPageJumpAnimInfo"
            java.lang.String r9 = "com.tencent.mm.plugin.sns.ad.helper.ClickActionHelper"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r8, r9)     // Catch: java.lang.Exception -> L77
            iw1.c0 r10 = iw1.c0.clicfg_sns_full_card_ad_disable_jump_anim_info     // Catch: java.lang.Exception -> L77
            r11 = 0
            int r10 = pw3.l0.l0(r10, r11)     // Catch: java.lang.Exception -> L77
            r12 = 1
            if (r10 != r12) goto L48
            r11 = r12
        L48:
            if (r11 == 0) goto L55
            java.lang.String r4 = "ClickActionHelper"
            java.lang.String r6 = "disableJumpAnimInfo, do origin logic"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r6, r5)     // Catch: java.lang.Exception -> L77
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r8, r9)     // Catch: java.lang.Exception -> L77
            goto L60
        L55:
            if (r4 != 0) goto L5b
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r8, r9)     // Catch: java.lang.Exception -> L77
            goto L60
        L5b:
            if (r6 != 0) goto L62
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r8, r9)     // Catch: java.lang.Exception -> L77
        L60:
            r10 = r5
            goto L6a
        L62:
            nr3.h4 r10 = new nr3.h4     // Catch: java.lang.Exception -> L77
            r10.<init>(r4, r6, r7)     // Catch: java.lang.Exception -> L77
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r8, r9)     // Catch: java.lang.Exception -> L77
        L6a:
            if (r10 == 0) goto L6f
            au3.x.e(r14, r10)     // Catch: java.lang.Exception -> L77
        L6f:
            com.tencent.mm.plugin.sns.ui.listener.i r4 = r0.f350798n     // Catch: java.lang.Exception -> L77
            android.view.View$OnClickListener r4 = r4.S     // Catch: java.lang.Exception -> L77
            r4.onClick(r14)     // Catch: java.lang.Exception -> L77
            goto L8d
        L77:
            r14 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "ProxyCardClickListener onClick, exp="
            r4.<init>(r6)
            java.lang.String r14 = r14.toString()
            r4.append(r14)
            java.lang.String r14 = r4.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r3, r14, r5)
        L8d:
            java.lang.String r14 = "access$200"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r14, r3)
            boolean r4 = r0.f350732s
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r14, r3)
            if (r4 == 0) goto La1
            com.tencent.mm.plugin.sns.storage.SnsInfo r14 = r0.f350792e
            r0 = 2
            com.tencent.mm.plugin.sns.ui.widget.SnsAdCardVideoEndView.e(r14, r0)
        La1:
            java.lang.String r14 = "(Landroid/view/View;)V"
            java.lang.String r0 = "com/tencent/mm/plugin/sns/ui/detail/item/FullCardAdDetailItemNew$5"
            java.lang.String r3 = "android/view/View$OnClickListener"
            ie0.a.h(r13, r0, r3, r1, r14)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ry3.i0.onClick(android.view.View):void");
    }
}
