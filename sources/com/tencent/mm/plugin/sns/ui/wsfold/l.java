package com.tencent.mm.plugin.sns.ui.wsfold;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class l implements kt4.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f161541d;

    public l(v vVar) {
        this.f161541d = vVar;
    }

    @Override // at4.a
    public void onChanged(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onChanged", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$observeDBChangeEvent$1");
        kt4.c event = (kt4.c) obj;
        SnsMethodCalculate.markStartTimeMs("onChanged", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$observeDBChangeEvent$1");
        kotlin.jvm.internal.o.g(event, "event");
        SnsMethodCalculate.markStartTimeMs("access$handleDBEvent", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC");
        this.f161541d.I3(event);
        SnsMethodCalculate.markEndTimeMs("access$handleDBEvent", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC");
        SnsMethodCalculate.markEndTimeMs("onChanged", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$observeDBChangeEvent$1");
        SnsMethodCalculate.markEndTimeMs("onChanged", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$observeDBChangeEvent$1");
    }
}
