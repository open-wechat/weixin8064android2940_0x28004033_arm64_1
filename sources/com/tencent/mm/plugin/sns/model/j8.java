package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;

/* loaded from: classes4.dex */
public final class j8 {
    public j8(kotlin.jvm.internal.i iVar) {
    }

    public final k8 a(String str) {
        k8 k8Var;
        k8 k8Var2;
        SnsMethodCalculate.markStartTimeMs("analyzeWsFoldData", "com.tencent.mm.plugin.sns.model.WsFoldData$Companion");
        oh5.f0 f0Var = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsWsFoldManager", "[analyzeWsFoldData] content = " + str, null);
        if (str != null) {
            List listB0 = wk5.n0.b0(str, new String[]{","}, false, 0, 6, null);
            try {
                k8Var2 = listB0.size() == 6 ? new k8((String) listB0.get(0), Long.parseLong((String) listB0.get(1)), Long.parseLong((String) listB0.get(2)), Integer.parseInt((String) listB0.get(3)), Long.parseLong((String) listB0.get(4)), Integer.parseInt((String) listB0.get(5))) : new k8((String) listB0.get(0), Long.parseLong((String) listB0.get(1)), Long.parseLong((String) listB0.get(2)), Integer.parseInt((String) listB0.get(3)), -2L, -3);
            } catch (Exception unused) {
                SnsMethodCalculate.markStartTimeMs("createDefaultWsFoldData", "com.tencent.mm.plugin.sns.model.WsFoldData$Companion");
                k8 k8Var3 = new k8("", -1L, -1L, 0, -2L, -3);
                SnsMethodCalculate.markEndTimeMs("createDefaultWsFoldData", "com.tencent.mm.plugin.sns.model.WsFoldData$Companion");
                k8Var2 = k8Var3;
            }
            k8 k8Var4 = k8Var2;
            f0Var = oh5.f0.f319900a;
            k8Var = k8Var4;
        } else {
            k8Var = null;
        }
        if (f0Var == null) {
            SnsMethodCalculate.markStartTimeMs("createDefaultWsFoldData", "com.tencent.mm.plugin.sns.model.WsFoldData$Companion");
            k8Var = new k8("", -1L, -1L, 0, -2L, -3);
            SnsMethodCalculate.markEndTimeMs("createDefaultWsFoldData", "com.tencent.mm.plugin.sns.model.WsFoldData$Companion");
        }
        kotlin.jvm.internal.o.e(k8Var, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.model.WsFoldData");
        SnsMethodCalculate.markEndTimeMs("analyzeWsFoldData", "com.tencent.mm.plugin.sns.model.WsFoldData$Companion");
        return k8Var;
    }
}
