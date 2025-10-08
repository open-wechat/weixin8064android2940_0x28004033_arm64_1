package com.tencent.mm.plugin.sns.ui.item;

import android.view.ViewStub;
import android.widget.ImageView;
import androidx.constraintlayout.widget.Guideline;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.view.ImageIndicatorView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class v extends BaseTimeLineItem {

    /* renamed from: t, reason: collision with root package name */
    public final Map f159515t = new HashMap();

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public void i(ViewStub viewStub, BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        SnsMethodCalculate.markStartTimeMs("buildContent", "com.tencent.mm.plugin.sns.ui.item.FinderMediaTimeLineItem");
        u uVar = (u) baseViewHolder;
        if (BaseTimeLineItem.s(baseViewHolder) == null || BaseTimeLineItem.s(baseViewHolder).getParent() == null) {
            uVar.I0 = baseViewHolder.f159370i.findViewById(R.id.n8j);
            uVar.H0 = true;
        } else {
            BaseTimeLineItem.s(baseViewHolder).setLayoutResource(R.layout.cro);
            if (!uVar.H0) {
                uVar.I0 = BaseTimeLineItem.s(baseViewHolder).inflate();
                uVar.H0 = true;
            }
        }
        uVar.K0 = (ImageView) uVar.I0.findViewById(R.id.n8m);
        uVar.L0 = (ImageIndicatorView) uVar.I0.findViewById(R.id.n8k);
        uVar.M0 = (ImageView) uVar.I0.findViewById(R.id.n8n);
        uVar.J0 = (Guideline) uVar.I0.findViewById(R.id.n8l);
        SnsMethodCalculate.markEndTimeMs("buildContent", "com.tencent.mm.plugin.sns.ui.item.FinderMediaTimeLineItem");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003b  */
    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q(com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.BaseViewHolder r22, int r23, com.tencent.mm.plugin.sns.ui.vs r24, com.tencent.mm.protocal.protobuf.TimeLineObject r25, int r26, com.tencent.mm.plugin.sns.ui.pp r27) {
        /*
            Method dump skipped, instructions count: 481
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.item.v.q(com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$BaseViewHolder, int, com.tencent.mm.plugin.sns.ui.vs, com.tencent.mm.protocal.protobuf.TimeLineObject, int, com.tencent.mm.plugin.sns.ui.pp):void");
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public String w() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.item.FinderMediaTimeLineItem");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.item.FinderMediaTimeLineItem");
        return "FinderMediaTimeLineItem";
    }
}
