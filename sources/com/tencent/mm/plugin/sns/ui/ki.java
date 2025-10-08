package com.tencent.mm.plugin.sns.ui;

/* loaded from: classes10.dex */
public class ki implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsLabelUI f159662d;

    public ki(SnsLabelUI snsLabelUI) {
        this.f159662d = snsLabelUI;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0096  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r6 = this;
            java.lang.String r0 = "run"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.SnsLabelUI$10"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            lz2.b r2 = lz2.a.a()
            kz2.b r2 = (kz2.b) r2
            r2.getClass()
            com.tencent.mm.storage.l3 r2 = kz2.r.aa()
            r2.G0()
            lz2.b r2 = lz2.a.a()
            kz2.b r2 = (kz2.b) r2
            java.util.List r2 = r2.d()
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            com.tencent.mm.plugin.sns.ui.SnsLabelUI r3 = r6.f159662d
            com.tencent.mm.plugin.sns.ui.SnsLabelUI.N6(r3, r2)
            q04.a r2 = com.tencent.mm.plugin.sns.ui.SnsLabelUI.K6(r3)
            java.util.ArrayList r4 = com.tencent.mm.plugin.sns.ui.SnsLabelUI.M6(r3)
            r2.h(r4)
            java.lang.String r2 = "access$1600"
            java.lang.String r4 = "com.tencent.mm.plugin.sns.ui.SnsLabelUI"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r4)
            r3.S6()
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r4)
            java.util.ArrayList r2 = com.tencent.mm.plugin.sns.ui.SnsLabelUI.M6(r3)
            if (r2 == 0) goto L51
            java.util.ArrayList r2 = com.tencent.mm.plugin.sns.ui.SnsLabelUI.M6(r3)
            int r2 = r2.size()
            if (r2 != 0) goto Lcd
        L51:
            java.lang.String r2 = "access$2100"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r4)
            java.lang.String r5 = r3.f157450h
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r4)
            if (r5 == 0) goto L6b
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r4)
            java.lang.String r5 = r3.f157450h
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r4)
            int r2 = r5.length()
            if (r2 != 0) goto Lcd
        L6b:
            q04.a r2 = com.tencent.mm.plugin.sns.ui.SnsLabelUI.K6(r3)
            int r2 = r2.f332100h
            if (r2 == 0) goto Lcd
            q04.a r2 = com.tencent.mm.plugin.sns.ui.SnsLabelUI.K6(r3)
            int r2 = r2.f332100h
            r5 = 1
            if (r2 == r5) goto Lcd
            java.lang.String r2 = "access$2200"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r4)
            java.lang.String r5 = r3.f157451i
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r4)
            if (r5 == 0) goto L96
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r4)
            java.lang.String r5 = r3.f157451i
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r4)
            int r2 = r5.length()
            if (r2 != 0) goto Lcd
        L96:
            q04.a r2 = com.tencent.mm.plugin.sns.ui.SnsLabelUI.K6(r3)
            java.util.ArrayList r2 = r2.f332107o
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto Lcd
            q04.a r2 = com.tencent.mm.plugin.sns.ui.SnsLabelUI.K6(r3)
            java.util.ArrayList r2 = r2.f332108p
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto Lcd
            q04.a r2 = com.tencent.mm.plugin.sns.ui.SnsLabelUI.K6(r3)
            java.util.ArrayList r2 = r2.f332105m
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto Lcd
            q04.a r2 = com.tencent.mm.plugin.sns.ui.SnsLabelUI.K6(r3)
            java.util.ArrayList r2 = r2.f332106n
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto Lcd
            q04.a r2 = com.tencent.mm.plugin.sns.ui.SnsLabelUI.K6(r3)
            r5 = 0
            r2.f332100h = r5
        Lcd:
            q04.a r2 = com.tencent.mm.plugin.sns.ui.SnsLabelUI.K6(r3)
            r2.notifyDataSetChanged()
            java.lang.String r2 = "access$1802"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r4)
            r5 = 0
            r3.f157461v = r5
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r4)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.ki.run():void");
    }
}
