package com.tencent.mm.plugin.sns.statistics;

import android.widget.ListView;
import com.tencent.mm.plugin.sns.ui.SnsHeader;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public ListView f155081a;

    /* renamed from: b, reason: collision with root package name */
    public SnsHeader f155082b;

    public void a(ListView listView, SnsHeader snsHeader) {
        SnsMethodCalculate.markStartTimeMs("setExt", "com.tencent.mm.plugin.sns.statistics.CaptureSnsHelper");
        this.f155081a = listView;
        this.f155082b = snsHeader;
        SnsMethodCalculate.markEndTimeMs("setExt", "com.tencent.mm.plugin.sns.statistics.CaptureSnsHelper");
    }
}
