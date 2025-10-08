package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.autogen.events.SnsAdLongVideoBrowseStatusChangedForDataReportEvent;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class on implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsSightPlayerUI f160145d;

    public on(SnsSightPlayerUI snsSightPlayerUI) {
        this.f160145d = snsSightPlayerUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI$3");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsSightPlayerUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SnsSightPlayerUI snsSightPlayerUI = this.f160145d;
        if (SnsSightPlayerUI.R6(snsSightPlayerUI).isAd()) {
            mt3.s1.a(mt3.o1.Sight, mt3.n1.EnterCompleteVideo, SnsSightPlayerUI.R6(snsSightPlayerUI), SnsSightPlayerUI.L6(snsSightPlayerUI));
        }
        Intent intent = new Intent();
        String strD = com.tencent.mm.plugin.sns.model.f6.d(com.tencent.mm.plugin.sns.model.l4.ga(), SnsSightPlayerUI.S6(snsSightPlayerUI).f408099d);
        String strK = pw3.x0.K(SnsSightPlayerUI.S6(snsSightPlayerUI));
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_ad_landing_page_new_stream_video, 1) > 0) {
            intent.setClass(snsSightPlayerUI, SnsAdStreamVideoPlayUI.class);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsSightPlayerUI", "use new stream video play UI", null);
        } else {
            intent.setClass(snsSightPlayerUI, VideoAdPlayerUI.class);
        }
        intent.putExtra("KFullVideoPath", strD + strK);
        intent.putExtra("KThumbPath", SnsSightPlayerUI.T6(snsSightPlayerUI));
        intent.putExtra("KFromTimeLine", true);
        intent.putExtra("KStremVideoUrl", SnsSightPlayerUI.S6(snsSightPlayerUI).f408126x);
        intent.putExtra("KThumUrl", com.tencent.mm.sdk.platformtools.x8.K0(SnsSightPlayerUI.S6(snsSightPlayerUI).B) ? SnsSightPlayerUI.S6(snsSightPlayerUI).f408104i : SnsSightPlayerUI.S6(snsSightPlayerUI).B);
        intent.putExtra("KMediaId", SnsSightPlayerUI.S6(snsSightPlayerUI).f408099d);
        intent.putExtra("KUrl", SnsSightPlayerUI.S6(snsSightPlayerUI).f408102g);
        intent.putExtra("KViewId", SnsSightPlayerUI.K6(snsSightPlayerUI).viewId);
        TimeLineObject timeLine = SnsSightPlayerUI.R6(snsSightPlayerUI).getTimeLine();
        intent.putExtra("KSta_StremVideoAduxInfo", SnsSightPlayerUI.K6(snsSightPlayerUI) == null ? "" : SnsSightPlayerUI.K6(snsSightPlayerUI).uxInfo);
        intent.putExtra("KSta_StremVideoPublishId", timeLine.Id);
        intent.putExtra("KSta_SourceType", 1);
        intent.putExtra("KSta_Scene", mt3.o1.Sight.f306781d);
        intent.putExtra("KSta_FromUserName", timeLine.UserName);
        intent.putExtra("KSta_SnSId", timeLine.Id);
        intent.putExtra("KSta_SnsStatExtStr", timeLine.statExtStr);
        intent.putExtra("KMediaVideoTime", SnsSightPlayerUI.S6(snsSightPlayerUI).A);
        intent.putExtra("KMediaTitle", com.tencent.mm.sdk.platformtools.x8.K0(SnsSightPlayerUI.S6(snsSightPlayerUI).C) ? timeLine.ContentDesc : SnsSightPlayerUI.S6(snsSightPlayerUI).C);
        ADXml adXml = SnsSightPlayerUI.R6(snsSightPlayerUI).getAdXml();
        if (adXml != null && adXml.attachShareLinkIsHidden == 0) {
            intent.putExtra("StreamWording", adXml.attachShareLinkWording);
            intent.putExtra("StremWebUrl", adXml.attachShareLinkUrl);
        }
        SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(SnsSightPlayerUI.U6(snsSightPlayerUI));
        if (SnsSightPlayerUI.L6(snsSightPlayerUI) == 0) {
            tv0.w.d(com.tencent.mm.plugin.appbrand.jsapi.i4.CTRL_INDEX);
        } else {
            tv0.w.c(com.tencent.mm.plugin.appbrand.jsapi.i4.CTRL_INDEX);
        }
        pw3.x0.V(snsInfoJ1);
        int i16 = snsInfoJ1.field_type;
        snsInfoJ1.getUxinfo();
        int i17 = SnsSightPlayerUI.S6(snsSightPlayerUI).A;
        tv0.w wVarD = SnsSightPlayerUI.L6(snsSightPlayerUI) == 0 ? tv0.w.d(com.tencent.mm.plugin.appbrand.ad.jsapi.u.CTRL_INDEX) : tv0.w.c(com.tencent.mm.plugin.appbrand.ad.jsapi.u.CTRL_INDEX);
        pw3.x0.V(snsInfoJ1);
        snsInfoJ1.getUxinfo();
        int i18 = SnsSightPlayerUI.S6(snsSightPlayerUI).A;
        wVarD.g(intent);
        SnsSightPlayerUI snsSightPlayerUI2 = this.f160145d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(snsSightPlayerUI2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/SnsSightPlayerUI$3", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        snsSightPlayerUI2.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(snsSightPlayerUI2, "com/tencent/mm/plugin/sns/ui/SnsSightPlayerUI$3", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        pw3.x0.x0(new SnsAdClick(SnsSightPlayerUI.L6(snsSightPlayerUI), 5, snsInfoJ1.field_snsId, 14, 0));
        if (SnsSightPlayerUI.L6(snsSightPlayerUI) == 0) {
            SnsAdLongVideoBrowseStatusChangedForDataReportEvent snsAdLongVideoBrowseStatusChangedForDataReportEvent = new SnsAdLongVideoBrowseStatusChangedForDataReportEvent();
            snsAdLongVideoBrowseStatusChangedForDataReportEvent.f52136g.getClass();
            snsAdLongVideoBrowseStatusChangedForDataReportEvent.e();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsSightPlayerUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI$3");
    }
}
