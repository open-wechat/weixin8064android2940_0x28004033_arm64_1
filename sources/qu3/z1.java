package qu3;

import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import wq4.q84;
import wq4.r50;

/* loaded from: classes4.dex */
public abstract class z1 {
    public static q84 a(BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        TimeLineObject timeLineObject;
        SnsMethodCalculate.markStartTimeMs("getMediaObj", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineViewHolderHelper");
        if (baseViewHolder == null || (timeLineObject = baseViewHolder.timeLineObject) == null) {
            SnsMethodCalculate.markEndTimeMs("getMediaObj", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineViewHolderHelper");
            return null;
        }
        q84 q84VarB = b(timeLineObject);
        SnsMethodCalculate.markEndTimeMs("getMediaObj", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineViewHolderHelper");
        return q84VarB;
    }

    public static q84 b(TimeLineObject timeLineObject) {
        r50 r50Var;
        SnsMethodCalculate.markStartTimeMs("getMediaObj", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineViewHolderHelper");
        if (timeLineObject == null || (r50Var = timeLineObject.ContentObj) == null || bv3.b0.b(r50Var.f408750h)) {
            SnsMethodCalculate.markEndTimeMs("getMediaObj", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineViewHolderHelper");
            return null;
        }
        q84 q84Var = (q84) r50Var.f408750h.get(0);
        SnsMethodCalculate.markEndTimeMs("getMediaObj", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineViewHolderHelper");
        return q84Var;
    }

    public static mt3.a1 c(pp ppVar) {
        com.tencent.mm.plugin.sns.ui.l1 l1Var;
        SnsMethodCalculate.markStartTimeMs("getSnsAdStatistic", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineViewHolderHelper");
        if (ppVar == null || (l1Var = ppVar.f160244b) == null) {
            SnsMethodCalculate.markEndTimeMs("getSnsAdStatistic", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineViewHolderHelper");
            return null;
        }
        mt3.a1 a1Var = l1Var.f159688c;
        SnsMethodCalculate.markEndTimeMs("getSnsAdStatistic", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineViewHolderHelper");
        return a1Var;
    }

    public static String d(BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        TimeLineObject timeLineObject;
        SnsMethodCalculate.markStartTimeMs("getTimeLineId", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineViewHolderHelper");
        SnsMethodCalculate.markStartTimeMs("getTimeLineObject", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineViewHolderHelper");
        if (baseViewHolder != null) {
            timeLineObject = baseViewHolder.timeLineObject;
            SnsMethodCalculate.markEndTimeMs("getTimeLineObject", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineViewHolderHelper");
        } else {
            SnsMethodCalculate.markEndTimeMs("getTimeLineObject", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineViewHolderHelper");
            timeLineObject = null;
        }
        if (timeLineObject == null) {
            SnsMethodCalculate.markEndTimeMs("getTimeLineId", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineViewHolderHelper");
            return "";
        }
        String str = timeLineObject.Id;
        SnsMethodCalculate.markEndTimeMs("getTimeLineId", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineViewHolderHelper");
        return str;
    }
}
