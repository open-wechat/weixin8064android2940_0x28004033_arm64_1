package i04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import y4.s;
import y4.t;
import y4.u;
import y4.v;

/* loaded from: classes13.dex */
public final class c {
    public c(i iVar) {
    }

    public final void a(String name, String state) {
        u uVar;
        SnsMethodCalculate.markStartTimeMs("addState", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity$Companion");
        o.g(name, "name");
        o.g(state, "state");
        SnsMethodCalculate.markStartTimeMs("getMetricsStateHolder", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity$Companion");
        c cVar = SnsJankActivity.f159934t;
        SnsMethodCalculate.markStartTimeMs("access$getMetricsStateHolder$cp", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity");
        s sVar = SnsJankActivity.f159935u;
        SnsMethodCalculate.markEndTimeMs("access$getMetricsStateHolder$cp", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity");
        SnsMethodCalculate.markEndTimeMs("getMetricsStateHolder", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity$Companion");
        if (sVar != null && (uVar = sVar.f429442a) != null) {
            synchronized (uVar.f429447b) {
                long jNanoTime = System.nanoTime();
                uVar.d(name, uVar.f429446a, jNanoTime);
                ((ArrayList) uVar.f429446a).add(new t(jNanoTime, -1L, new v(name, state)));
            }
        }
        SnsMethodCalculate.markEndTimeMs("addState", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity$Companion");
    }

    public final void b(String name) {
        u uVar;
        SnsMethodCalculate.markStartTimeMs("removeState", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity$Companion");
        o.g(name, "name");
        SnsMethodCalculate.markStartTimeMs("getMetricsStateHolder", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity$Companion");
        c cVar = SnsJankActivity.f159934t;
        SnsMethodCalculate.markStartTimeMs("access$getMetricsStateHolder$cp", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity");
        s sVar = SnsJankActivity.f159935u;
        SnsMethodCalculate.markEndTimeMs("access$getMetricsStateHolder$cp", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity");
        SnsMethodCalculate.markEndTimeMs("getMetricsStateHolder", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity$Companion");
        if (sVar != null && (uVar = sVar.f429442a) != null) {
            uVar.d(name, uVar.f429446a, System.nanoTime());
        }
        SnsMethodCalculate.markEndTimeMs("removeState", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity$Companion");
    }
}
