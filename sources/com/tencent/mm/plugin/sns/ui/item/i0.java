package com.tencent.mm.plugin.sns.ui.item;

import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.i2;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.plugin.sns.ui.rw;
import com.tencent.mm.plugin.sns.ui.vs;
import com.tencent.mm.plugin.ting.widget.TingCategoryView;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gf5.jx;
import wq4.a96;
import wq4.b96;
import wq4.r50;

/* loaded from: classes4.dex */
public final class i0 extends BaseTimeLineItem {
    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public void i(ViewStub viewStub, BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        SnsMethodCalculate.markStartTimeMs("buildContent", "com.tencent.mm.plugin.sns.ui.item.MusicTingCategoryTimeLineItem");
        if (baseViewHolder == null) {
            SnsMethodCalculate.markEndTimeMs("buildContent", "com.tencent.mm.plugin.sns.ui.item.MusicTingCategoryTimeLineItem");
            return;
        }
        h0 h0Var = (h0) baseViewHolder;
        ViewStub viewStubS = BaseTimeLineItem.s(baseViewHolder);
        if (viewStubS != null) {
            if (viewStubS.getParent() != null) {
                viewStubS.setLayoutResource(R.layout.csm);
                SnsMethodCalculate.markStartTimeMs("getTingCategoryStubHas", "com.tencent.mm.plugin.sns.ui.item.MusicTingCategoryTimeLineItem$MusicTingCategoryViewHolder");
                boolean z16 = h0Var.H0;
                SnsMethodCalculate.markEndTimeMs("getTingCategoryStubHas", "com.tencent.mm.plugin.sns.ui.item.MusicTingCategoryTimeLineItem$MusicTingCategoryViewHolder");
                if (!z16) {
                    View viewFindViewById = viewStubS.inflate().findViewById(R.id.o9f);
                    SnsMethodCalculate.markStartTimeMs("setTingRootView", "com.tencent.mm.plugin.sns.ui.item.MusicTingCategoryTimeLineItem$MusicTingCategoryViewHolder");
                    h0Var.I0 = viewFindViewById;
                    SnsMethodCalculate.markEndTimeMs("setTingRootView", "com.tencent.mm.plugin.sns.ui.item.MusicTingCategoryTimeLineItem$MusicTingCategoryViewHolder");
                    SnsMethodCalculate.markStartTimeMs("setTingCategoryStubHas", "com.tencent.mm.plugin.sns.ui.item.MusicTingCategoryTimeLineItem$MusicTingCategoryViewHolder");
                    h0Var.H0 = true;
                    SnsMethodCalculate.markEndTimeMs("setTingCategoryStubHas", "com.tencent.mm.plugin.sns.ui.item.MusicTingCategoryTimeLineItem$MusicTingCategoryViewHolder");
                }
            } else {
                View viewFindViewById2 = h0Var.f159370i.findViewById(R.id.o9f);
                SnsMethodCalculate.markStartTimeMs("setTingRootView", "com.tencent.mm.plugin.sns.ui.item.MusicTingCategoryTimeLineItem$MusicTingCategoryViewHolder");
                h0Var.I0 = viewFindViewById2;
                SnsMethodCalculate.markEndTimeMs("setTingRootView", "com.tencent.mm.plugin.sns.ui.item.MusicTingCategoryTimeLineItem$MusicTingCategoryViewHolder");
                SnsMethodCalculate.markStartTimeMs("setTingCategoryStubHas", "com.tencent.mm.plugin.sns.ui.item.MusicTingCategoryTimeLineItem$MusicTingCategoryViewHolder");
                h0Var.H0 = true;
                SnsMethodCalculate.markEndTimeMs("setTingCategoryStubHas", "com.tencent.mm.plugin.sns.ui.item.MusicTingCategoryTimeLineItem$MusicTingCategoryViewHolder");
            }
        }
        View viewC = h0Var.c();
        TingCategoryView tingCategoryView = viewC != null ? (TingCategoryView) viewC.findViewById(R.id.o9e) : null;
        SnsMethodCalculate.markStartTimeMs("setTingCategoryView", "com.tencent.mm.plugin.sns.ui.item.MusicTingCategoryTimeLineItem$MusicTingCategoryViewHolder");
        h0Var.J0 = tingCategoryView;
        SnsMethodCalculate.markEndTimeMs("setTingCategoryView", "com.tencent.mm.plugin.sns.ui.item.MusicTingCategoryTimeLineItem$MusicTingCategoryViewHolder");
        SnsMethodCalculate.markEndTimeMs("buildContent", "com.tencent.mm.plugin.sns.ui.item.MusicTingCategoryTimeLineItem");
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public void q(BaseTimeLineItem.BaseViewHolder baseViewHolder, int i16, vs vsVar, TimeLineObject timeLineObject, int i17, pp ppVar) {
        rw rwVar;
        r50 r50Var;
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.ui.item.MusicTingCategoryTimeLineItem");
        if (baseViewHolder == null) {
            SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.ui.item.MusicTingCategoryTimeLineItem");
            return;
        }
        h0 h0Var = (h0) baseViewHolder;
        a96 a96Var = (timeLineObject == null || (r50Var = timeLineObject.ContentObj) == null) ? null : r50Var.A;
        if (a96Var != null) {
            jx jxVarU = x74.d.u(a96Var.f394558e);
            Context context = h0Var.f159370i.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            b96 b96VarC = x74.d.c(context, jxVarU, tv0.v.b(timeLineObject));
            SnsMethodCalculate.markStartTimeMs("getTingCategoryView", "com.tencent.mm.plugin.sns.ui.item.MusicTingCategoryTimeLineItem$MusicTingCategoryViewHolder");
            TingCategoryView tingCategoryView = h0Var.J0;
            SnsMethodCalculate.markEndTimeMs("getTingCategoryView", "com.tencent.mm.plugin.sns.ui.item.MusicTingCategoryTimeLineItem$MusicTingCategoryViewHolder");
            if (tingCategoryView != null) {
                tingCategoryView.setContainerBackgroundColor(tingCategoryView.getContext().getResources().getColor(R.color.f35333d));
                tingCategoryView.g(b96VarC);
            }
        }
        View viewC = h0Var.c();
        if (viewC != null) {
            String str = vsVar != null ? vsVar.f160854h : null;
            if (str == null) {
                str = "";
            }
            viewC.setTag(new i2(timeLineObject, str));
        }
        View viewC2 = h0Var.c();
        if (viewC2 != null) {
            viewC2.setOnClickListener((ppVar == null || (rwVar = ppVar.f160252j) == null) ? null : rwVar.f160495h);
        }
        if (ppVar != null) {
            o55.r rVarK = ppVar.k();
            View viewC3 = h0Var.c();
            com.tencent.mm.plugin.sns.ui.listener.i iVar = ppVar.f160248f;
            rVarK.j(viewC3, iVar != null ? iVar.f159818z : null, iVar.f159803k);
        }
        SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.ui.item.MusicTingCategoryTimeLineItem");
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public String w() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.item.MusicTingCategoryTimeLineItem");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.item.MusicTingCategoryTimeLineItem");
        return "MusicTingCategoryTimeLineItem";
    }
}
