package com.tencent.mm.plugin.sns.ui.item;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.ting.widget.MusicView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes4.dex */
public final class w0 extends BaseTimeLineItem {

    /* renamed from: t, reason: collision with root package name */
    public static final uz3.z f159517t = new uz3.z(null);

    /* renamed from: u, reason: collision with root package name */
    public static final int f159518u = is4.a.b(a3.f181960a, 268);

    public final void G(int i16, MusicView musicView) {
        SnsMethodCalculate.markStartTimeMs("updateMusicViewWidth", "com.tencent.mm.plugin.sns.ui.item.TingMusicTimeLineItem");
        if (musicView == null) {
            SnsMethodCalculate.markEndTimeMs("updateMusicViewWidth", "com.tencent.mm.plugin.sns.ui.item.TingMusicTimeLineItem");
            return;
        }
        ViewGroup.LayoutParams layoutParams = musicView.getLayoutParams();
        boolean z16 = false;
        if (layoutParams != null && layoutParams.width == i16) {
            z16 = true;
        }
        if (!z16) {
            ViewGroup.LayoutParams layoutParams2 = musicView.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = i16;
            } else {
                layoutParams2 = null;
            }
            musicView.setLayoutParams(layoutParams2);
        }
        SnsMethodCalculate.markEndTimeMs("updateMusicViewWidth", "com.tencent.mm.plugin.sns.ui.item.TingMusicTimeLineItem");
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public void i(ViewStub viewStub, BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        SnsMethodCalculate.markStartTimeMs("buildContent", "com.tencent.mm.plugin.sns.ui.item.TingMusicTimeLineItem");
        if (baseViewHolder == null) {
            SnsMethodCalculate.markEndTimeMs("buildContent", "com.tencent.mm.plugin.sns.ui.item.TingMusicTimeLineItem");
            return;
        }
        v0 v0Var = (v0) baseViewHolder;
        ViewStub viewStubS = BaseTimeLineItem.s(baseViewHolder);
        if (viewStubS != null) {
            if (viewStubS.getParent() != null) {
                viewStubS.setLayoutResource(R.layout.csk);
                SnsMethodCalculate.markStartTimeMs("getTingMuicStubHas", "com.tencent.mm.plugin.sns.ui.item.TingMusicTimeLineItem$TingMusicViewHolder");
                boolean z16 = v0Var.H0;
                SnsMethodCalculate.markEndTimeMs("getTingMuicStubHas", "com.tencent.mm.plugin.sns.ui.item.TingMusicTimeLineItem$TingMusicViewHolder");
                if (!z16) {
                    View viewInflate = viewStubS.inflate();
                    View viewFindViewById = viewInflate.findViewById(R.id.o9l);
                    SnsMethodCalculate.markStartTimeMs("setRoot", "com.tencent.mm.plugin.sns.ui.item.TingMusicTimeLineItem$TingMusicViewHolder");
                    v0Var.I0 = viewFindViewById;
                    SnsMethodCalculate.markEndTimeMs("setRoot", "com.tencent.mm.plugin.sns.ui.item.TingMusicTimeLineItem$TingMusicViewHolder");
                    MusicView musicView = (MusicView) viewInflate.findViewById(R.id.qap);
                    SnsMethodCalculate.markStartTimeMs("setMusicView", "com.tencent.mm.plugin.sns.ui.item.TingMusicTimeLineItem$TingMusicViewHolder");
                    v0Var.J0 = musicView;
                    SnsMethodCalculate.markEndTimeMs("setMusicView", "com.tencent.mm.plugin.sns.ui.item.TingMusicTimeLineItem$TingMusicViewHolder");
                    SnsMethodCalculate.markStartTimeMs("setTingMuicStubHas", "com.tencent.mm.plugin.sns.ui.item.TingMusicTimeLineItem$TingMusicViewHolder");
                    v0Var.H0 = true;
                    SnsMethodCalculate.markEndTimeMs("setTingMuicStubHas", "com.tencent.mm.plugin.sns.ui.item.TingMusicTimeLineItem$TingMusicViewHolder");
                }
            } else {
                View viewFindViewById2 = v0Var.f159370i.findViewById(R.id.o9l);
                SnsMethodCalculate.markStartTimeMs("setRoot", "com.tencent.mm.plugin.sns.ui.item.TingMusicTimeLineItem$TingMusicViewHolder");
                v0Var.I0 = viewFindViewById2;
                SnsMethodCalculate.markEndTimeMs("setRoot", "com.tencent.mm.plugin.sns.ui.item.TingMusicTimeLineItem$TingMusicViewHolder");
                MusicView musicView2 = (MusicView) v0Var.f159370i.findViewById(R.id.qap);
                SnsMethodCalculate.markStartTimeMs("setMusicView", "com.tencent.mm.plugin.sns.ui.item.TingMusicTimeLineItem$TingMusicViewHolder");
                v0Var.J0 = musicView2;
                SnsMethodCalculate.markEndTimeMs("setMusicView", "com.tencent.mm.plugin.sns.ui.item.TingMusicTimeLineItem$TingMusicViewHolder");
                SnsMethodCalculate.markStartTimeMs("setTingMuicStubHas", "com.tencent.mm.plugin.sns.ui.item.TingMusicTimeLineItem$TingMusicViewHolder");
                v0Var.H0 = true;
                SnsMethodCalculate.markEndTimeMs("setTingMuicStubHas", "com.tencent.mm.plugin.sns.ui.item.TingMusicTimeLineItem$TingMusicViewHolder");
            }
        }
        MusicView musicViewC = v0Var.c();
        View musicContainer = musicViewC != null ? musicViewC.getMusicContainer() : null;
        SnsMethodCalculate.markStartTimeMs("setMusicMvRoot", "com.tencent.mm.plugin.sns.ui.item.TingMusicTimeLineItem$TingMusicViewHolder");
        v0Var.K0 = musicContainer;
        SnsMethodCalculate.markEndTimeMs("setMusicMvRoot", "com.tencent.mm.plugin.sns.ui.item.TingMusicTimeLineItem$TingMusicViewHolder");
        MusicView musicViewC2 = v0Var.c();
        WeImageView musicMediaIcon = musicViewC2 != null ? musicViewC2.getMusicMediaIcon() : null;
        SnsMethodCalculate.markStartTimeMs("setMusicMediaIcon", "com.tencent.mm.plugin.sns.ui.item.TingMusicTimeLineItem$TingMusicViewHolder");
        v0Var.L0 = musicMediaIcon;
        SnsMethodCalculate.markEndTimeMs("setMusicMediaIcon", "com.tencent.mm.plugin.sns.ui.item.TingMusicTimeLineItem$TingMusicViewHolder");
        SnsMethodCalculate.markEndTimeMs("buildContent", "com.tencent.mm.plugin.sns.ui.item.TingMusicTimeLineItem");
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0121  */
    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q(com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.BaseViewHolder r18, int r19, com.tencent.mm.plugin.sns.ui.vs r20, com.tencent.mm.protocal.protobuf.TimeLineObject r21, int r22, com.tencent.mm.plugin.sns.ui.pp r23) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 645
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.item.w0.q(com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$BaseViewHolder, int, com.tencent.mm.plugin.sns.ui.vs, com.tencent.mm.protocal.protobuf.TimeLineObject, int, com.tencent.mm.plugin.sns.ui.pp):void");
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public String w() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.item.TingMusicTimeLineItem");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.item.TingMusicTimeLineItem");
        return "TingMusicTimeLineItem";
    }
}
