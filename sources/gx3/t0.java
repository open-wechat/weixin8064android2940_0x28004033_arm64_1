package gx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class t0 {
    public t0(kotlin.jvm.internal.i iVar) {
    }

    public final u0 a() {
        SnsMethodCalculate.markStartTimeMs("getCurrentReporter", "com.tencent.mm.plugin.sns.report.SnsInputAreaReporter$Companion");
        if (u0.a().isEmpty()) {
            SnsMethodCalculate.markEndTimeMs("getCurrentReporter", "com.tencent.mm.plugin.sns.report.SnsInputAreaReporter$Companion");
            return null;
        }
        u0 u0Var = (u0) u0.a().removeFirst();
        SnsMethodCalculate.markEndTimeMs("getCurrentReporter", "com.tencent.mm.plugin.sns.report.SnsInputAreaReporter$Companion");
        return u0Var;
    }

    public final u0 b() {
        SnsMethodCalculate.markStartTimeMs("reset", "com.tencent.mm.plugin.sns.report.SnsInputAreaReporter$Companion");
        u0 u0Var = new u0();
        SnsMethodCalculate.markEndTimeMs("reset", "com.tencent.mm.plugin.sns.report.SnsInputAreaReporter$Companion");
        return u0Var;
    }
}
