package uz3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew;

/* loaded from: classes4.dex */
public class n implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FullCardAdTimeLineItemNew f377147d;

    public n(FullCardAdTimeLineItemNew fullCardAdTimeLineItemNew) {
        this.f377147d = fullCardAdTimeLineItemNew;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x006e A[Catch: Exception -> 0x007b, TryCatch #0 {Exception -> 0x007b, blocks: (B:30:0x002f, B:34:0x004c, B:42:0x006e, B:43:0x0071, B:36:0x0059, B:38:0x005f, B:40:0x0064), top: B:52:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009f  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onClick(android.view.View r14) throws org.json.JSONException {
        /*
            r13 = this;
            com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew r0 = r13.f377147d
            java.lang.String r1 = "onClick"
            java.lang.String r2 = "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew$5"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r1, r2)
            java.lang.String r3 = "com/tencent/mm/plugin/sns/ui/item/FullCardAdTimeLineItemNew$5"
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
            java.lang.String r3 = "MicroMsg.FullCardAdTimeLineItemNew"
            java.lang.String r4 = "ProxyCardClickListener onClick"
            r5 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r5)
            r4 = 1
            com.tencent.mm.plugin.sns.storage.SnsInfo r6 = r0.f159410x     // Catch: java.lang.Exception -> L7b
            com.tencent.mm.plugin.sns.ui.item.a0 r7 = r0.f159407u     // Catch: java.lang.Exception -> L7b
            vu3.d r7 = r7.H0     // Catch: java.lang.Exception -> L7b
            com.tencent.mm.plugin.sns.ui.pp r8 = r0.f159344h     // Catch: java.lang.Exception -> L7b
            com.tencent.mm.plugin.sns.ui.listener.i r8 = r8.f160248f     // Catch: java.lang.Exception -> L7b
            java.lang.String r9 = "createFullCardAdLandingPageJumpAnimInfo"
            java.lang.String r10 = "com.tencent.mm.plugin.sns.ad.helper.ClickActionHelper"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r9, r10)     // Catch: java.lang.Exception -> L7b
            iw1.c0 r11 = iw1.c0.clicfg_sns_full_card_ad_disable_jump_anim_info     // Catch: java.lang.Exception -> L7b
            r12 = 0
            int r11 = pw3.l0.l0(r11, r12)     // Catch: java.lang.Exception -> L7b
            if (r11 != r4) goto L4a
            r12 = r4
        L4a:
            if (r12 == 0) goto L57
            java.lang.String r6 = "ClickActionHelper"
            java.lang.String r7 = "disableJumpAnimInfo, do origin logic"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r7, r5)     // Catch: java.lang.Exception -> L7b
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r9, r10)     // Catch: java.lang.Exception -> L7b
            goto L62
        L57:
            if (r6 != 0) goto L5d
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r9, r10)     // Catch: java.lang.Exception -> L7b
            goto L62
        L5d:
            if (r7 != 0) goto L64
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r9, r10)     // Catch: java.lang.Exception -> L7b
        L62:
            r11 = r5
            goto L6c
        L64:
            nr3.h4 r11 = new nr3.h4     // Catch: java.lang.Exception -> L7b
            r11.<init>(r6, r7, r8)     // Catch: java.lang.Exception -> L7b
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r9, r10)     // Catch: java.lang.Exception -> L7b
        L6c:
            if (r11 == 0) goto L71
            au3.x.e(r14, r11)     // Catch: java.lang.Exception -> L7b
        L71:
            com.tencent.mm.plugin.sns.ui.pp r6 = r0.f159344h     // Catch: java.lang.Exception -> L7b
            com.tencent.mm.plugin.sns.ui.listener.i r6 = r6.f160248f     // Catch: java.lang.Exception -> L7b
            android.view.View$OnClickListener r6 = r6.S     // Catch: java.lang.Exception -> L7b
            r6.onClick(r14)     // Catch: java.lang.Exception -> L7b
            goto L91
        L7b:
            r14 = move-exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "ProxyCardClickListener onClick, exp="
            r6.<init>(r7)
            java.lang.String r14 = r14.toString()
            r6.append(r14)
            java.lang.String r14 = r6.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r3, r14, r5)
        L91:
            java.lang.String r14 = "access$000"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r14, r3)
            boolean r5 = r0.f159409w
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r14, r3)
            if (r5 == 0) goto La4
            com.tencent.mm.plugin.sns.storage.SnsInfo r14 = r0.f159410x
            com.tencent.mm.plugin.sns.ui.widget.SnsAdCardVideoEndView.e(r14, r4)
        La4:
            java.lang.String r14 = "(Landroid/view/View;)V"
            java.lang.String r0 = "com/tencent/mm/plugin/sns/ui/item/FullCardAdTimeLineItemNew$5"
            java.lang.String r3 = "android/view/View$OnClickListener"
            ie0.a.h(r13, r0, r3, r1, r14)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: uz3.n.onClick(android.view.View):void");
    }
}
