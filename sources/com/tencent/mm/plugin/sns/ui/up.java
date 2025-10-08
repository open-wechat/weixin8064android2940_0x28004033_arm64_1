package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class up implements com.tencent.mm.plugin.sns.ui.widget.b3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ pp f160707a;

    public up(pp ppVar) {
        this.f160707a = ppVar;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.b3
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onSpread", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$6");
        this.f160707a.f160243a.notifyDataSetChanged();
        SnsMethodCalculate.markEndTimeMs("onSpread", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$6");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.b3
    public void b() {
        SnsMethodCalculate.markStartTimeMs("onShrink", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$6");
        this.f160707a.f160243a.notifyDataSetChanged();
        SnsMethodCalculate.markEndTimeMs("onShrink", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$6");
    }
}
