package com.tencent.mm.plugin.sns.ui.item;

import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.TagImageView;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes4.dex */
public class j0 extends BaseTimeLineItem {
    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public void i(ViewStub viewStub, BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        SnsMethodCalculate.markStartTimeMs("buildContent", "com.tencent.mm.plugin.sns.ui.item.OtherTimeLineItem");
        if (BaseTimeLineItem.s(baseViewHolder) == null || BaseTimeLineItem.s(baseViewHolder).getParent() == null) {
            baseViewHolder.f159361d0 = baseViewHolder.f159370i.findViewById(R.id.jdl);
            baseViewHolder.f159359c0 = true;
        } else {
            BaseTimeLineItem.s(baseViewHolder).setLayoutResource(R.layout.csp);
            if (!baseViewHolder.f159359c0) {
                baseViewHolder.f159361d0 = BaseTimeLineItem.s(baseViewHolder).inflate();
                baseViewHolder.f159359c0 = true;
            }
        }
        View view = baseViewHolder.f159361d0;
        baseViewHolder.f159394u = view;
        baseViewHolder.f159396v = (TagImageView) view.findViewById(R.id.h9t);
        baseViewHolder.f159398w = (ImageView) baseViewHolder.f159394u.findViewById(R.id.nh7);
        baseViewHolder.f159400x = (TextView) baseViewHolder.f159394u.findViewById(R.id.m4o);
        TextView textView = (TextView) baseViewHolder.f159394u.findViewById(R.id.odj);
        baseViewHolder.f159402y = textView;
        textView.setTextColor(this.f159342f.getResources().getColor(R.color.a0c));
        pw3.x0.A0(baseViewHolder.f159396v, this.f159342f);
        SnsMethodCalculate.markEndTimeMs("buildContent", "com.tencent.mm.plugin.sns.ui.item.OtherTimeLineItem");
    }

    /* JADX WARN: Removed duplicated region for block: B:199:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0945  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0c08  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0ddc  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0efe  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x0f0c  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0f19  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0f8e  */
    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q(com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.BaseViewHolder r30, int r31, com.tencent.mm.plugin.sns.ui.vs r32, com.tencent.mm.protocal.protobuf.TimeLineObject r33, int r34, com.tencent.mm.plugin.sns.ui.pp r35) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 4066
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.item.j0.q(com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$BaseViewHolder, int, com.tencent.mm.plugin.sns.ui.vs, com.tencent.mm.protocal.protobuf.TimeLineObject, int, com.tencent.mm.plugin.sns.ui.pp):void");
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public String w() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.item.OtherTimeLineItem");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.item.OtherTimeLineItem");
        return "OtherTimeLineItem";
    }
}
