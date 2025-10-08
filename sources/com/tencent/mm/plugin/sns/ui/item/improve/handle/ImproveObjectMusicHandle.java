package com.tencent.mm.plugin.sns.ui.item.improve.handle;

import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import gr1.f;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lq1.x;
import pw3.x0;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0014\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/item/improve/handle/ImproveObjectMusicHandle;", "Lcom/tencent/mm/plugin/sns/ui/item/improve/handle/ImproveOtherTimelineItemHandle;", "", "getContentStyle", "Landroid/view/View;", "layout", "Lcom/tencent/mm/plugin/sns/storage/SnsInfo;", "snsInfo", "Loh5/f0;", "postClickEvent", "<init>", "()V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class ImproveObjectMusicHandle extends ImproveOtherTimelineItemHandle {
    public static final ImproveObjectMusicHandle INSTANCE = new ImproveObjectMusicHandle();

    private ImproveObjectMusicHandle() {
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandle
    public int getContentStyle() {
        SnsMethodCalculate.markStartTimeMs("getContentStyle", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveObjectMusicHandle");
        SnsMethodCalculate.markEndTimeMs("getContentStyle", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveObjectMusicHandle");
        return 4;
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandle
    public void postClickEvent(View layout, SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("postClickEvent", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveObjectMusicHandle");
        o.g(layout, "layout");
        o.g(snsInfo, "snsInfo");
        super.postClickEvent(layout, snsInfo);
        x xVar = (x) n0.c(x.class);
        String strT0 = x0.t0(snsInfo.field_snsId);
        o.f(strT0, "longToString(...)");
        ((f) xVar).ga(12076, "ClickMusicFeedCount", strT0);
        SnsMethodCalculate.markEndTimeMs("postClickEvent", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveObjectMusicHandle");
    }
}
