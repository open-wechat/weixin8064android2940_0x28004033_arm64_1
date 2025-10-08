package com.tencent.mm.plugin.sns.ui.item;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.plugin.sns.ui.up;
import com.tencent.mm.plugin.sns.ui.widget.b3;

/* loaded from: classes4.dex */
public class c implements b3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ pp f159423a;

    public c(BaseTimeLineItem baseTimeLineItem, pp ppVar) {
        this.f159423a = ppVar;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.b3
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onSpread", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$2");
        ((up) this.f159423a.I).a();
        SnsMethodCalculate.markEndTimeMs("onSpread", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$2");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.b3
    public void b() {
        SnsMethodCalculate.markStartTimeMs("onShrink", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$2");
        ((up) this.f159423a.I).b();
        SnsMethodCalculate.markEndTimeMs("onShrink", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$2");
    }
}
