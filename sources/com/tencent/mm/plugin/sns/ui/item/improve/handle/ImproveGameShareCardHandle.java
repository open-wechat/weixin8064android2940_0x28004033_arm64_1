package com.tencent.mm.plugin.sns.ui.item.improve.handle;

import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.l;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J0\u0010\f\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/item/improve/handle/ImproveGameShareCardHandle;", "Lcom/tencent/mm/plugin/sns/ui/item/improve/handle/ImproveOtherTimelineItemHandle;", "", "getContentStyle", "Lcom/tencent/mm/plugin/sns/storage/SnsInfo;", "snsInfo", "Lcom/tencent/mm/protocal/protobuf/TimeLineObject;", "tlObj", "Landroid/view/ViewGroup;", "layout", "Loh5/l;", "", "handle", "<init>", "()V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class ImproveGameShareCardHandle extends ImproveOtherTimelineItemHandle {
    public static final ImproveGameShareCardHandle INSTANCE = new ImproveGameShareCardHandle();

    private ImproveGameShareCardHandle() {
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandle
    public int getContentStyle() {
        SnsMethodCalculate.markStartTimeMs("getContentStyle", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveGameShareCardHandle");
        SnsMethodCalculate.markEndTimeMs("getContentStyle", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveGameShareCardHandle");
        return 101;
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandle
    public l handle(SnsInfo snsInfo, TimeLineObject tlObj, ViewGroup layout) {
        SnsMethodCalculate.markStartTimeMs("handle", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveGameShareCardHandle");
        o.g(snsInfo, "snsInfo");
        o.g(tlObj, "tlObj");
        o.g(layout, "layout");
        l lVarHandle = super.handle(snsInfo, tlObj, layout);
        if (tlObj.gameShareCardObject == null) {
            SnsMethodCalculate.markEndTimeMs("handle", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveGameShareCardHandle");
            return lVarHandle;
        }
        if (!tlObj.ContentObj.f408750h.isEmpty()) {
            ImageView imageViewAccess$stateIv = ImproveOtherTimelineItemHandleKt.access$stateIv(layout);
            if (imageViewAccess$stateIv != null) {
                imageViewAccess$stateIv.setImageResource(R.raw.shortvideo_play_btn);
            }
            if (tlObj.gameShareCardObject.f398615f == 0) {
                ImageView imageViewAccess$stateIv2 = ImproveOtherTimelineItemHandleKt.access$stateIv(layout);
                if (imageViewAccess$stateIv2 != null) {
                    imageViewAccess$stateIv2.setVisibility(8);
                }
            } else {
                ImageView imageViewAccess$stateIv3 = ImproveOtherTimelineItemHandleKt.access$stateIv(layout);
                if (imageViewAccess$stateIv3 != null) {
                    imageViewAccess$stateIv3.setVisibility(0);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("handle", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveGameShareCardHandle");
        return lVarHandle;
    }
}
