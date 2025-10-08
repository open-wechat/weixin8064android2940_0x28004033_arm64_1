package com.tencent.mm.plugin.sns.ui.item.improve.handle;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0014J\b\u0010\u0007\u001a\u00020\bH\u0016\u00a8\u0006\t"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/item/improve/handle/ImproveEmojiDesignerShareHandle;", "Lcom/tencent/mm/plugin/sns/ui/item/improve/handle/ImproveOtherTimelineItemHandle;", "()V", "checkClickValid", "", "snsInfo", "Lcom/tencent/mm/plugin/sns/storage/SnsInfo;", "getContentStyle", "", "plugin-sns_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ImproveEmojiDesignerShareHandle extends ImproveOtherTimelineItemHandle {
    public static final ImproveEmojiDesignerShareHandle INSTANCE = new ImproveEmojiDesignerShareHandle();

    private ImproveEmojiDesignerShareHandle() {
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandle
    public boolean checkClickValid(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("checkClickValid", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveEmojiDesignerShareHandle");
        o.g(snsInfo, "snsInfo");
        boolean zCheckMediaValid = checkMediaValid(snsInfo);
        SnsMethodCalculate.markEndTimeMs("checkClickValid", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveEmojiDesignerShareHandle");
        return zCheckMediaValid;
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandle
    public int getContentStyle() {
        SnsMethodCalculate.markStartTimeMs("getContentStyle", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveEmojiDesignerShareHandle");
        SnsMethodCalculate.markEndTimeMs("getContentStyle", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveEmojiDesignerShareHandle");
        return 17;
    }
}
