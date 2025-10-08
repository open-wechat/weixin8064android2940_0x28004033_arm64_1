package com.tencent.mm.plugin.sns.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class si implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsLabelUI f160584d;

    public si(SnsLabelUI snsLabelUI) {
        this.f160584d = snsLabelUI;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0094  */
    @Override // android.view.MenuItem.OnMenuItemClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onMenuItemClick(android.view.MenuItem r17) {
        /*
            r16 = this;
            java.lang.String r0 = "onMenuItemClick"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.SnsLabelUI$5"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            r2 = r16
            com.tencent.mm.plugin.sns.ui.SnsLabelUI r3 = r2.f160584d
            r3.getClass()
            java.lang.String r4 = "setLabelFinish"
            java.lang.String r5 = "com.tencent.mm.plugin.sns.ui.SnsLabelUI"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r4, r5)
            q04.a r6 = r3.f157453n
            java.util.ArrayList r6 = r6.f332103k
            java.lang.String r7 = ","
            java.lang.String r6 = com.tencent.mm.sdk.platformtools.x8.c1(r6, r7)
            q04.a r8 = r3.f157453n
            java.util.ArrayList r8 = r8.f332105m
            java.lang.String r8 = com.tencent.mm.sdk.platformtools.x8.c1(r8, r7)
            q04.a r9 = r3.f157453n
            java.util.ArrayList r9 = r9.f332107o
            java.lang.String r9 = com.tencent.mm.sdk.platformtools.x8.c1(r9, r7)
            q04.a r10 = r3.f157453n
            java.util.ArrayList r10 = r10.f332104l
            java.lang.String r10 = com.tencent.mm.sdk.platformtools.x8.c1(r10, r7)
            q04.a r11 = r3.f157453n
            java.util.ArrayList r11 = r11.f332106n
            java.lang.String r11 = com.tencent.mm.sdk.platformtools.x8.c1(r11, r7)
            q04.a r12 = r3.f157453n
            java.util.ArrayList r12 = r12.f332108p
            java.lang.String r7 = com.tencent.mm.sdk.platformtools.x8.c1(r12, r7)
            q04.a r12 = r3.f157453n
            int r13 = r12.f332100h
            r14 = 2
            java.lang.String r15 = ""
            r2 = 2131777012(0x7f1055f4, float:1.9185513E38)
            if (r13 != r14) goto L71
            java.util.ArrayList r12 = r12.f332103k
            int r12 = r12.size()
            if (r12 != 0) goto L71
            q04.a r12 = r3.f157453n
            java.util.ArrayList r12 = r12.f332105m
            int r12 = r12.size()
            if (r12 != 0) goto L71
            q04.a r12 = r3.f157453n
            java.util.ArrayList r12 = r12.f332107o
            int r12 = r12.size()
            if (r12 == 0) goto L94
        L71:
            q04.a r12 = r3.f157453n
            int r13 = r12.f332100h
            r14 = 3
            if (r13 != r14) goto La7
            java.util.ArrayList r12 = r12.f332104l
            int r12 = r12.size()
            if (r12 != 0) goto La7
            q04.a r12 = r3.f157453n
            java.util.ArrayList r12 = r12.f332106n
            int r12 = r12.size()
            if (r12 != 0) goto La7
            q04.a r12 = r3.f157453n
            java.util.ArrayList r12 = r12.f332108p
            int r12 = r12.size()
            if (r12 != 0) goto La7
        L94:
            java.lang.String r2 = r3.getString(r2)
            r6 = 2131777033(0x7f105609, float:1.9185555E38)
            java.lang.String r6 = r3.getString(r6)
            r7 = 0
            tw4.e1.x(r3, r2, r15, r6, r7)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r5)
            goto Lf1
        La7:
            q04.a r12 = r3.f157453n
            int r12 = r12.f332100h
            r13 = 2
            if (r12 != r13) goto Lc0
            boolean r6 = com.tencent.mm.sdk.platformtools.x8.K0(r6)
            if (r6 == 0) goto Lc0
            boolean r6 = com.tencent.mm.sdk.platformtools.x8.K0(r8)
            if (r6 == 0) goto Lc0
            boolean r6 = com.tencent.mm.sdk.platformtools.x8.K0(r9)
            if (r6 != 0) goto Ld8
        Lc0:
            q04.a r6 = r3.f157453n
            int r6 = r6.f332100h
            if (r6 != r14) goto Leb
            boolean r6 = com.tencent.mm.sdk.platformtools.x8.K0(r10)
            if (r6 == 0) goto Leb
            boolean r6 = com.tencent.mm.sdk.platformtools.x8.K0(r11)
            if (r6 == 0) goto Leb
            boolean r6 = com.tencent.mm.sdk.platformtools.x8.K0(r7)
            if (r6 == 0) goto Leb
        Ld8:
            java.lang.String r2 = r3.getString(r2)
            r6 = 2131777033(0x7f105609, float:1.9185555E38)
            java.lang.String r6 = r3.getString(r6)
            r7 = 0
            tw4.e1.x(r3, r2, r15, r6, r7)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r5)
            goto Lf1
        Leb:
            r3.Y6()
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r5)
        Lf1:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.si.onMenuItemClick(android.view.MenuItem):boolean");
    }
}
