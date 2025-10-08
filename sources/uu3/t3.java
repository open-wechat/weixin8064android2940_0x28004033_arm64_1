package uu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class t3 {
    public t3(kotlin.jvm.internal.i iVar) {
    }

    public final z3 a() {
        SnsMethodCalculate.markStartTimeMs("getInstance", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader$Companion");
        SnsMethodCalculate.markStartTimeMs("access$getPreloader$cp", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader");
        z3 z3Var = z3.f376105f;
        SnsMethodCalculate.markEndTimeMs("access$getPreloader$cp", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader");
        if (z3Var == null) {
            synchronized (this) {
                try {
                    SnsMethodCalculate.markStartTimeMs("access$getPreloader$cp", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader");
                    z3 z3Var2 = z3.f376105f;
                    SnsMethodCalculate.markEndTimeMs("access$getPreloader$cp", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader");
                    if (z3Var2 == null) {
                        z3 z3Var3 = new z3();
                        SnsMethodCalculate.markStartTimeMs("access$setPreloader$cp", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader");
                        z3.f376105f = z3Var3;
                        SnsMethodCalculate.markEndTimeMs("access$setPreloader$cp", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader");
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("getInstance", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader$Companion");
                    throw th6;
                }
            }
        }
        SnsMethodCalculate.markStartTimeMs("access$getPreloader$cp", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader");
        z3 z3Var4 = z3.f376105f;
        SnsMethodCalculate.markEndTimeMs("access$getPreloader$cp", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader");
        kotlin.jvm.internal.o.d(z3Var4);
        SnsMethodCalculate.markEndTimeMs("getInstance", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader$Companion");
        return z3Var4;
    }
}
