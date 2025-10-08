package qs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public abstract class k {
    public static final y a(String dynamicCanvas, String onetimeCanvas) {
        SnsMethodCalculate.markStartTimeMs("PageElement", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoaderKt");
        kotlin.jvm.internal.o.g(dynamicCanvas, "dynamicCanvas");
        kotlin.jvm.internal.o.g(onetimeCanvas, "onetimeCanvas");
        y yVar = new y(dynamicCanvas, onetimeCanvas, 0L);
        SnsMethodCalculate.markEndTimeMs("PageElement", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoaderKt");
        return yVar;
    }
}
