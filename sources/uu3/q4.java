package uu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class q4 {

    /* renamed from: a, reason: collision with root package name */
    public final h3 f375995a;

    /* renamed from: b, reason: collision with root package name */
    public final d3 f375996b;

    /* renamed from: c, reason: collision with root package name */
    public final String f375997c;

    public q4(h3 viewNode, d3 dynamicViewContext, String str) {
        kotlin.jvm.internal.o.g(viewNode, "viewNode");
        kotlin.jvm.internal.o.g(dynamicViewContext, "dynamicViewContext");
        this.f375995a = viewNode;
        this.f375996b = dynamicViewContext;
        this.f375997c = str;
    }

    public final d3 a() {
        SnsMethodCalculate.markStartTimeMs("getDynamicViewContext", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.PreloadViewNode");
        SnsMethodCalculate.markEndTimeMs("getDynamicViewContext", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.PreloadViewNode");
        return this.f375996b;
    }
}
