package com.tencent.mm.plugin.sns.ui.listener;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.autogen.events.SnsAdLivingStreamJumpEvent;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.rw;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.tools.MaskImageButton;
import java.util.ArrayList;
import nr3.i4;
import nr3.u4;
import nt0.w1;
import vr.v1;

/* loaded from: classes4.dex */
public class g1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f159781d;

    public g1(i iVar) {
        this.f159781d = iVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str;
        Intent intent;
        String str2;
        i iVar;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        boolean z16;
        SnsInfo snsInfo;
        int i16;
        Object obj;
        String str8;
        int i17;
        SnsInfo snsInfo2;
        int i18;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$9");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String str9 = (String) view.getTag();
        Intent intent2 = new Intent();
        boolean z17 = view instanceof MaskImageButton;
        String str10 = "android/view/View$OnClickListener";
        i iVar2 = this.f159781d;
        if (!z17 || (obj = ((MaskImageButton) view).f196866i) == null) {
            str = str9;
            intent = intent2;
            str2 = "MicroMsg.TimelineClickListener";
            iVar = iVar2;
            str3 = "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$9";
            str4 = "android/view/View$OnClickListener";
            str5 = "(Landroid/view/View;)V";
            str6 = "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$9";
            str7 = "onClick";
            z16 = false;
            snsInfo = null;
        } else {
            SnsInfo snsInfoJ1 = l4.ic().J1((String) obj);
            if (snsInfoJ1 == null || !snsInfoJ1.isAd()) {
                str = str9;
                intent = intent2;
                str2 = "MicroMsg.TimelineClickListener";
                iVar = iVar2;
                str3 = "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$9";
                str4 = "android/view/View$OnClickListener";
                str5 = "(Landroid/view/View;)V";
                str6 = "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$9";
                str7 = "onClick";
                snsInfo = snsInfoJ1;
                z16 = false;
            } else {
                try {
                    TimeLineObject timeLine = snsInfoJ1.getTimeLine();
                    if (com.tencent.mm.plugin.sns.ad.widget.living.v.a(snsInfoJ1) && ((i18 = timeLine.ContentObj.f408747e) == 15 || i18 == 5)) {
                        SnsAdLivingStreamJumpEvent snsAdLivingStreamJumpEvent = new SnsAdLivingStreamJumpEvent();
                        snsAdLivingStreamJumpEvent.f52135g.f212446a = pw3.x0.V(snsInfoJ1);
                        snsAdLivingStreamJumpEvent.e();
                    }
                    if (snsInfoJ1.isValidAdHeadStateInfo()) {
                        uv3.c.c(snsInfoJ1);
                    }
                } catch (Throwable unused) {
                }
                ADXml adXml = snsInfoJ1.getAdXml();
                int iO = i.o(iVar2);
                if (i.o(iVar2) == 0) {
                    str8 = "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$9";
                    i17 = 1;
                } else {
                    str8 = "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$9";
                    i17 = 2;
                }
                SnsAdClick snsAdClick = new SnsAdClick(iO, i17, snsInfoJ1.field_snsId, 1, 0);
                pw3.l0.e(snsAdClick, iVar2.f159800h, snsInfoJ1, 1);
                if (adXml != null) {
                    if (adXml.headClickType == 1 && !x8.K0(adXml.headClickParam)) {
                        String strB = adXml.headClickParam;
                        ADInfo aDInfoU = i.u(iVar2, snsInfoJ1);
                        if (aDInfoU != null) {
                            strB = pw3.x0.b(strB, aDInfoU.uxInfo);
                        }
                        m2.j("MicroMsg.TimelineClickListener", "headClickParam url " + strB + " " + adXml.headClickRightBarShow, null);
                        Intent intent3 = new Intent();
                        boolean z18 = adXml.headClickRightBarShow == 0;
                        intent3.putExtra("KsnsViewId", i.u(iVar2, snsInfoJ1).viewId);
                        intent3.putExtra("KRightBtn", z18);
                        intent3.putExtra("jsapiargs", new Bundle());
                        intent3.putExtra("rawUrl", strB);
                        intent3.putExtra("useJs", true);
                        iVar2.v(intent3);
                        ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.z(intent3, i.s(iVar2));
                        pw3.x0.x0(snsAdClick);
                        ie0.a.h(this, str8, "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$9");
                        return;
                    }
                    if (adXml.headClickType == 0) {
                        if (u4.b(i.s(iVar2), adXml, i.u(iVar2, snsInfoJ1), snsInfoJ1.field_snsId, 1)) {
                            bv3.u0.a(snsAdClick, 41);
                            pw3.x0.x0(snsAdClick);
                            ie0.a.h(this, str8, "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$9");
                            return;
                        }
                        str10 = "android/view/View$OnClickListener";
                    }
                    zt3.d dVar = new zt3.d();
                    dVar.b("ext_sns_ad_click", snsAdClick);
                    iVar = iVar2;
                    str3 = str8;
                    str2 = "MicroMsg.TimelineClickListener";
                    str4 = str10;
                    intent = intent2;
                    str5 = "(Landroid/view/View;)V";
                    str = str9;
                    str6 = "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$9";
                    str7 = "onClick";
                    if (i4.f313689a.b(view, i.s(iVar2), snsInfoJ1, i.o(iVar2), adXml, iVar2.f159800h, dVar)) {
                        ie0.a.h(this, str3, str4, str7, str5);
                        SnsMethodCalculate.markEndTimeMs(str7, str6);
                        return;
                    }
                    zt3.c cVarC = zt3.a.c(i.s(iVar));
                    if (cVarC != null) {
                        snsInfo2 = snsInfoJ1;
                        if (cVarC.a(view, i.o(iVar), snsInfo2, dVar)) {
                            ie0.a.h(this, str3, str4, str7, str5);
                            SnsMethodCalculate.markEndTimeMs(str7, str6);
                            return;
                        }
                    } else {
                        snsInfo2 = snsInfoJ1;
                    }
                } else {
                    str = str9;
                    intent = intent2;
                    snsInfo2 = snsInfoJ1;
                    str2 = "MicroMsg.TimelineClickListener";
                    str3 = str8;
                    iVar = iVar2;
                    str4 = "android/view/View$OnClickListener";
                    str5 = "(Landroid/view/View;)V";
                    str6 = "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$9";
                    str7 = "onClick";
                }
                snsInfo = snsInfo2;
                z16 = true;
            }
        }
        String str11 = str;
        if (str11.endsWith("@ad")) {
            ie0.a.h(this, str3, str4, str7, str5);
            SnsMethodCalculate.markEndTimeMs(str7, str6);
            return;
        }
        if (snsInfo != null) {
            if (i.o(iVar) == 0) {
                tv0.w.d(snsInfo.isAd() ? 722 : 721);
            } else {
                tv0.w.c(snsInfo.isAd() ? 722 : 721);
            }
            pw3.x0.V(snsInfo);
            snsInfo.isAd();
            snsInfo.getUxinfo();
        }
        if (z16) {
            SnsAdClick snsAdClick2 = new SnsAdClick(i.o(iVar), i.o(iVar) == 0 ? 1 : 2, snsInfo.field_snsId, 1, 40);
            i iVar3 = iVar;
            pw3.l0.e(snsAdClick2, iVar3.f159800h, snsInfo, 1);
            Intent intent4 = intent;
            intent4.putExtra("Contact_User", str11);
            intent4.putExtra("KSnsAdTag", snsAdClick2);
            intent4.putExtra("Contact_Scene", 78);
            intent4.putExtra("CONTACT_INFO_UI_SOURCE", i.o(iVar3) == 0 ? 6 : 1);
            ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.i(intent4, i.s(iVar3));
            m2.j(str2, "startContactInfo, addScene=78", null);
            pw3.x0.x0(snsAdClick2);
            ie0.a.h(this, str3, str4, str7, str5);
            SnsMethodCalculate.markEndTimeMs(str7, str6);
            return;
        }
        i iVar4 = iVar;
        Intent intent5 = intent;
        if (rw.K(i.h(iVar4))) {
            i16 = 1;
            i.h(iVar4).a().u(snsInfo, true);
        } else {
            i16 = 1;
        }
        tv0.w wVarD = i.o(iVar4) == 0 ? tv0.w.d(746) : tv0.w.c(746);
        str11.endsWith(w1.s());
        wVarD.g(intent5);
        if (i.o(iVar4) == 0) {
            i16 = 6;
        }
        intent5.putExtra("CONTACT_INFO_UI_SOURCE", i16);
        intent5.putExtra("Contact_User", str11);
        if (snsInfo != null) {
            oz3.b0.f323496a.f(intent5, snsInfo, i.s(iVar4));
        }
        ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.i(intent5, i.s(iVar4));
        ((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).Ka(str11, 6L);
        ie0.a.h(this, str3, str4, str7, str5);
        SnsMethodCalculate.markEndTimeMs(str7, str6);
    }
}
