package tz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;
import wq4.q84;

/* loaded from: classes4.dex */
public final class r {
    public r(kotlin.jvm.internal.i iVar) {
    }

    public final s a(q84 media) {
        SnsMethodCalculate.markStartTimeMs("getReport", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter$Companion");
        kotlin.jvm.internal.o.g(media, "media");
        s sVar = (s) s.e().get(media.f408099d);
        if (sVar != null) {
            SnsMethodCalculate.markEndTimeMs("getReport", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter$Companion");
            return sVar;
        }
        s sVar2 = new s(media, null);
        HashMap mapE = s.e();
        String Id = media.f408099d;
        kotlin.jvm.internal.o.f(Id, "Id");
        mapE.put(Id, sVar2);
        SnsMethodCalculate.markEndTimeMs("getReport", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter$Companion");
        return sVar2;
    }
}
