package com.tencent.mm.plugin.sns.ui.item.improve.handle;

import android.content.res.Resources;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.i1;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.TagImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.storage.w6;
import dx3.f;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.l;
import ph5.n0;
import wq4.q84;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J0\u0010\f\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/item/improve/handle/ImproveWNNotePageHandle;", "Lcom/tencent/mm/plugin/sns/ui/item/improve/handle/ImproveOtherTimelineItemHandle;", "", "getContentStyle", "Lcom/tencent/mm/plugin/sns/storage/SnsInfo;", "snsInfo", "Lcom/tencent/mm/protocal/protobuf/TimeLineObject;", "tlObj", "Landroid/view/ViewGroup;", "layout", "Loh5/l;", "", "handle", "<init>", "()V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class ImproveWNNotePageHandle extends ImproveOtherTimelineItemHandle {
    public static final ImproveWNNotePageHandle INSTANCE = new ImproveWNNotePageHandle();

    private ImproveWNNotePageHandle() {
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandle
    public int getContentStyle() {
        SnsMethodCalculate.markStartTimeMs("getContentStyle", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveWNNotePageHandle");
        SnsMethodCalculate.markEndTimeMs("getContentStyle", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveWNNotePageHandle");
        return 26;
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandle
    public l handle(SnsInfo snsInfo, TimeLineObject tlObj, ViewGroup layout) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("handle", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveWNNotePageHandle");
        o.g(snsInfo, "snsInfo");
        o.g(tlObj, "tlObj");
        o.g(layout, "layout");
        l lVarHandle = super.handle(snsInfo, tlObj, layout);
        TagImageView tagImageViewAccess$leftIv = ImproveOtherTimelineItemHandleKt.access$leftIv(layout);
        if (tagImageViewAccess$leftIv != null) {
            tagImageViewAccess$leftIv.setVisibility(0);
        }
        if (!f.a(tlObj).isEmpty()) {
            i1 i1VarNa = l4.Na();
            q84 q84Var = (q84) n0.V(f.a(tlObj));
            TagImageView tagImageViewAccess$leftIv2 = ImproveOtherTimelineItemHandleKt.access$leftIv(layout);
            int iHashCode = layout.getContext().hashCode();
            w6 w6VarD = w6.d();
            w6VarD.f183871b = tlObj.CreateTime;
            i1VarNa.h0(q84Var, tagImageViewAccess$leftIv2, iHashCode, w6VarD, snsInfo.getSnsId());
        } else {
            l4.Na().T(ImproveOtherTimelineItemHandleKt.access$leftIv(layout), -1, R.raw.note_sns_link_default, layout.getContext().hashCode());
        }
        SnsMethodCalculate.markEndTimeMs("handle", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveWNNotePageHandle");
        return lVarHandle;
    }
}
