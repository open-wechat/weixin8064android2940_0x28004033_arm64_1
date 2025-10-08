package com.tencent.mm.plugin.sns.ui.widget;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes4.dex */
public class t0 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAdStreamVideoView f161402d;

    public t0(SnsAdStreamVideoView snsAdStreamVideoView) {
        this.f161402d = snsAdStreamVideoView;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        SnsMethodCalculate.markStartTimeMs("onTimerExpired", "com.tencent.mm.plugin.sns.ui.widget.SnsAdStreamVideoView$2");
        this.f161402d.setIsShowBasicControls(false);
        SnsMethodCalculate.markEndTimeMs("onTimerExpired", "com.tencent.mm.plugin.sns.ui.widget.SnsAdStreamVideoView$2");
        return true;
    }
}
