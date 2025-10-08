package com.tencent.mm.plugin.webview.ui.tools.media;

import android.content.Context;
import android.view.View;

/* loaded from: classes3.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MPVideoPlayFullScreenView f175703d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f175704e;

    public d(MPVideoPlayFullScreenView mPVideoPlayFullScreenView, Context context) {
        this.f175703d = mPVideoPlayFullScreenView;
        this.f175704e = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onClick(android.view.View r7) {
        /*
            r6 = this;
            java.lang.String r0 = "com/tencent/mm/plugin/webview/ui/tools/media/MPVideoPlayFullScreenView$3"
            java.lang.String r1 = "android/view/View$OnClickListener"
            java.lang.String r2 = "onClick"
            java.lang.String r3 = "(Landroid/view/View;)V"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r4.add(r7)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r6
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            com.tencent.mm.plugin.webview.ui.tools.media.MPVideoPlayFullScreenView r7 = r6.f175703d
            rn0.g1 r0 = r7.f175666x
            r1 = 0
            if (r0 == 0) goto L2e
            if (r0 == 0) goto L27
            java.lang.String r0 = r0.f399823p
            goto L28
        L27:
            r0 = r1
        L28:
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r0 == 0) goto L36
        L2e:
            java.lang.String r0 = r7.f175648d
            java.lang.String r2 = "srcUserName is null"
            com.tencent.mm.sdk.platformtools.m2.s(r0, r2, r1)
        L36:
            android.content.Intent r0 = new android.content.Intent
            r0.<init>()
            rn0.g1 r7 = r7.f175666x
            if (r7 == 0) goto L42
            java.lang.String r7 = r7.f399823p
            goto L43
        L42:
            r7 = r1
        L43:
            java.lang.String r2 = "Contact_User"
            r0.putExtra(r2, r7)
            java.lang.String r7 = "Contact_Scene"
            r2 = 163(0xa3, float:2.28E-43)
            r0.putExtra(r7, r2)
            java.lang.String r7 = "force_get_contact"
            r2 = 1
            r0.putExtra(r7, r2)
            java.lang.String r7 = "key_use_new_contact_profile"
            r0.putExtra(r7, r2)
            android.content.Context r7 = r6.f175704e
            java.lang.String r3 = "profile"
            java.lang.String r4 = ".ui.ContactInfoUI"
            oq4.l.j(r7, r3, r4, r0, r1)
            com.tencent.mm.plugin.report.service.g0 r7 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r1 = 3
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1}
            r1 = 18589(0x489d, float:2.6049E-41)
            r7.c(r1, r0)
            java.lang.String r7 = "onClick"
            java.lang.String r0 = "(Landroid/view/View;)V"
            java.lang.String r1 = "com/tencent/mm/plugin/webview/ui/tools/media/MPVideoPlayFullScreenView$3"
            java.lang.String r2 = "android/view/View$OnClickListener"
            ie0.a.h(r6, r1, r2, r7, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.media.d.onClick(android.view.View):void");
    }
}
