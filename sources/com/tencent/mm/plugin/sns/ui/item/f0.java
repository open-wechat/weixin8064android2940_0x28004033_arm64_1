package com.tencent.mm.plugin.sns.ui.item;

import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import androidx.constraintlayout.widget.Guideline;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.plugin.sns.ui.view.ImageIndicatorView;
import com.tencent.mm.plugin.sns.ui.vs;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import oe2.o1;
import pp2.f5;
import wq4.k94;
import wq4.l94;
import wq4.r50;

/* loaded from: classes4.dex */
public class f0 extends BaseTimeLineItem {
    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public void i(ViewStub viewStub, BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        SnsMethodCalculate.markStartTimeMs("buildContent", "com.tencent.mm.plugin.sns.ui.item.MegaVideoTimeLineItem");
        e0 e0Var = (e0) baseViewHolder;
        if (BaseTimeLineItem.s(e0Var) == null || BaseTimeLineItem.s(e0Var).getParent() == null) {
            e0Var.I0 = e0Var.f159370i.findViewById(R.id.n8j);
            e0Var.H0 = true;
        } else {
            BaseTimeLineItem.s(e0Var).setLayoutResource(R.layout.cro);
            if (!e0Var.H0) {
                e0Var.I0 = BaseTimeLineItem.s(e0Var).inflate();
                e0Var.H0 = true;
            }
        }
        e0Var.K0 = (ImageView) e0Var.I0.findViewById(R.id.n8m);
        e0Var.L0 = (ImageIndicatorView) e0Var.I0.findViewById(R.id.n8k);
        e0Var.M0 = (ImageView) e0Var.I0.findViewById(R.id.n8n);
        e0Var.J0 = (Guideline) e0Var.I0.findViewById(R.id.n8l);
        SnsMethodCalculate.markEndTimeMs("buildContent", "com.tencent.mm.plugin.sns.ui.item.MegaVideoTimeLineItem");
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public void q(BaseTimeLineItem.BaseViewHolder baseViewHolder, int i16, vs vsVar, TimeLineObject timeLineObject, int i17, pp ppVar) {
        r50 r50Var;
        l94 l94Var;
        k94 k94Var;
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.ui.item.MegaVideoTimeLineItem");
        if (timeLineObject != null && (r50Var = timeLineObject.ContentObj) != null && (l94Var = r50Var.f408759t) != null) {
            e0 e0Var = (e0) baseViewHolder;
            if (!x8.L0(l94Var.getList(6)) && (k94Var = (k94) l94Var.getList(6).get(0)) != null) {
                e0Var.K0.setVisibility(0);
                e0Var.L0.setVisibility(8);
                e0Var.J0.setGuidelineEnd(0);
                Pair pairJ = tv0.y.j((int) k94Var.getFloat(2), (int) k94Var.getFloat(3), e0Var.I0.getContext(), false);
                int iIntValue = ((Integer) pairJ.first).intValue();
                int iIntValue2 = ((Integer) pairJ.second).intValue();
                e0Var.I0.getLayoutParams().width = iIntValue;
                e0Var.I0.getLayoutParams().height = iIntValue2;
                e0Var.I0.requestLayout();
                boolean zIsEmpty = TextUtils.isEmpty(k94Var.getString(4));
                b32.l lVar = b32.l.f11570a;
                if (zIsEmpty) {
                    ((f5) bv4.n0.c(f5.class)).getClass();
                    lVar.d(k94Var.getString(1), e0Var.M0, o1.C);
                } else {
                    ((f5) bv4.n0.c(f5.class)).getClass();
                    lVar.d(k94Var.getString(4), e0Var.M0, o1.C);
                }
                e0Var.I0.setTag(timeLineObject);
                e0Var.I0.setOnClickListener(ppVar.f160252j.f160492e);
                o55.r rVarK = ppVar.k();
                View view = e0Var.I0;
                com.tencent.mm.plugin.sns.ui.listener.i iVar = ppVar.f160248f;
                rVarK.j(view, iVar.F, iVar.f159803k);
            }
        }
        h(vsVar, 1);
        SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.ui.item.MegaVideoTimeLineItem");
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public String w() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.item.MegaVideoTimeLineItem");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.item.MegaVideoTimeLineItem");
        return "MegaVideoTimeLineItem";
    }
}
