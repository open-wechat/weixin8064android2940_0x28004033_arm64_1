package com.tencent.mm.plugin.sns.ui.item;

import android.view.View;
import android.view.ViewStub;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.AsyncTextView;
import com.tencent.mm.plugin.sns.ui.MaskImageView;
import com.tencent.mm.plugin.sns.ui.MaskImageWithLivePhotoTagView;
import com.tencent.mm.plugin.sns.ui.PhotosContent;
import com.tencent.mm.plugin.sns.ui.TagImageView;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.plugin.sns.ui.qh;
import com.tencent.mm.plugin.sns.ui.sk;
import com.tencent.mm.plugin.sns.ui.vs;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.w6;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import nt0.w1;
import wq4.hx5;
import wq4.r84;

/* loaded from: classes4.dex */
public class b0 extends BaseTimeLineItem {
    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public void i(ViewStub viewStub, BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        SnsMethodCalculate.markStartTimeMs("buildContent", "com.tencent.mm.plugin.sns.ui.item.HBRewardTimeLineItem");
        baseViewHolder.L.setImageResource(R.drawable.alj);
        AsyncTextView asyncTextView = baseViewHolder.f159374k;
        asyncTextView.setTextColor(asyncTextView.getContext().getResources().getColor(R.color.f36314a31));
        if (BaseTimeLineItem.s(baseViewHolder) != null) {
            BaseTimeLineItem.s(baseViewHolder).setLayoutResource(R.layout.f45510cs2);
            if (!baseViewHolder.f159386q) {
                baseViewHolder.T = (PhotosContent) BaseTimeLineItem.s(baseViewHolder).inflate();
                baseViewHolder.f159386q = true;
            }
        } else {
            baseViewHolder.T = (PhotosContent) baseViewHolder.f159370i.findViewById(R.id.gxb);
            baseViewHolder.f159386q = true;
        }
        m2.j("MiroMsg.HBRewardTimeLineItem", "viewtype " + this.f159343g, null);
        MaskImageWithLivePhotoTagView maskImageWithLivePhotoTagView = (MaskImageWithLivePhotoTagView) baseViewHolder.T.findViewById(sk.f160590h[0]);
        MaskImageView imageView = maskImageWithLivePhotoTagView.getImageView();
        baseViewHolder.T.b(imageView);
        baseViewHolder.T.c(maskImageWithLivePhotoTagView.getLivePhotoTagView());
        baseViewHolder.T.a(maskImageWithLivePhotoTagView);
        imageView.setOnClickListener(this.f159344h.f160248f.f159807o);
        SnsMethodCalculate.markEndTimeMs("buildContent", "com.tencent.mm.plugin.sns.ui.item.HBRewardTimeLineItem");
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public void q(BaseTimeLineItem.BaseViewHolder baseViewHolder, int i16, vs vsVar, TimeLineObject timeLineObject, int i17, pp ppVar) {
        String str;
        String str2;
        hx5 hx5Var;
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.ui.item.HBRewardTimeLineItem");
        String str3 = vsVar.f160854h;
        View view = baseViewHolder.f159389r0;
        if (view != null) {
            if (!vsVar.A || (hx5Var = baseViewHolder.snsobj.SnsRedEnvelops) == null || hx5Var.f401132d <= 0) {
                view.setBackgroundResource(R.drawable.f38621c63);
            } else {
                view.setBackgroundResource(R.drawable.f38622c64);
            }
        }
        TagImageView tagImageViewG = baseViewHolder.T.g(0);
        new ArrayList().add(tagImageViewG);
        qh qhVar = new qh();
        qhVar.f160373a = str3;
        qhVar.f160374b = 0;
        qhVar.f160376d = this.f159345i;
        if (tagImageViewG != null) {
            tagImageViewG.setTag(qhVar);
        }
        r84 r84Var = vsVar.Z;
        baseViewHolder.f159369h0 = r84Var;
        if (r84Var == null) {
            str = "com.tencent.mm.plugin.sns.ui.item.HBRewardTimeLineItem";
            str2 = "fillItem";
            m2.e("MiroMsg.HBRewardTimeLineItem", "mediaPostInfo is null " + vsVar.f160854h, null);
        } else if (w1.s().equals(timeLineObject.UserName)) {
            baseViewHolder.T.setVisibility(0);
            sk skVar = ppVar.f160253k;
            PhotosContent photosContent = baseViewHolder.T;
            String str4 = vsVar.f160854h;
            int iHashCode = this.f159342f.hashCode();
            boolean z16 = vsVar.f160863q;
            boolean z17 = this.f159345i;
            w6 w6VarD = w6.d();
            w6VarD.f183871b = timeLineObject.CreateTime;
            str = "com.tencent.mm.plugin.sns.ui.item.HBRewardTimeLineItem";
            skVar.c(photosContent, timeLineObject, str4, null, null, iHashCode, i17, i16, z16, z17, w6VarD, true);
            str2 = "fillItem";
        } else {
            str = "com.tencent.mm.plugin.sns.ui.item.HBRewardTimeLineItem";
            if (vsVar.D) {
                baseViewHolder.T.setVisibility(0);
                sk skVar2 = ppVar.f160253k;
                PhotosContent photosContent2 = baseViewHolder.T;
                String str5 = vsVar.f160854h;
                int iHashCode2 = this.f159342f.hashCode();
                boolean z18 = vsVar.f160863q;
                boolean z19 = this.f159345i;
                w6 w6VarD2 = w6.d();
                w6VarD2.f183871b = timeLineObject.CreateTime;
                str2 = "fillItem";
                skVar2.c(photosContent2, timeLineObject, str5, null, null, iHashCode2, i17, i16, z18, z19, w6VarD2, false);
            } else {
                str2 = "fillItem";
                if (r84Var.D == 0) {
                    baseViewHolder.T.setVisibility(0);
                    sk skVar3 = ppVar.f160253k;
                    PhotosContent photosContent3 = baseViewHolder.T;
                    String str6 = vsVar.f160854h;
                    int iHashCode3 = this.f159342f.hashCode();
                    boolean z26 = vsVar.f160863q;
                    boolean z27 = this.f159345i;
                    w6 w6VarD3 = w6.d();
                    w6VarD3.f183871b = timeLineObject.CreateTime;
                    skVar3.c(photosContent3, timeLineObject, str6, null, null, iHashCode3, i17, i16, z26, z27, w6VarD3, true);
                } else {
                    m2.e("MiroMsg.HBRewardTimeLineItem", "mediaPostInfo.hbStatus is " + r84Var.D, null);
                }
            }
        }
        h(vsVar, 1);
        SnsMethodCalculate.markEndTimeMs(str2, str);
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public String w() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.item.HBRewardTimeLineItem");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.item.HBRewardTimeLineItem");
        return "HBRewardTimeLineItem";
    }
}
