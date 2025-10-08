package uu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class a {
    public a(kotlin.jvm.internal.i iVar) {
    }

    public final void a(String tag) {
        SnsMethodCalculate.markStartTimeMs("beginSection", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$Companion");
        kotlin.jvm.internal.o.g(tag, "tag");
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        SnsMethodCalculate.markEndTimeMs("beginSection", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$Companion");
    }

    public final void b() {
        SnsMethodCalculate.markStartTimeMs("endSection", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$Companion");
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        SnsMethodCalculate.markEndTimeMs("endSection", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$Companion");
    }

    public final Object c(String tag, di5.a block) {
        SnsMethodCalculate.markStartTimeMs("runWithSection", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$Companion");
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(block, "block");
        SnsMethodCalculate.markStartTimeMs("beginSection", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$Companion");
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        SnsMethodCalculate.markEndTimeMs("beginSection", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$Companion");
        Object objInvoke = block.invoke();
        SnsMethodCalculate.markStartTimeMs("endSection", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$Companion");
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        SnsMethodCalculate.markEndTimeMs("endSection", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$Companion");
        SnsMethodCalculate.markEndTimeMs("runWithSection", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$Companion");
        return objInvoke;
    }
}
