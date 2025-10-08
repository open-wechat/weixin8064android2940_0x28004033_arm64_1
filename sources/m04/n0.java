package m04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes4.dex */
public abstract class n0 {
    public static final void a(l1 l1Var, MMActivity context, String url, long j16) {
        SnsMethodCalculate.markStartTimeMs("addReadOriginTextChoose", "com.tencent.mm.plugin.sns.ui.sheet.ImageExcerptKt");
        kotlin.jvm.internal.o.g(l1Var, "<this>");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(url, "url");
        l1Var.d().f198465o = new m0(l1Var, context, url, j16);
        SnsMethodCalculate.markEndTimeMs("addReadOriginTextChoose", "com.tencent.mm.plugin.sns.ui.sheet.ImageExcerptKt");
    }
}
