package com.tencent.mm.plugin.sns.ui.listener;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.finder.service.p3;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import pp2.f5;
import pp2.l8;
import vr.v1;
import wq4.i24;
import wq4.kw5;

/* loaded from: classes4.dex */
public class e1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f159770d;

    public e1(i iVar) {
        this.f159770d = iVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ADInfo aDInfoU;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$7");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (!(view.getTag() instanceof String)) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$7");
            return;
        }
        SnsInfo snsInfoJ1 = l4.ic().J1((String) view.getTag());
        if (snsInfoJ1 == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$7");
            return;
        }
        TimeLineObject timeLine = snsInfoJ1.getTimeLine();
        i24 i24Var = timeLine.Location;
        boolean zIsAd = snsInfoJ1.isAd();
        i iVar = this.f159770d;
        if (!zIsAd) {
            if (i.o(iVar) == 0) {
                tv0.w.d(724);
            } else {
                tv0.w.c(724);
            }
            pw3.x0.V(snsInfoJ1);
            snsInfoJ1.isAd();
            snsInfoJ1.getUxinfo();
            String str = i24Var.f401275i;
            Intent intent = new Intent();
            kw5 kw5Var = new kw5();
            kw5Var.set(0, Float.valueOf(i24Var.f401270d));
            kw5Var.set(1, Float.valueOf(i24Var.f401271e));
            kw5Var.set(2, i24Var.f401272f);
            kw5Var.set(3, i24Var.f401273g);
            kw5Var.set(4, i24Var.f401274h);
            kw5Var.set(5, i24Var.f401275i);
            kw5Var.set(6, Integer.valueOf(i24Var.f401276m));
            kw5Var.set(7, i24Var.f401277n);
            kw5Var.set(8, Integer.valueOf(i24Var.f401278o));
            kw5Var.set(9, Integer.valueOf(i24Var.f401279p));
            kw5Var.set(10, Integer.valueOf(i24Var.f401280q));
            kw5Var.set(15, i24Var.f401285v);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            ((f5) bv4.n0.c(f5.class)).getClass();
            g0Var.z(1663L, 0L);
            ((f5) bv4.n0.c(f5.class)).getClass();
            p3.f118731a.b(i.s(iVar), kw5Var, l8.f329501e, 7, timeLine.Id, new d1(this, i24Var, intent, timeLine));
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$7");
            return;
        }
        m2.j("MicroMsg.TimelineClickListener", "click the ad poi button", null);
        ADInfo aDInfoU2 = i.u(iVar, snsInfoJ1);
        if (aDInfoU2 == null) {
            m2.e("MicroMsg.TimelineClickListener", "the adInfo is null", null);
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$7");
            return;
        }
        SnsAdClick snsAdClick = new SnsAdClick(i.o(iVar), i.o(iVar) == 0 ? 1 : 2, snsInfoJ1.field_snsId, 19, 0);
        pw3.l0.e(snsAdClick, iVar.f159800h, snsInfoJ1, 19);
        pw3.x0.x0(snsAdClick);
        if (x8.K0(aDInfoU2.adActionPOILink)) {
            m2.e("MicroMsg.TimelineClickListener", "the adActionPOILink is null", null);
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$7");
            return;
        }
        if (i.o(iVar) == 0) {
            tv0.w.d(724);
        } else {
            tv0.w.c(724);
        }
        pw3.x0.V(snsInfoJ1);
        snsInfoJ1.isAd();
        snsInfoJ1.getUxinfo();
        m2.j("MicroMsg.TimelineClickListener", "open webview url : " + aDInfoU2.adActionPOILink, null);
        Intent intent2 = new Intent();
        if (snsInfoJ1.isAd() && (aDInfoU = i.u(iVar, snsInfoJ1)) != null) {
            intent2.putExtra("KsnsViewId", aDInfoU.viewId);
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("KSnsAdTag", snsAdClick);
        intent2.putExtra("jsapiargs", bundle);
        intent2.putExtra("useJs", true);
        intent2.putExtra("KPublisherId", "sns_" + pw3.x0.t0(snsInfoJ1.field_snsId));
        intent2.putExtra("pre_username", snsInfoJ1.field_userName);
        intent2.putExtra("prePublishId", "sns_" + pw3.x0.t0(snsInfoJ1.field_snsId));
        intent2.putExtra("preUsername", snsInfoJ1.field_userName);
        intent2.putExtra("rawUrl", pw3.x0.b(aDInfoU2.adActionPOILink, aDInfoU2.uxInfo));
        ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.z(intent2, i.s(iVar));
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$7");
    }
}
