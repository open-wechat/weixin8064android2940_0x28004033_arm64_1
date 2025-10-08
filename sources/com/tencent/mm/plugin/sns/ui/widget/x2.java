package com.tencent.mm.plugin.sns.ui.widget;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public abstract class x2 implements v2 {
    @Override // com.tencent.mm.plugin.sns.ui.widget.v2
    public void a() {
        SnsMethodCalculate.markStartTimeMs(w71.o.NAME, "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller$SimpleOnScrollCallback");
        SnsMethodCalculate.markEndTimeMs(w71.o.NAME, "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller$SimpleOnScrollCallback");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.v2
    public void b(boolean z16, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onScrolled", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller$SimpleOnScrollCallback");
        SnsMethodCalculate.markEndTimeMs("onScrolled", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller$SimpleOnScrollCallback");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.v2
    public void c(int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onOpenStateChange", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller$SimpleOnScrollCallback");
        SnsMethodCalculate.markEndTimeMs("onOpenStateChange", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller$SimpleOnScrollCallback");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.v2
    public void d(boolean z16) {
        SnsMethodCalculate.markStartTimeMs(w71.q.NAME, "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller$SimpleOnScrollCallback");
        SnsMethodCalculate.markEndTimeMs(w71.q.NAME, "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller$SimpleOnScrollCallback");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.v2
    public void e(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onScrollEnd", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller$SimpleOnScrollCallback");
        SnsMethodCalculate.markEndTimeMs("onScrollEnd", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller$SimpleOnScrollCallback");
    }
}
