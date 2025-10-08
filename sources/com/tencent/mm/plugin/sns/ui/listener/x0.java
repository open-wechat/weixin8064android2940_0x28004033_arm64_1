package com.tencent.mm.plugin.sns.ui.listener;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.TagImageView;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import vr.v1;
import wq4.q84;
import yy0.o1;

/* loaded from: classes4.dex */
public class x0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f159857d;

    public x0(i iVar) {
        this.f159857d = iVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        TagImageView tagImageView;
        MMImageView mMImageView;
        SnsInfo snsInfo;
        ADInfo aDInfoU;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$42");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$42", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Object tag = view.getTag();
        if (tag instanceof BaseTimeLineItem.BaseViewHolder) {
            BaseTimeLineItem.BaseViewHolder baseViewHolder = (BaseTimeLineItem.BaseViewHolder) view.getTag();
            SnsInfo snsInfoA = com.tencent.mm.plugin.sns.storage.g1.a(baseViewHolder.f159360d);
            tagImageView = baseViewHolder.f159396v;
            snsInfo = snsInfoA;
            mMImageView = null;
        } else if (tag instanceof SnsInfo) {
            snsInfo = (SnsInfo) tag;
            mMImageView = (MMImageView) view.getTag(R.id.i2r);
            tagImageView = null;
        } else {
            tagImageView = null;
            mMImageView = null;
            snsInfo = null;
        }
        if (snsInfo != null) {
            AdSnsInfo adSnsInfo = snsInfo.getAdSnsInfo();
            boolean zIsAd = snsInfo.isAd();
            i iVar = this.f159857d;
            if (zIsAd) {
                ADInfo aDInfoU2 = i.u(iVar, snsInfo);
                if (snsInfo.getAdXml().isLandingPagesAd() && mx3.z0.u(snsInfo.getAdSnsInfo().field_adxml)) {
                    String strA = mx3.z0.a(snsInfo);
                    if (!x8.K0(strA)) {
                        adSnsInfo.field_adxml = strA;
                    }
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    int width = view.getWidth();
                    int height = view.getHeight();
                    if (tagImageView != null) {
                        tagImageView.getLocationInWindow(iArr);
                        width = tagImageView.getWidth();
                        height = tagImageView.getHeight();
                    } else if (mMImageView != null) {
                        mMImageView.getLocationInWindow(iArr);
                        width = mMImageView.getWidth();
                        height = mMImageView.getHeight();
                    }
                    Intent intent = new Intent();
                    intent.putExtra("img_gallery_left", iArr[0]);
                    intent.putExtra("img_gallery_top", iArr[1]);
                    intent.putExtra("img_gallery_width", width);
                    intent.putExtra("img_gallery_height", height);
                    intent.putExtra("sns_landing_pages_share_sns_id", snsInfo.getSnsId());
                    intent.putExtra("sns_landing_pages_rawSnsId", snsInfo.getTimeLine().Id);
                    intent.putExtra("sns_landing_pages_ux_info", snsInfo.getUxinfo());
                    TimeLineObject timeLine = snsInfo.getTimeLine();
                    if (timeLine != null) {
                        LinkedList linkedList = timeLine.ContentObj.f408750h;
                        if (linkedList.size() > 0) {
                            intent.putExtra("sns_landing_pages_share_thumb_url", ((q84) linkedList.get(0)).f408104i);
                        }
                    }
                    String str = snsInfo.getAdSnsInfo().field_adxml;
                    fs3.g.b(i.s(iVar), intent, str);
                    intent.putExtra("sns_landig_pages_from_source", i.o(iVar) == 2 ? 16 : i.o(iVar) == 1 ? 10 : 9);
                    intent.putExtra("sns_landing_pages_xml", str);
                    intent.putExtra("sns_landing_pages_rec_src", snsInfo.getAdRecSrc());
                    intent.putExtra("sns_landing_pages_xml_prefix", gl.m.COL_ADXML);
                    intent.putExtra("sns_landing_pages_need_enter_and_exit_animation", true);
                    intent.putExtra("sns_landing_is_native_sight_ad", true);
                    intent.putExtra("sns_landing_page_start_time", System.currentTimeMillis());
                    Activity activityS = i.s(iVar);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(intent);
                    Collections.reverse(arrayList2);
                    ie0.a.d(activityS, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$42", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    activityS.startActivity((Intent) arrayList2.get(0));
                    ie0.a.f(activityS, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$42", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    i.s(iVar).overridePendingTransition(0, 0);
                    pw3.x0.x0(new SnsAdClick(i.o(iVar), i.o(iVar) == 0 ? 1 : 2, snsInfo.field_snsId, 23, 21));
                    ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$42", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$42");
                    return;
                }
                if (aDInfoU2 != null && aDInfoU2.adActionType == 1) {
                    Intent intent2 = new Intent();
                    intent2.putExtra("key_card_id", aDInfoU2.adActionCardTpId);
                    intent2.putExtra("key_card_ext", aDInfoU2.adActionCardExt);
                    intent2.putExtra("key_from_scene", 21);
                    intent2.putExtra("key_stastic_scene", 15);
                    oq4.l.j(i.s(iVar), "card", ".ui.CardDetailUI", intent2, null);
                    pw3.x0.x0(new SnsAdClick(i.o(iVar), i.o(iVar) == 0 ? 1 : 2, snsInfo.field_snsId, 23, 11));
                    ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$42", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$42");
                    return;
                }
                if (i.g(iVar, aDInfoU2, snsInfo, false)) {
                    pw3.x0.x0(new SnsAdClick(i.o(iVar), i.o(iVar) == 0 ? 1 : 2, snsInfo.field_snsId, 23, 31));
                    ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$42", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$42");
                    return;
                }
            }
            SnsAdClick snsAdClick = new SnsAdClick(i.o(iVar), i.o(iVar) == 0 ? 1 : 2, snsInfo.field_snsId, 23, 0);
            pw3.x0.x0(snsAdClick);
            String adInfoLink = snsInfo.getAdInfoLink();
            if (x8.K0(adInfoLink)) {
                adInfoLink = snsInfo.getAdLink();
            }
            m2.j("MicroMsg.TimelineClickListener", "linkAdClick, adlink url " + adInfoLink + " " + snsInfo.getAdXml().webrightBar, null);
            Intent intent3 = new Intent();
            boolean z16 = o1.f440474x ? false : snsInfo.getAdXml().webrightBar == 0;
            if (snsInfo.isAd() && (aDInfoU = i.u(iVar, snsInfo)) != null) {
                intent3.putExtra("KsnsViewId", aDInfoU.viewId);
                adInfoLink = pw3.x0.b(adInfoLink, aDInfoU.uxInfo);
                pw3.x0.c(intent3, aDInfoU.uxInfo);
            }
            intent3.putExtra("KRightBtn", z16);
            Bundle bundle = new Bundle();
            bundle.putParcelable("KSnsAdTag", snsAdClick);
            bundle.putString("key_snsad_statextstr", adSnsInfo.getTimeLine().statExtStr);
            intent3.putExtra("jsapiargs", bundle);
            intent3.putExtra("rawUrl", adInfoLink);
            intent3.putExtra("useJs", true);
            intent3.putExtra("srcUsername", snsInfo.field_userName);
            intent3.putExtra("stastic_scene", 15);
            intent3.putExtra("KPublisherId", "sns_" + pw3.x0.t0(snsInfo.field_snsId));
            intent3.putExtra("pre_username", snsInfo.field_userName);
            intent3.putExtra("prePublishId", "sns_" + pw3.x0.t0(snsInfo.field_snsId));
            intent3.putExtra("preUsername", snsInfo.field_userName);
            iVar.v(intent3);
            ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.z(intent3, i.s(iVar));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$42", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$42");
    }
}
