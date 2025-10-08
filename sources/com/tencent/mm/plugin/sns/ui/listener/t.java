package com.tencent.mm.plugin.sns.ui.listener;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.app.f7;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.q7;
import com.tencent.mm.plugin.sns.model.u7;
import com.tencent.mm.plugin.sns.model.v7;
import com.tencent.mm.plugin.sns.model.w7;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.plugin.sns.ui.qh;
import com.tencent.mm.plugin.sns.ui.rw;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import nr3.u4;
import nt0.w1;
import vr.v1;
import wq4.d8;
import wq4.q84;

/* loaded from: classes4.dex */
public class t implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f159846d;

    public t(i iVar) {
        this.f159846d = iVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i16;
        String localid;
        i iVar;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int i17;
        String str6;
        i iVar2;
        boolean z16;
        String str7;
        v7 v7Var;
        int i18;
        boolean z17;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$18");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$18", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getTag() instanceof qh) {
            localid = ((qh) view.getTag()).f160373a;
            i16 = ((qh) view.getTag()).f160374b;
        } else {
            i16 = -1;
            localid = view.getTag() instanceof BaseTimeLineItem.BaseViewHolder ? ((BaseTimeLineItem.BaseViewHolder) view.getTag()).f159366g : view.getTag() instanceof ry3.v ? ((ry3.v) view.getTag()).f350792e.getLocalid() : null;
        }
        SnsInfo snsInfoB = com.tencent.mm.plugin.sns.storage.g1.b(localid);
        if (snsInfoB == null) {
            m2.e("MicroMsg.TimelineClickListener", "photo click without snsinfo ,localId " + localid, null);
            pw3.p.a("MicroMsg.TimelineClickListener", "photoListener snsInfo null", 16);
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$18", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$18");
            return;
        }
        m2.j("MicroMsg.TimelineClickListener", "photo click snsinfo ,localId %s is ad:%b", localid, Boolean.valueOf(snsInfoB.isAd()));
        boolean zIsAd = snsInfoB.isAd();
        i iVar3 = this.f159846d;
        if (zIsAd && snsInfoB.getAdXml() != null && (snsInfoB.getAdXml().isCardAd() || snsInfoB.getAdXml().isFullCardAd())) {
            m2.j("MicroMsg.TimelineClickListener", "ad handle click", null);
            iVar3.S.onClick(view);
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$18", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$18");
            return;
        }
        if (snsInfoB.isDynamicAD()) {
            if (!(view.getTag() instanceof qh)) {
                i16 = 0;
            }
        } else if (i16 < 0) {
            pw3.p.d("withClickPhotoCurrIndex", snsInfoB, new RuntimeException());
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1612, 147);
        }
        if (snsInfoB.getTimeLine() == null || !snsInfoB.getTimeLine().isExcerpt) {
            iVar = iVar3;
            str = "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$18";
        } else {
            iVar = iVar3;
            final long j16 = snsInfoB.field_snsId;
            HashMap map = fy3.z.f234238i;
            SnsMethodCalculate.markStartTimeMs("recordClickExceprtBigImg", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
            str = "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$18";
            l4.xd().post(new Runnable() { // from class: fy3.z$$b
                @Override // java.lang.Runnable
                public final void run() {
                    SnsMethodCalculate.markStartTimeMs("lambda$recordClickExceprtBigImg$0", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
                    HashMap map2 = z.f234238i;
                    long j17 = j16;
                    if (map2.containsKey(Long.valueOf(j17))) {
                        ((f0) map2.get(Long.valueOf(j17))).getClass();
                    }
                    SnsMethodCalculate.markEndTimeMs("lambda$recordClickExceprtBigImg$0", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
                }
            });
            SnsMethodCalculate.markEndTimeMs("recordClickExceprtBigImg", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
        }
        if (snsInfoB.getTimeLine().ContentObj.f408747e == 21) {
            if (w1.s().equals(snsInfoB.getUserName())) {
                SnsMethodCalculate.markStartTimeMs("reportHBPhoto", "com.tencent.mm.plugin.sns.lucky.report.ReportHbReceivePoZhu");
                String str8 = snsInfoB.getTimeLine().Id;
                ThreadLocal threadLocal = uw3.k.f376494a;
                SnsMethodCalculate.markStartTimeMs("getTotalMoney", "com.tencent.mm.plugin.sns.lucky.model.SnsLuckyUtil");
                uw3.k.e(snsInfoB, null);
                SnsMethodCalculate.markEndTimeMs("getTotalMoney", "com.tencent.mm.plugin.sns.lucky.model.SnsLuckyUtil");
                uw3.k.d(snsInfoB);
                System.currentTimeMillis();
                SnsMethodCalculate.markEndTimeMs("reportHBPhoto", "com.tencent.mm.plugin.sns.lucky.report.ReportHbReceivePoZhu");
                uw3.b.a(25);
            }
            if (!w1.s().equals(snsInfoB.getUserName())) {
                vw3.a.a(2, snsInfoB);
                uw3.b.a(30);
            }
        }
        if (snsInfoB.isAd()) {
            m2.j("MicroMsg.TimelineClickListener", "ad onphoto click", null);
            au3.x xVarJ = au3.x.j(view);
            ADXml adXml = snsInfoB.getAdXml();
            if (adXml != null) {
                nr3.k.a(i.s(iVar), adXml.appGiftPackCode, adXml.appGiftPackCodeTips);
            }
            i.i(iVar, view, view, xVarJ);
            Object tag = view.getTag();
            if (tag instanceof qh) {
                qh qhVar = (qh) tag;
                if (snsInfoB.isAd() && qhVar != null && qhVar.f160380h != null && i.c(iVar) != null) {
                    i.c(iVar).w(qhVar.f160380h);
                }
            }
            ADInfo aDInfoU = i.u(iVar, snsInfoB);
            if (aDInfoU != null && aDInfoU.checkCurIndexCanJump(i16)) {
                i.j(this.f159846d, view, snsInfoB, aDInfoU, i16, 7, xVarJ);
                ie0.a.h(this, str, "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$18");
                return;
            }
            String str9 = str;
            if (pw3.l0.K(i.s(iVar), snsInfoB, aDInfoU, i.o(iVar), iVar.f159800h, 21, i16)) {
                str6 = "(Landroid/view/View;)V";
                str5 = str9;
                str3 = "android/view/View$OnClickListener";
                str2 = "MicroMsg.TimelineClickListener";
                str4 = "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$18";
                i17 = 1;
                iVar2 = iVar;
                z16 = false;
            } else if (snsInfoB.getAdXml().isLandingPagesAd() && mx3.z0.u(snsInfoB.getAdSnsInfo().field_adxml)) {
                String strA = mx3.z0.a(snsInfoB);
                if (!x8.K0(strA)) {
                    snsInfoB.getAdSnsInfo().field_adxml = strA;
                }
                SnsAdClick snsAdClick = new SnsAdClick(i.o(iVar), i.o(iVar) == 0 ? 1 : 2, snsInfoB.field_snsId, 21, 21);
                pw3.l0.f(snsAdClick, iVar.f159800h, snsInfoB, 21, i16);
                pw3.x0.x0(snsAdClick);
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                int width = view.getWidth();
                int height = view.getHeight();
                Intent intent = new Intent();
                intent.putExtra("img_gallery_left", iArr[0]);
                intent.putExtra("img_gallery_top", iArr[1]);
                intent.putExtra("img_gallery_width", width);
                intent.putExtra("img_gallery_height", height);
                intent.putExtra("sns_landing_pages_share_sns_id", snsInfoB.getSnsId());
                intent.putExtra("sns_landing_pages_rawSnsId", snsInfoB.getTimeLine().Id);
                intent.putExtra("sns_landing_pages_ux_info", snsInfoB.getUxinfo());
                intent.putExtra("sns_landing_pages_aid", snsInfoB.getAid());
                intent.putExtra("sns_landing_pages_traceid", snsInfoB.getTraceid());
                TimeLineObject timeLine = snsInfoB.getTimeLine();
                if (timeLine != null) {
                    LinkedList linkedList = timeLine.ContentObj.f408750h;
                    if (linkedList.size() > 0) {
                        intent.putExtra("sns_landing_pages_share_thumb_url", ((q84) linkedList.get(0)).f408104i);
                        if (view.getTag() instanceof qh) {
                            intent.putExtra("sns_landing_pages_from_outer_index", ((qh) view.getTag()).f160374b);
                        }
                    }
                }
                String str10 = snsInfoB.getAdSnsInfo().field_adxml;
                fs3.g.b(i.s(iVar), intent, str10);
                intent.putExtra("sns_landig_pages_from_source", i.o(iVar) == 2 ? 16 : i.o(iVar) == 1 ? 2 : 1);
                intent.putExtra("sns_landing_pages_xml", str10);
                intent.putExtra("sns_landing_pages_rec_src", snsInfoB.getAdRecSrc());
                intent.putExtra("sns_landing_pages_xml_prefix", gl.m.COL_ADXML);
                intent.putExtra("sns_landing_page_start_time", System.currentTimeMillis());
                if (snsInfoB.getAdXml().forbiddenCustomAnimation) {
                    i18 = 1;
                } else {
                    i18 = 1;
                    intent.putExtra("sns_landing_pages_need_enter_and_exit_animation", true);
                    intent.putExtra("sns_landing_pages_is_normal_ad_animation", true);
                }
                au3.x.f(intent, xVarJ, snsInfoB.getAdXml().forbiddenCustomAnimation);
                iVar.V(xVarJ, snsInfoB.getAdXml().forbiddenCustomAnimation);
                Activity activityS = i.s(iVar);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent);
                Collections.reverse(arrayList2);
                ie0.a.d(activityS, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$18", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                activityS.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(activityS, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$18", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                if (snsInfoB.getAdXml().forbiddenCustomAnimation || !(xVarJ == null || xVarJ.l() == 0 || au3.x.g(xVarJ))) {
                    z17 = false;
                } else {
                    z17 = false;
                    i.s(iVar).overridePendingTransition(0, 0);
                }
                if (rw.K(i.h(iVar))) {
                    i.h(iVar).a().v(snsInfoB);
                }
                str2 = "MicroMsg.TimelineClickListener";
                i17 = i18;
                str4 = "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$18";
                str5 = str9;
                str3 = "android/view/View$OnClickListener";
                str6 = "(Landroid/view/View;)V";
                iVar2 = iVar;
                z16 = z17;
            } else if (aDInfoU == null || !aDInfoU.checkCurIndexCanJump(i16)) {
                str2 = "MicroMsg.TimelineClickListener";
                i17 = 1;
                str4 = "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$18";
                str5 = str9;
                str3 = "android/view/View$OnClickListener";
                str6 = "(Landroid/view/View;)V";
                iVar2 = iVar;
                z16 = false;
                if (i.g(iVar2, aDInfoU, snsInfoB, false)) {
                    SnsAdClick snsAdClick2 = new SnsAdClick(i.o(iVar2), i.o(iVar2) == 0 ? 1 : 2, snsInfoB.field_snsId, 21, 31);
                    pw3.l0.f(snsAdClick2, iVar2.f159800h, snsInfoB, 21, i16);
                    pw3.x0.x0(snsAdClick2);
                } else if ((pp.p(snsInfoB) == 2 || snsInfoB.isDynamicAD()) && u4.a(i.s(iVar2), snsInfoB.getAdXml(), aDInfoU, snsInfoB.field_snsId, 3)) {
                    SnsAdClick snsAdClick3 = new SnsAdClick(i.o(iVar2), i.o(iVar2) == 0 ? 1 : 2, snsInfoB.field_snsId, 21, 37);
                    pw3.l0.f(snsAdClick3, iVar2.f159800h, snsInfoB, 21, i16);
                    pw3.x0.x0(snsAdClick3);
                } else {
                    pw3.p.d("whyRunToHere?", snsInfoB, new RuntimeException());
                    iVar2.F(view);
                }
            } else {
                i iVar4 = iVar;
                str5 = str9;
                z16 = false;
                str3 = "android/view/View$OnClickListener";
                str6 = "(Landroid/view/View;)V";
                iVar2 = iVar4;
                str2 = "MicroMsg.TimelineClickListener";
                str4 = "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$18";
                i.j(this.f159846d, view, snsInfoB, aDInfoU, i16, 7, xVarJ);
                i17 = 1;
            }
        } else {
            str2 = "MicroMsg.TimelineClickListener";
            str3 = "android/view/View$OnClickListener";
            str4 = "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$18";
            str5 = str;
            i17 = 1;
            str6 = "(Landroid/view/View;)V";
            iVar2 = iVar;
            z16 = false;
            iVar2.F(view);
        }
        if (view.getTag() instanceof qh) {
            qh qhVar2 = (qh) view.getTag();
            if (qhVar2.f160376d) {
                int i19 = qhVar2.f160374b;
                HashMap map2 = fy3.z.f234238i;
                SnsMethodCalculate.markStartTimeMs("recordClick", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
                l4.xd().post(new fy3.c0(snsInfoB, i19));
                SnsMethodCalculate.markEndTimeMs("recordClick", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
                fy3.z.l(snsInfoB, qhVar2.f160374b);
                String localid2 = snsInfoB.getLocalid();
                ConcurrentHashMap concurrentHashMap = w7.f154992a;
                SnsMethodCalculate.markStartTimeMs("recordClickBigPic", "com.tencent.mm.plugin.sns.model.TimelineSmallPicStat");
                ConcurrentHashMap concurrentHashMap2 = w7.f154992a;
                if (concurrentHashMap2.containsKey(localid2) && (v7Var = (v7) concurrentHashMap2.get(localid2)) != null && v7Var.f154964b == -1 && v7Var.f154963a != -1) {
                    v7Var.f154964b = 1L;
                    v7Var.f154967e = v7Var.f154966d;
                    v7Var.f154965c = System.currentTimeMillis() - v7Var.f154963a;
                    Iterator it = v7Var.f154972j.values().iterator();
                    while (it.hasNext()) {
                        ((u7) it.next()).f154948a = 1L;
                    }
                }
                SnsMethodCalculate.markEndTimeMs("recordClickBigPic", "com.tencent.mm.plugin.sns.model.TimelineSmallPicStat");
            }
            str7 = null;
        } else {
            str7 = null;
            m2.e(str2, "ad photo click tag is not SnsImageViewTag!", null);
        }
        TimeLineObject timeLine2 = snsInfoB.getTimeLine();
        if (timeLine2 != null) {
            d8 d8Var = timeLine2.AppInfo;
            if (d8Var != null) {
                str7 = d8Var.f397209d;
            }
            if (!x8.K0(str7)) {
                ((f7) ((ur.d) ((v1) bv4.n0.c(v1.class))).aa()).ma(null, str7, ((f7) ((ur.d) ((v1) bv4.n0.c(v1.class))).aa()).da(str7, z16), timeLine2.UserName, 2, 4, 4, timeLine2.statisticsData, 0L, timeLine2.Id);
            }
        }
        q7.f154857a.a(snsInfoB, i17);
        String userName = snsInfoB.getUserName();
        String snsId = snsInfoB.getSnsId();
        int typeFlag = snsInfoB.getTypeFlag();
        SnsMethodCalculate.markStartTimeMs("access$2000", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        iVar2.getClass();
        SnsMethodCalculate.markStartTimeMs("publicClickEvent", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        nf0.i.d(userName, snsId, typeFlag);
        SnsMethodCalculate.markEndTimeMs("publicClickEvent", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        SnsMethodCalculate.markEndTimeMs("access$2000", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        ie0.a.h(this, str5, str3, "onClick", str6);
        SnsMethodCalculate.markEndTimeMs("onClick", str4);
    }
}
