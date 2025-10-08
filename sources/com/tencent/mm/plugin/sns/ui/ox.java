package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import java.util.ArrayList;
import wq4.de5;
import wq4.ja6;
import wq4.q84;
import wq4.t26;
import wq4.ux6;

/* loaded from: classes4.dex */
public class ox implements View.OnClickListener {
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$2");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/TimeLineClickEvent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long jCurrentTimeMillis = System.currentTimeMillis();
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        long j16 = rw.C;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        if (jCurrentTimeMillis - j16 < 500) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/TimeLineClickEvent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$2");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        rw.C = jCurrentTimeMillis;
        SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        Context context = view.getContext();
        if (view.getTag() instanceof i2) {
            i2 i2Var = (i2) view.getTag();
            TimeLineObject timeLineObject = i2Var.f158742a;
            int i16 = timeLineObject.ContentObj.f408747e;
            TimeLineObject timeLineObject2 = i2Var.f158742a;
            if (i16 == 18) {
                SnsMethodCalculate.markStartTimeMs("adUrlClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
                rw.O(i2Var);
                SnsMethodCalculate.markStartTimeMs("goVideoPlayerForAdurl", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
                SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(i2Var.f158743b);
                mt3.o1 o1Var = mt3.o1.AdUrl;
                mt3.s1.a(o1Var, mt3.n1.EnterCompleteVideo, snsInfoJ1, rw.A);
                Intent intent = new Intent();
                q84 q84Var = timeLineObject2.ContentObj.f408750h.size() > 0 ? (q84) timeLineObject2.ContentObj.f408750h.get(0) : null;
                intent.putExtra("KFromTimeLine", false);
                intent.putExtra("KStremVideoUrl", timeLineObject2.ContentObj.f408749g);
                intent.putExtra("KSta_SourceType", 2);
                intent.putExtra("KSta_Scene", o1Var.f306781d);
                intent.putExtra("KSta_FromUserName", timeLineObject2.UserName);
                intent.putExtra("KSta_SnSId", timeLineObject2.Id);
                if (q84Var == null) {
                    StringBuilder sb6 = new StringBuilder("fakeid_");
                    sb6.append(q84Var == null ? timeLineObject2.Id : q84Var.f408099d);
                    intent.putExtra("KMediaId", sb6.toString());
                } else {
                    intent.putExtra("KMediaId", q84Var.f408099d);
                }
                t26 t26Var = timeLineObject2.streamvideo;
                if (t26Var != null) {
                    intent.putExtra("KMediaVideoTime", t26Var.f410418e);
                    intent.putExtra("StreamWording", t26Var.f410419f);
                    intent.putExtra("StremWebUrl", t26Var.f410420g);
                    intent.putExtra("KMediaTitle", t26Var.f410421h);
                    intent.putExtra("KStremVideoUrl", t26Var.f410417d);
                    intent.putExtra("KThumUrl", t26Var.f410422i);
                    intent.putExtra("KSta_StremVideoAduxInfo", t26Var.f410423m);
                    intent.putExtra("KSta_StremVideoPublishId", t26Var.f410424n);
                }
                intent.putExtra("KSta_SnsStatExtStr", timeLineObject2.statExtStr);
                if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_ad_landing_page_new_stream_video, 1) > 0) {
                    oq4.l.j(context, "sns", ".ui.SnsAdStreamVideoPlayUI", intent, null);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimeLineClickEvent", "use new stream video play UI", null);
                } else {
                    oq4.l.j(context, "sns", ".ui.VideoAdPlayerUI", intent, null);
                }
                SnsMethodCalculate.markEndTimeMs("goVideoPlayerForAdurl", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
                SnsMethodCalculate.markEndTimeMs("adUrlClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/TimeLineClickEvent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$2");
                return;
            }
            ux6 ux6Var = timeLineObject.webSearchInfo;
            if (ux6Var != null && !com.tencent.mm.sdk.platformtools.x8.K0(ux6Var.f412057d)) {
                SnsMethodCalculate.markStartTimeMs("webSearchClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
                rw.O(i2Var);
                SnsMethodCalculate.markStartTimeMs("goToWebSearchVideoListUI", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
                ux6 ux6Var2 = timeLineObject2.webSearchInfo;
                if (ux6Var2 != null && !com.tencent.mm.sdk.platformtools.x8.K0(ux6Var2.f412057d)) {
                    xa0.z zVar = (xa0.z) bv4.n0.c(xa0.z.class);
                    ((sb0.a2) ((tb0.v0) bv4.n0.c(tb0.v0.class))).getClass();
                    String strOptString = mh4.i2.d("discoverRecommendEntry").optString("wording");
                    ((wa0.u) zVar).getClass();
                    ja6 ja6VarQ = h94.b0.q(ux6Var2, 31, strOptString);
                    ((sb0.e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
                    mh4.l2.r(context, ja6VarQ);
                    ((wa0.u) ((xa0.d0) bv4.n0.c(xa0.d0.class))).getClass();
                    String str = timeLineObject2.UserName;
                    String str2 = timeLineObject2.Id;
                    StringBuffer stringBuffer = new StringBuffer("isShareClick=1&relevant_vid=");
                    stringBuffer.append(ux6Var2.f412057d);
                    stringBuffer.append("&relevant_pre_searchid=");
                    stringBuffer.append(ux6Var2.f412059f);
                    stringBuffer.append("&relevant_shared_openid=");
                    stringBuffer.append(ux6Var2.f412060g);
                    stringBuffer.append("&rec_category=");
                    long j17 = ux6Var2.f412074x;
                    if (j17 > 0) {
                        stringBuffer.append(j17);
                    } else {
                        stringBuffer.append(ux6Var2.f412061h);
                    }
                    stringBuffer.append("&source=");
                    stringBuffer.append(ux6Var2.f412069s);
                    stringBuffer.append("&fromUser=");
                    stringBuffer.append(str);
                    stringBuffer.append("&fromScene=3&targetInfo=");
                    stringBuffer.append(str2);
                    stringBuffer.append("&expand=");
                    stringBuffer.append(ux6Var2.f412058e);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryReportApiLogic", "reportTopStoryClickShareItem 15371 %s", stringBuffer.toString());
                    de5 de5Var = new de5();
                    de5Var.f397325t = stringBuffer.toString();
                    rg0.j1.d().g(new mh4.u1(de5Var));
                }
                SnsMethodCalculate.markEndTimeMs("goToWebSearchVideoListUI", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
                SnsMethodCalculate.markEndTimeMs("webSearchClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/TimeLineClickEvent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$2");
                return;
            }
            int i17 = timeLineObject.ContentObj.f408747e;
            if (i17 == 28 || i17 == 50 || i17 == 59) {
                rw.u(context, i2Var);
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/TimeLineClickEvent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$2");
                return;
            }
            if (i17 == 36) {
                rw.t(context, i2Var);
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/TimeLineClickEvent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$2");
                return;
            }
            if (i17 == 34 || i17 == 45 || i17 == 43) {
                rw.r(context, i2Var, view);
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/TimeLineClickEvent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$2");
                return;
            }
            if (i17 == 29) {
                rw.v(context, i2Var);
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/TimeLineClickEvent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$2");
                return;
            }
            if (i17 == 37) {
                rw.q(context, i2Var);
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/TimeLineClickEvent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$2");
                return;
            }
            if (i17 == 38) {
                rw.p(context, i2Var);
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/TimeLineClickEvent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$2");
                return;
            }
            if (i17 == 53) {
                rw.s(context, i2Var);
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/TimeLineClickEvent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$2");
                return;
            }
            if (i17 == 39) {
                rw.o(context, i2Var);
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/TimeLineClickEvent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$2");
                return;
            }
            if (i17 == 44) {
                rw.G(context, i2Var);
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/TimeLineClickEvent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$2");
                return;
            }
            if (i17 == 46 || i17 == 51) {
                rw.D(context, i2Var);
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/TimeLineClickEvent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$2");
                return;
            }
            if (i17 == 52) {
                rw.M(context, i2Var);
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/TimeLineClickEvent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$2");
                return;
            }
            if ((i17 == 47 || i17 == 48) && !z04.f.c(context, timeLineObject, true)) {
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/TimeLineClickEvent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$2");
                return;
            }
            int i18 = timeLineObject.ContentObj.f408747e;
            if (i18 == 55) {
                rw.F(context, i2Var);
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/TimeLineClickEvent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$2");
                return;
            } else {
                if (i18 == 56) {
                    rw.i(context, i2Var);
                    ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/TimeLineClickEvent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$2");
                    return;
                }
                rw.N(context, i2Var, view, rw.B, rw.a());
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/TimeLineClickEvent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$2");
    }
}
