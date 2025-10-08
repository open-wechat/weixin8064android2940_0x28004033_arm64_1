package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.base.MMViewPager;

/* loaded from: classes4.dex */
public class ye implements tw4.a8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MMViewPager f161740a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SnsBrowseUI f161741b;

    public ye(SnsBrowseUI snsBrowseUI, MMViewPager mMViewPager) {
        this.f161741b = snsBrowseUI;
        this.f161740a = mMViewPager;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001e  */
    @Override // tw4.a8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(float r11, float r12) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.ye.a(float, float):void");
    }

    @Override // tw4.a8
    public void b(float f16, float f17) {
        SnsMethodCalculate.markStartTimeMs("onSetPreParam", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI$6");
        int i16 = SnsBrowseUI.J1;
        SnsMethodCalculate.markStartTimeMs("access$1402", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        SnsBrowseUI snsBrowseUI = this.f161741b;
        snsBrowseUI.F1 = (int) f16;
        SnsMethodCalculate.markEndTimeMs("access$1402", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        SnsMethodCalculate.markStartTimeMs("access$1502", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        snsBrowseUI.G1 = (int) f17;
        SnsMethodCalculate.markEndTimeMs("access$1502", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        SnsMethodCalculate.markEndTimeMs("onSetPreParam", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI$6");
    }
}
