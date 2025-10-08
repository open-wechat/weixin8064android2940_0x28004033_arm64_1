package com.tencent.mm.plugin.sns.ui.listener;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SnsAdLivingStreamJumpEvent;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import mt3.n1;
import mt3.o1;
import mt3.s1;
import nr3.u4;
import vr.v1;
import wq4.q84;

/* loaded from: classes4.dex */
public class c1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f159760d;

    public c1(i iVar) {
        this.f159760d = iVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str;
        i iVar;
        int i16;
        String strE;
        ADInfo aDInfoU;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$6");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getTag() == null || !(view.getTag() instanceof Long)) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$6");
            return;
        }
        AdSnsInfo adSnsInfoX0 = l4.Ba().x0(((Long) view.getTag()).longValue());
        SnsInfo snsInfoConvertToSnsInfo = adSnsInfoX0.convertToSnsInfo();
        o1 o1Var = o1.Sight;
        n1 n1Var = n1.DetailTimeline;
        SnsInfo snsInfoConvertToSnsInfo2 = adSnsInfoX0.convertToSnsInfo();
        i iVar2 = this.f159760d;
        s1.a(o1Var, n1Var, snsInfoConvertToSnsInfo2, i.o(iVar2));
        adSnsInfoX0.getSource();
        String adInfoLink = snsInfoConvertToSnsInfo.getAdInfoLink();
        if (x8.K0(adInfoLink)) {
            adInfoLink = snsInfoConvertToSnsInfo.getAdLink();
        }
        String str2 = adInfoLink;
        if (snsInfoConvertToSnsInfo.isAd()) {
            m2.j("MicroMsg.TimelineClickListener", "ad ontag click", null);
            ADInfo aDInfoU2 = i.u(iVar2, snsInfoConvertToSnsInfo);
            if (com.tencent.mm.plugin.sns.ad.widget.living.v.a(snsInfoConvertToSnsInfo)) {
                SnsAdLivingStreamJumpEvent snsAdLivingStreamJumpEvent = new SnsAdLivingStreamJumpEvent();
                snsAdLivingStreamJumpEvent.f52135g.f212446a = pw3.x0.V(snsInfoConvertToSnsInfo);
                snsAdLivingStreamJumpEvent.e();
            }
            Object tag = view.getTag(R.id.n4g);
            if ((tag instanceof au3.k) && i.c(iVar2) != null) {
                i.c(iVar2).w((au3.k) tag);
            }
            au3.x xVarJ = au3.x.j(view);
            if (i.d(iVar2, snsInfoConvertToSnsInfo)) {
                i.e(iVar2, view, snsInfoConvertToSnsInfo, xVarJ);
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$6");
                return;
            }
            str = "MicroMsg.TimelineClickListener";
            if (pw3.l0.K(i.s(iVar2), snsInfoConvertToSnsInfo, aDInfoU2, i.o(iVar2), iVar2.f159800h, 3, 0)) {
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$6");
                return;
            }
            if (aDInfoU2 != null && aDInfoU2.adActionType == 1) {
                Intent intent = new Intent();
                intent.putExtra("key_card_id", aDInfoU2.adActionCardTpId);
                intent.putExtra("key_card_ext", aDInfoU2.adActionCardExt);
                intent.putExtra("key_from_scene", 21);
                intent.putExtra("key_stastic_scene", 15);
                oq4.l.j(i.s(iVar2), "card", ".ui.CardDetailUI", intent, null);
                SnsAdClick snsAdClick = new SnsAdClick(i.o(iVar2), i.o(iVar2) == 0 ? 1 : 2, snsInfoConvertToSnsInfo.field_snsId, 3, 11);
                pw3.l0.e(snsAdClick, iVar2.f159800h, snsInfoConvertToSnsInfo, 3);
                pw3.x0.x0(snsAdClick);
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$6");
                return;
            }
            iVar = iVar2;
            i16 = 3;
            if (aDInfoU2 == null || aDInfoU2.adActionType != 3) {
                if (i.g(iVar, aDInfoU2, snsInfoConvertToSnsInfo, false)) {
                    SnsAdClick snsAdClick2 = new SnsAdClick(i.o(iVar), i.o(iVar) == 0 ? 1 : 2, snsInfoConvertToSnsInfo.field_snsId, 3, 31);
                    pw3.l0.e(snsAdClick2, iVar.f159800h, snsInfoConvertToSnsInfo, 3);
                    pw3.x0.x0(snsAdClick2);
                    ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$6");
                    return;
                }
                if (u4.b(i.s(iVar), snsInfoConvertToSnsInfo.getAdXml(), snsInfoConvertToSnsInfo.getAdInfo(), snsInfoConvertToSnsInfo.field_snsId, 2)) {
                    SnsAdClick snsAdClick3 = new SnsAdClick(i.o(iVar), i.o(iVar) == 0 ? 1 : 2, snsInfoConvertToSnsInfo.field_snsId, 3, 41);
                    pw3.l0.e(snsAdClick3, iVar.f159800h, snsInfoConvertToSnsInfo, 3);
                    pw3.x0.x0(snsAdClick3);
                    ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$6");
                    return;
                }
                if (i.d(iVar, snsInfoConvertToSnsInfo)) {
                    i.e(iVar, view, snsInfoConvertToSnsInfo, xVarJ);
                    ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$6");
                    return;
                }
            } else if (snsInfoConvertToSnsInfo.getAdXml().isLandingPagesAd() && mx3.z0.u(snsInfoConvertToSnsInfo.getAdSnsInfo().field_adxml)) {
                String strA = mx3.z0.a(snsInfoConvertToSnsInfo);
                if (!x8.K0(strA)) {
                    adSnsInfoX0.field_adxml = strA;
                }
                Intent intent2 = new Intent();
                intent2.putExtra("sns_landing_pages_share_sns_id", snsInfoConvertToSnsInfo.getSnsId());
                intent2.putExtra("sns_landing_pages_rawSnsId", snsInfoConvertToSnsInfo.getTimeLine().Id);
                intent2.putExtra("sns_landing_pages_ux_info", snsInfoConvertToSnsInfo.getUxinfo());
                intent2.putExtra("sns_landing_pages_aid", snsInfoConvertToSnsInfo.getAid());
                intent2.putExtra("sns_landing_pages_traceid", snsInfoConvertToSnsInfo.getTraceid());
                TimeLineObject timeLine = snsInfoConvertToSnsInfo.getTimeLine();
                if (timeLine != null) {
                    LinkedList linkedList = timeLine.ContentObj.f408750h;
                    if (linkedList.size() > 0) {
                        intent2.putExtra("sns_landing_pages_share_thumb_url", ((q84) linkedList.get(0)).f408104i);
                    }
                    if (timeLine.ContentObj.f408747e == 15) {
                        intent2.putExtra("sns_landing_is_native_sight_ad", true);
                    }
                }
                i.f(iVar, intent2, snsInfoConvertToSnsInfo);
                String str3 = snsInfoConvertToSnsInfo.getAdSnsInfo().field_adxml;
                fs3.g.b(i.s(iVar), intent2, str3);
                intent2.putExtra("sns_landig_pages_from_source", i.o(iVar) == 2 ? 16 : i.o(iVar) == 1 ? 10 : 9);
                intent2.putExtra("sns_landing_pages_xml", str3);
                intent2.putExtra("sns_landing_pages_rec_src", snsInfoConvertToSnsInfo.getAdRecSrc());
                intent2.putExtra("sns_landing_pages_xml_prefix", gl.m.COL_ADXML);
                intent2.putExtra("sns_landing_pages_need_enter_and_exit_animation", false);
                intent2.putExtra("sns_landing_page_start_time", System.currentTimeMillis());
                au3.x.f(intent2, xVarJ, snsInfoConvertToSnsInfo.getAdXml().forbiddenCustomAnimation);
                iVar.V(xVarJ, snsInfoConvertToSnsInfo.getAdXml().forbiddenCustomAnimation);
                Activity activityS = i.s(iVar);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent2);
                Collections.reverse(arrayList2);
                ie0.a.d(activityS, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$6", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                activityS.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(activityS, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$6", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                if (!snsInfoConvertToSnsInfo.getAdXml().forbiddenCustomAnimation && xVarJ != null && xVarJ.l() != 0 && au3.x.g(xVarJ)) {
                    i.s(iVar).overridePendingTransition(0, 0);
                }
                SnsAdClick snsAdClick4 = new SnsAdClick(i.o(iVar), i.o(iVar) == 0 ? 1 : 2, snsInfoConvertToSnsInfo.field_snsId, 3, 21);
                pw3.l0.e(snsAdClick4, iVar.f159800h, snsInfoConvertToSnsInfo, 3);
                pw3.x0.x0(snsAdClick4);
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$6");
                return;
            }
        } else {
            str = "MicroMsg.TimelineClickListener";
            iVar = iVar2;
            i16 = 3;
        }
        SnsAdClick snsAdClick5 = new SnsAdClick(i.o(iVar), i.o(iVar) == 0 ? 1 : 2, snsInfoConvertToSnsInfo.field_snsId, 3, 0);
        pw3.l0.e(snsAdClick5, iVar.f159800h, snsInfoConvertToSnsInfo, i16);
        pw3.x0.x0(snsAdClick5);
        m2.j(str, "adTagClick, adlink url " + str2 + " " + snsInfoConvertToSnsInfo.getAdXml().webrightBar, null);
        Intent intent3 = new Intent();
        boolean z16 = snsInfoConvertToSnsInfo.getAdXml().webrightBar == 0;
        if (yy0.o1.f440474x) {
            z16 = false;
        }
        if (!snsInfoConvertToSnsInfo.isAd() || (aDInfoU = i.u(iVar, snsInfoConvertToSnsInfo)) == null) {
            strE = str2;
        } else {
            intent3.putExtra("KsnsViewId", aDInfoU.viewId);
            strE = hr3.a.e(pw3.x0.b(str2, aDInfoU.uxInfo));
            pw3.x0.c(intent3, aDInfoU.uxInfo);
        }
        intent3.putExtra("KRightBtn", z16);
        Bundle bundle = new Bundle();
        bundle.putParcelable("KSnsAdTag", snsAdClick5);
        bundle.putString("key_snsad_statextstr", adSnsInfoX0.getTimeLine().statExtStr);
        intent3.putExtra("jsapiargs", bundle);
        intent3.putExtra("rawUrl", strE);
        intent3.putExtra("useJs", true);
        intent3.putExtra("srcUsername", snsInfoConvertToSnsInfo.field_userName);
        intent3.putExtra("sns_local_id", snsInfoConvertToSnsInfo.getLocalid());
        intent3.putExtra("stastic_scene", 15);
        intent3.putExtra("KPublisherId", "sns_" + pw3.x0.t0(snsInfoConvertToSnsInfo.field_snsId));
        intent3.putExtra("pre_username", snsInfoConvertToSnsInfo.field_userName);
        intent3.putExtra("prePublishId", "sns_" + pw3.x0.t0(snsInfoConvertToSnsInfo.field_snsId));
        intent3.putExtra("preUsername", snsInfoConvertToSnsInfo.field_userName);
        iVar.v(intent3);
        ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.z(intent3, i.s(iVar));
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$6");
    }
}
