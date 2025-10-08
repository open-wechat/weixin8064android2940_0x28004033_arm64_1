package mz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Map;
import oh5.l;
import ph5.c1;

/* loaded from: classes3.dex */
public final class g implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public static final g f307846a = new g();

    @Override // tq1.a
    public final Map b(String str) {
        SnsMethodCalculate.markStartTimeMs("getDynamicParams", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView$updateProgress$1$1");
        Map mapJ = c1.j(new l("sns_tips_status", 1), new l("sns_feed_id", 0));
        SnsMethodCalculate.markEndTimeMs("getDynamicParams", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView$updateProgress$1$1");
        return mapJ;
    }
}
