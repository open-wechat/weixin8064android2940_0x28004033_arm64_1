package com.tencent.mm.plugin.sns.ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.events.SnsAdLivingStreamJumpEvent;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;

/* loaded from: classes4.dex */
public class q1 implements com.tencent.mm.pluginsdk.ui.span.a1 {

    /* renamed from: a */
    public Activity f160310a;

    /* renamed from: b */
    public int f160311b;

    /* renamed from: c */
    public final com.tencent.mm.plugin.sns.model.k4 f160312c;

    /* renamed from: d */
    public SnsInfo f160313d;

    public q1(Activity activity, int i16, com.tencent.mm.plugin.sns.model.k4 k4Var) {
        this.f160310a = activity;
        this.f160311b = i16;
        this.f160312c = k4Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.a1
    public void a(View view, Object obj) {
        String str;
        Class cls;
        String str2;
        mt3.a1 a1VarT7;
        Class cls2;
        String str3;
        String str4;
        String str5;
        int i16;
        int i17;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.ClickableCallBack");
        Intent intent = new Intent();
        if (this.f160310a == null) {
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.ClickableCallBack");
            return;
        }
        boolean z16 = obj instanceof pw3.g;
        com.tencent.mm.plugin.sns.model.k4 k4Var = this.f160312c;
        if (z16) {
            pw3.g gVar = (pw3.g) obj;
            String str6 = gVar.f331468b;
            com.tencent.mm.plugin.sns.storage.a2 a2VarIc = com.tencent.mm.plugin.sns.model.l4.ic();
            String str7 = gVar.f331469c;
            SnsInfo snsInfoJ1 = a2VarIc.J1(str7);
            if (snsInfoJ1 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("Micro.ClickableCallBack", "onclick info is null. localId:%s", str7);
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.ClickableCallBack");
                return;
            }
            boolean z17 = gVar.f331467a;
            String str8 = gVar.f331468b;
            if (z17) {
                try {
                    TimeLineObject timeLine = snsInfoJ1.getTimeLine();
                    if (com.tencent.mm.plugin.sns.ad.widget.living.v.a(snsInfoJ1) && ((i17 = timeLine.ContentObj.f408747e) == 15 || i17 == 5)) {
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
                String str9 = b(snsInfoJ1).viewId;
                int i18 = gVar.f331470d;
                if (i18 <= 0) {
                    i18 = 2;
                }
                int i19 = this.f160311b;
                SnsAdClick snsAdClick = new SnsAdClick(i19, i19 == 0 ? 1 : 2, snsInfoJ1.getAdSnsInfo().field_snsId, i18, 0);
                Activity context = this.f160310a;
                if (context instanceof SnsTimeLineUI) {
                    a1VarT7 = ((SnsTimeLineUI) context).t7();
                } else if (context instanceof SnsCommentDetailUI) {
                    SnsCommentDetailUI snsCommentDetailUI = (SnsCommentDetailUI) context;
                    snsCommentDetailUI.getClass();
                    SnsMethodCalculate.markStartTimeMs("getSnsAdStatistic", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    a1VarT7 = snsCommentDetailUI.f157133p0;
                    SnsMethodCalculate.markEndTimeMs("getSnsAdStatistic", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                } else if (context instanceof ImproveSnsTimelineUI) {
                    kotlin.jvm.internal.o.g(context, "context");
                    d05.z zVar = d05.z.f207384a;
                    if (!(context instanceof AppCompatActivity)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    com.tencent.mm.plugin.sns.ui.improve.component.w1 w1Var = (com.tencent.mm.plugin.sns.ui.improve.component.w1) zVar.a((AppCompatActivity) context).a(com.tencent.mm.plugin.sns.ui.improve.component.w1.class);
                    w1Var.getClass();
                    SnsMethodCalculate.markStartTimeMs("getAdStatistic", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
                    SnsMethodCalculate.markEndTimeMs("getAdStatistic", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
                    a1VarT7 = w1Var.f159140d;
                } else {
                    a1VarT7 = null;
                }
                pw3.l0.e(snsAdClick, a1VarT7, snsInfoJ1, i18);
                if (adXml == null) {
                    cls2 = vr.v1.class;
                    str3 = str8;
                    str4 = "Micro.ClickableCallBack";
                } else {
                    if (adXml.headClickType == 1 && !com.tencent.mm.sdk.platformtools.x8.K0(adXml.headClickParam)) {
                        String strB = adXml.headClickParam;
                        ADInfo aDInfoB = b(snsInfoJ1);
                        if (aDInfoB != null) {
                            strB = pw3.x0.b(strB, aDInfoB.uxInfo);
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("Micro.ClickableCallBack", "headClickParam url " + strB + " " + adXml.headClickRightBarShow, null);
                        Intent intent2 = new Intent();
                        boolean z18 = adXml.headClickRightBarShow == 0;
                        intent2.putExtra("KsnsViewId", str9);
                        intent2.putExtra("KRightBtn", z18);
                        intent2.putExtra("jsapiargs", new Bundle());
                        intent2.putExtra("rawUrl", strB);
                        intent2.putExtra("useJs", true);
                        if (this.f160311b == 0) {
                            pw3.x0.a(intent2, 81);
                        } else {
                            pw3.x0.a(intent2, 82);
                        }
                        ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.z(intent2, this.f160310a);
                        pw3.x0.x0(snsAdClick);
                        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.ClickableCallBack");
                        return;
                    }
                    if (adXml.headClickType == 0 && nr3.u4.b(this.f160310a, adXml, b(snsInfoJ1), snsInfoJ1.field_snsId, 1)) {
                        bv3.u0.a(snsAdClick, 41);
                        pw3.x0.x0(snsAdClick);
                        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.ClickableCallBack");
                        return;
                    }
                    zt3.d dVar = new zt3.d();
                    dVar.b("ext_sns_ad_click", snsAdClick);
                    cls2 = vr.v1.class;
                    str3 = str8;
                    str4 = "Micro.ClickableCallBack";
                    if (nr3.i4.f313689a.b(view, this.f160310a, snsInfoJ1, this.f160311b, adXml, a1VarT7, dVar)) {
                        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.ClickableCallBack");
                        return;
                    }
                    zt3.c cVarC = zt3.a.c(this.f160310a);
                    if (cVarC != null && cVarC.a(view, this.f160311b, snsInfoJ1, dVar)) {
                        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.ClickableCallBack");
                        return;
                    }
                }
                k4Var.a().u(snsInfoJ1, false);
                if (str3.endsWith("@ad")) {
                    SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.ClickableCallBack");
                    return;
                }
                bv3.u0.a(snsAdClick, 40);
                pw3.x0.x0(snsAdClick);
                intent.putExtra("Contact_User", str3);
                intent.putExtra("KSnsAdTag", snsAdClick);
                intent.putExtra("Contact_Scene", 79);
                if (this.f160311b == 0) {
                    i16 = 6;
                    str5 = "CONTACT_INFO_UI_SOURCE";
                } else {
                    str5 = "CONTACT_INFO_UI_SOURCE";
                    i16 = 1;
                }
                intent.putExtra(str5, i16);
                ((ur.d) ((vr.v1) bv4.n0.c(cls2))).f375172d.i(intent, this.f160310a);
                com.tencent.mm.sdk.platformtools.m2.j(str4, "startContactInfo, addScene=79", null);
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.ClickableCallBack");
                return;
            }
            str = "CONTACT_INFO_UI_SOURCE";
            cls = vr.v1.class;
            if (this.f160311b == 0) {
                tv0.w.d(719);
            } else {
                tv0.w.c(719);
            }
            pw3.x0.V(snsInfoJ1);
            snsInfoJ1.isAd();
            snsInfoJ1.getUxinfo();
            tv0.w wVarD = this.f160311b == 0 ? tv0.w.d(746) : tv0.w.c(746);
            str8.endsWith(nt0.w1.s());
            wVarD.g(intent);
            if (this.f160311b == 0) {
                k4Var.a().u(snsInfoJ1, false);
            }
            str2 = str8;
        } else {
            str = "CONTACT_INFO_UI_SOURCE";
            cls = vr.v1.class;
            str2 = (String) obj;
            rg0.j1.i();
            com.tencent.mm.storage.d3 d3VarQ = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().q(str2);
            if (d3VarQ != null && d3VarQ.o2()) {
                intent.putExtra("Contact_User", str2);
                intent.putExtra("Contact_Scene", 37);
                intent.putExtra(str, this.f160311b);
                ((ur.d) ((vr.v1) bv4.n0.c(cls))).f375172d.i(intent, this.f160310a);
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.ClickableCallBack");
                return;
            }
            if (this.f160311b == 0) {
                SnsInfo snsInfo = new SnsInfo();
                snsInfo.setUserName(str2);
                k4Var.a().u(snsInfo, false);
            }
        }
        intent.putExtra("Contact_User", str2);
        intent.putExtra(str, this.f160311b);
        SnsInfo snsInfo2 = this.f160313d;
        if (snsInfo2 != null) {
            oz3.b0.f323496a.f(intent, snsInfo2, this.f160310a);
        }
        ((ur.d) ((vr.v1) bv4.n0.c(cls))).f375172d.i(intent, this.f160310a);
        ja0.k0 k0Var = (ja0.k0) bv4.n0.c(ja0.k0.class);
        int i26 = this.f160311b;
        ((ia0.f1) k0Var).Ka(str2, i26 == 0 ? 6L : i26 == 13 ? 7L : 8L);
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.ClickableCallBack");
    }

    public final ADInfo b(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("getAdInfo", "com.tencent.mm.plugin.sns.ui.ClickableCallBack");
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("getAdInfo", "com.tencent.mm.plugin.sns.ui.ClickableCallBack");
            return null;
        }
        if (this.f160311b == 2) {
            ADInfo atAdInfo = snsInfo.getAtAdInfo();
            SnsMethodCalculate.markEndTimeMs("getAdInfo", "com.tencent.mm.plugin.sns.ui.ClickableCallBack");
            return atAdInfo;
        }
        ADInfo adInfo = snsInfo.getAdInfo();
        SnsMethodCalculate.markEndTimeMs("getAdInfo", "com.tencent.mm.plugin.sns.ui.ClickableCallBack");
        return adInfo;
    }
}
