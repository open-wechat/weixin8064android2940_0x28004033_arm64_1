package com.tencent.mm.plugin.sns.ui.item.improve.handle;

import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import uw2.h;
import vw2.g;
import wq4.ey2;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0010\u0010\u0011J0\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/item/improve/handle/ImproveTimelineItemGameShareHandle;", "Lcom/tencent/mm/plugin/sns/ui/item/improve/handle/ImproveTimelineItemBizHandle;", "Lcom/tencent/mm/plugin/sns/storage/SnsInfo;", "info", "Landroid/view/View;", "view", "", "oldExposedId", "newExposedId", "", "isExposed", "Loh5/f0;", "onViewExposed", "", "GAME_SHARE_EXPOSE", "I", "<init>", "()V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class ImproveTimelineItemGameShareHandle extends ImproveTimelineItemBizHandle {
    private final int GAME_SHARE_EXPOSE = 1;

    @Override // com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveTimelineItemBizHandle
    public void onViewExposed(SnsInfo info, View view, long j16, long j17, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onViewExposed", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveTimelineItemGameShareHandle");
        o.g(info, "info");
        o.g(view, "view");
        if (info.getTimeLine().ContentObj.f408747e == 101 && z16) {
            g gVar = (g) n0.c(g.class);
            String str = info.getTimeLine().Id;
            String str2 = info.getTimeLine().AppInfo.f397209d;
            ey2 ey2Var = info.getTimeLine().gameShareCardObject;
            int i16 = ey2Var != null ? ey2Var.f398615f : 0;
            ey2 ey2Var2 = info.getTimeLine().gameShareCardObject;
            String str3 = ey2Var2 != null ? ey2Var2.f398614e : null;
            if (str3 == null) {
                str3 = "";
            }
            ((h) gVar).fa(str, str2, i16, str3, this.GAME_SHARE_EXPOSE);
        }
        SnsMethodCalculate.markEndTimeMs("onViewExposed", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveTimelineItemGameShareHandle");
    }
}
