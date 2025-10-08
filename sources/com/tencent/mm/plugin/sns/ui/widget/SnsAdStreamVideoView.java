package com.tencent.mm.plugin.sns.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.tencent.mm.R;
import com.tencent.mm.modelvideo.MMVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.e4;

/* loaded from: classes4.dex */
public class SnsAdStreamVideoView extends MMVideoView {
    public static final /* synthetic */ int I1 = 0;
    public final e4 H1;

    public SnsAdStreamVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.H1 = new e4(new t0(this), false);
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView
    public int M() {
        SnsMethodCalculate.markStartTimeMs("layoutId", "com.tencent.mm.plugin.sns.ui.widget.SnsAdStreamVideoView");
        SnsMethodCalculate.markEndTimeMs("layoutId", "com.tencent.mm.plugin.sns.ui.widget.SnsAdStreamVideoView");
        return R.layout.cqd;
    }

    public void k0() {
        SnsMethodCalculate.markStartTimeMs("startHideSeekBarTimer", "com.tencent.mm.plugin.sns.ui.widget.SnsAdStreamVideoView");
        this.H1.c(5000L, 0L);
        SnsMethodCalculate.markEndTimeMs("startHideSeekBarTimer", "com.tencent.mm.plugin.sns.ui.widget.SnsAdStreamVideoView");
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView
    public oq3.e t() {
        SnsMethodCalculate.markStartTimeMs("createSeekCallback", "com.tencent.mm.plugin.sns.ui.widget.SnsAdStreamVideoView");
        s0 s0Var = new s0(this);
        SnsMethodCalculate.markEndTimeMs("createSeekCallback", "com.tencent.mm.plugin.sns.ui.widget.SnsAdStreamVideoView");
        return s0Var;
    }

    public SnsAdStreamVideoView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.H1 = new e4(new t0(this), false);
    }
}
