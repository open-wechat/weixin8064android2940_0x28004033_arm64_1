package com.tencent.mm.plugin.sns.ui.item.improve.handle;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.i1;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.TagImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.w6;
import kotlin.Metadata;
import oh5.l;
import wq4.q84;
import wq4.s84;
import wq4.wm2;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\u000e\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0002\u001a\u000e\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u0000H\u0002\u001a0\u0010\f\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0000H\u0002\u001a0\u0010\r\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0000H\u0002\"\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0010"}, d2 = {"Landroid/view/ViewGroup;", "Lcom/tencent/mm/plugin/sns/ui/TagImageView;", "leftIv", "Landroid/widget/ImageView;", "stateIv", "Lcom/tencent/mm/plugin/sns/storage/SnsInfo;", "snsInfo", "Lcom/tencent/mm/protocal/protobuf/TimeLineObject;", "tlObj", "layout", "Loh5/l;", "", "layoutFinderTopic", "layoutFinderLive", "TAG", "Ljava/lang/String;", "plugin-sns_release"}, k = 2, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class ImproveOtherTimelineItemHandleKt {
    private static final String TAG = "MicroMsg.Improve.ImproveOtherTimelineItemHandle";

    public static final /* synthetic */ l access$layoutFinderLive(SnsInfo snsInfo, TimeLineObject timeLineObject, ViewGroup viewGroup) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("access$layoutFinderLive", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandleKt");
        l lVarLayoutFinderLive = layoutFinderLive(snsInfo, timeLineObject, viewGroup);
        SnsMethodCalculate.markEndTimeMs("access$layoutFinderLive", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandleKt");
        return lVarLayoutFinderLive;
    }

    public static final /* synthetic */ l access$layoutFinderTopic(SnsInfo snsInfo, TimeLineObject timeLineObject, ViewGroup viewGroup) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("access$layoutFinderTopic", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandleKt");
        l lVarLayoutFinderTopic = layoutFinderTopic(snsInfo, timeLineObject, viewGroup);
        SnsMethodCalculate.markEndTimeMs("access$layoutFinderTopic", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandleKt");
        return lVarLayoutFinderTopic;
    }

    public static final /* synthetic */ TagImageView access$leftIv(ViewGroup viewGroup) {
        SnsMethodCalculate.markStartTimeMs("access$leftIv", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandleKt");
        TagImageView tagImageViewLeftIv = leftIv(viewGroup);
        SnsMethodCalculate.markEndTimeMs("access$leftIv", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandleKt");
        return tagImageViewLeftIv;
    }

    public static final /* synthetic */ ImageView access$stateIv(ViewGroup viewGroup) {
        SnsMethodCalculate.markStartTimeMs("access$stateIv", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandleKt");
        ImageView imageViewStateIv = stateIv(viewGroup);
        SnsMethodCalculate.markEndTimeMs("access$stateIv", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandleKt");
        return imageViewStateIv;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final oh5.l layoutFinderLive(com.tencent.mm.plugin.sns.storage.SnsInfo r13, com.tencent.mm.protocal.protobuf.TimeLineObject r14, android.view.ViewGroup r15) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 305
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandleKt.layoutFinderLive(com.tencent.mm.plugin.sns.storage.SnsInfo, com.tencent.mm.protocal.protobuf.TimeLineObject, android.view.ViewGroup):oh5.l");
    }

    private static final l layoutFinderTopic(SnsInfo snsInfo, TimeLineObject timeLineObject, ViewGroup viewGroup) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("layoutFinderTopic", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandleKt");
        Context context = viewGroup.getContext();
        if (timeLineObject.ContentObj.f408755p == null) {
            l lVar = new l("", "");
            SnsMethodCalculate.markEndTimeMs("layoutFinderTopic", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandleKt");
            return lVar;
        }
        String string = context.getString(R.string.v3);
        wm2 wm2Var = timeLineObject.ContentObj.f408755p;
        if (wm2Var != null) {
            string = wm2Var.getInteger(1) == 1 ? a3.f181960a.getString(R.string.jeq, timeLineObject.ContentObj.f408755p.getString(0)) : timeLineObject.ContentObj.f408755p.getString(0);
        }
        TagImageView tagImageViewLeftIv = leftIv(viewGroup);
        if (tagImageViewLeftIv != null) {
            tagImageViewLeftIv.setVisibility(0);
        }
        if (!x8.K0(timeLineObject.ContentObj.f408755p.getString(2))) {
            q84 q84Var = new q84();
            q84Var.f408102g = timeLineObject.ContentObj.f408755p.getString(2);
            q84Var.f408104i = timeLineObject.ContentObj.f408755p.getString(2);
            q84Var.f408100e = 2;
            q84Var.f408106m = 1;
            s84 s84Var = new s84();
            q84Var.f408109p = s84Var;
            q84Var.f408103h = 1;
            s84Var.f409681d = 0.0f;
            s84Var.f409682e = 0.0f;
            q84Var.f408099d = snsInfo.getSnsId();
            i1 i1VarNa = l4.Na();
            String snsId = snsInfo.getSnsId();
            TagImageView tagImageViewLeftIv2 = leftIv(viewGroup);
            int iHashCode = viewGroup.getContext().hashCode();
            w6 w6VarD = w6.d();
            w6VarD.f183871b = timeLineObject.CreateTime;
            i1VarNa.b0(snsId, q84Var, tagImageViewLeftIv2, iHashCode, w6VarD);
        }
        l lVar2 = new l(string, timeLineObject.ContentObj.f408755p.getString(3));
        SnsMethodCalculate.markEndTimeMs("layoutFinderTopic", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandleKt");
        return lVar2;
    }

    private static final TagImageView leftIv(ViewGroup viewGroup) {
        SnsMethodCalculate.markStartTimeMs("leftIv", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandleKt");
        TagImageView tagImageView = (TagImageView) viewGroup.getTag(R.id.h9t);
        SnsMethodCalculate.markEndTimeMs("leftIv", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandleKt");
        return tagImageView;
    }

    private static final ImageView stateIv(ViewGroup viewGroup) {
        SnsMethodCalculate.markStartTimeMs("stateIv", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandleKt");
        ImageView imageView = (ImageView) viewGroup.getTag(R.id.nh7);
        SnsMethodCalculate.markEndTimeMs("stateIv", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandleKt");
        return imageView;
    }
}
