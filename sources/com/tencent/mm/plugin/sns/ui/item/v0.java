package com.tencent.mm.plugin.sns.ui.item;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.ting.widget.MusicView;

/* loaded from: classes4.dex */
public final class v0 extends BaseTimeLineItem.BaseViewHolder {
    public boolean H0;
    public View I0;
    public MusicView J0;
    public View K0;
    public View L0;

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.BaseViewHolder
    public String b() {
        String accessibilityDesc;
        SnsMethodCalculate.markStartTimeMs("getAccessibilityDesc", "com.tencent.mm.plugin.sns.ui.item.TingMusicTimeLineItem$TingMusicViewHolder");
        MusicView musicView = this.J0;
        if (musicView == null || (accessibilityDesc = musicView.getAccessibilityDesc()) == null) {
            accessibilityDesc = "";
        }
        SnsMethodCalculate.markEndTimeMs("getAccessibilityDesc", "com.tencent.mm.plugin.sns.ui.item.TingMusicTimeLineItem$TingMusicViewHolder");
        return accessibilityDesc;
    }

    public final MusicView c() {
        SnsMethodCalculate.markStartTimeMs("getMusicView", "com.tencent.mm.plugin.sns.ui.item.TingMusicTimeLineItem$TingMusicViewHolder");
        MusicView musicView = this.J0;
        SnsMethodCalculate.markEndTimeMs("getMusicView", "com.tencent.mm.plugin.sns.ui.item.TingMusicTimeLineItem$TingMusicViewHolder");
        return musicView;
    }
}
