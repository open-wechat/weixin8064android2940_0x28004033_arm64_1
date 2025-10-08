package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.accessibility.core.area.ExpandTouchDelegate;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class xs implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SnsTimelineImgBottomBar f161696d;

    public xs(SnsTimelineImgBottomBar snsTimelineImgBottomBar) {
        this.f161696d = snsTimelineImgBottomBar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimelineImgBottomBar$1");
        ExpandTouchDelegate.Companion companion = ExpandTouchDelegate.INSTANCE;
        int i16 = SnsTimelineImgBottomBar.f157743f;
        SnsMethodCalculate.markStartTimeMs("access$getLivePhotoPlayTagView$p", "com.tencent.mm.plugin.sns.ui.SnsTimelineImgBottomBar");
        SnsLivePlayButton snsLivePlayButton = this.f161696d.f157744d;
        SnsMethodCalculate.markEndTimeMs("access$getLivePhotoPlayTagView$p", "com.tencent.mm.plugin.sns.ui.SnsTimelineImgBottomBar");
        Double dValueOf = Double.valueOf(1.5d);
        ExpandTouchDelegate.Companion.expand$default(companion, snsLivePlayButton, 0, zs.a(dValueOf), 0, zs.a(dValueOf), false, 32, null);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimelineImgBottomBar$1");
    }
}
