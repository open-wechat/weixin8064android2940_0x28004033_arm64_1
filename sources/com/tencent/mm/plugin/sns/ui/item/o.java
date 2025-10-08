package com.tencent.mm.plugin.sns.ui.item;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.TagImageView;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes4.dex */
public class o extends BaseTimeLineItem {
    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public void i(ViewStub viewStub, BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        SnsMethodCalculate.markStartTimeMs("buildContent", "com.tencent.mm.plugin.sns.ui.item.CollapseTimelineItem");
        int iRa = l4.Ra();
        if (BaseTimeLineItem.s(baseViewHolder) == null) {
            baseViewHolder.f159361d0 = baseViewHolder.f159370i.findViewById(R.id.cgy);
            baseViewHolder.f159359c0 = true;
        } else if (!baseViewHolder.f159359c0) {
            BaseTimeLineItem.s(baseViewHolder).setLayoutResource(R.layout.csg);
            baseViewHolder.f159361d0 = BaseTimeLineItem.s(baseViewHolder).inflate();
            baseViewHolder.f159359c0 = true;
        }
        baseViewHolder.f159396v = (TagImageView) baseViewHolder.f159361d0.findViewById(R.id.chp);
        baseViewHolder.f159398w = (ImageView) baseViewHolder.f159361d0.findViewById(R.id.nh7);
        baseViewHolder.f159402y = (TextView) baseViewHolder.f159361d0.findViewById(R.id.ch7);
        View view = baseViewHolder.f159361d0;
        SnsMethodCalculate.markStartTimeMs("setContentSize", "com.tencent.mm.plugin.sns.ui.item.CollapseTimelineItem");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = iRa;
        layoutParams.width = iRa;
        view.setLayoutParams(layoutParams);
        SnsMethodCalculate.markEndTimeMs("setContentSize", "com.tencent.mm.plugin.sns.ui.item.CollapseTimelineItem");
        pw3.x0.A0(baseViewHolder.f159396v, this.f159342f);
        SnsMethodCalculate.markEndTimeMs("buildContent", "com.tencent.mm.plugin.sns.ui.item.CollapseTimelineItem");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0080  */
    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q(com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.BaseViewHolder r20, int r21, com.tencent.mm.plugin.sns.ui.vs r22, com.tencent.mm.protocal.protobuf.TimeLineObject r23, int r24, com.tencent.mm.plugin.sns.ui.pp r25) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 261
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.item.o.q(com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$BaseViewHolder, int, com.tencent.mm.plugin.sns.ui.vs, com.tencent.mm.protocal.protobuf.TimeLineObject, int, com.tencent.mm.plugin.sns.ui.pp):void");
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public String w() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.item.CollapseTimelineItem");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.item.CollapseTimelineItem");
        return "CollapseTimelineItem";
    }
}
