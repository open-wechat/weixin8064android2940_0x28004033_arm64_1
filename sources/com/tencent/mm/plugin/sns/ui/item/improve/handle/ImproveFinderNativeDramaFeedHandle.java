package com.tencent.mm.plugin.sns.ui.item.improve.handle;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/item/improve/handle/ImproveFinderNativeDramaFeedHandle;", "Lcom/tencent/mm/plugin/sns/ui/item/improve/handle/ImproveFinderShareHandle;", "()V", "getContentStyle", "", "plugin-sns_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ImproveFinderNativeDramaFeedHandle extends ImproveFinderShareHandle {
    public static final ImproveFinderNativeDramaFeedHandle INSTANCE = new ImproveFinderNativeDramaFeedHandle();

    private ImproveFinderNativeDramaFeedHandle() {
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveFinderShareHandle, com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandle
    public int getContentStyle() {
        SnsMethodCalculate.markStartTimeMs("getContentStyle", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveFinderNativeDramaFeedHandle");
        SnsMethodCalculate.markEndTimeMs("getContentStyle", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveFinderNativeDramaFeedHandle");
        return 59;
    }
}
