package mz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Map;
import oh5.l;
import ph5.c1;

/* loaded from: classes3.dex */
public final class d implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f307841a;

    public d(String str) {
        this.f307841a = str;
    }

    @Override // tq1.a
    public final Map b(String str) {
        SnsMethodCalculate.markStartTimeMs("getDynamicParams", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView$publishSuccess$2$1");
        Map mapJ = c1.j(new l("sns_tips_status", 3), new l("sns_feed_id", this.f307841a));
        SnsMethodCalculate.markEndTimeMs("getDynamicParams", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView$publishSuccess$2$1");
        return mapJ;
    }
}
