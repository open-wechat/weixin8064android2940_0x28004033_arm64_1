package com.tencent.mm.plugin.sns.ui.listener;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.q2;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import rg0.j1;
import vr.v1;

/* loaded from: classes4.dex */
public class l0 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f159831d;

    public l0(i iVar) {
        this.f159831d = iVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        String str;
        String str2 = "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$33";
        SnsMethodCalculate.markStartTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$33");
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$33", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        m2.j("MicroMsg.TimelineClickListener", "unlike click", null);
        if (!(adapterView.getAdapter() instanceof com.tencent.mm.plugin.sns.ui.k)) {
            m2.s("MicroMsg.TimelineClickListener", "unknown unlike adapter click", null);
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$33", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            SnsMethodCalculate.markEndTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$33");
            return;
        }
        pw3.i iVar = (pw3.i) view.getTag();
        SnsInfo snsInfoJ1 = l4.ic().J1(iVar.f331487c);
        i iVar2 = this.f159831d;
        if (snsInfoJ1 == null) {
            try {
                iVar2.I(view);
            } catch (Exception e16) {
                m2.e("MicroMsg.TimelineClickListener", "onUnLikeFinishError exp=" + e16.toString(), null);
            }
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$33", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            SnsMethodCalculate.markEndTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$33");
            return;
        }
        pw3.h hVar = iVar.f331485a;
        if (i16 == 0) {
            if (snsInfoJ1.isAd()) {
                ADInfo aDInfoU = i.u(iVar2, snsInfoJ1);
                str = "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$33";
                ((rq3.p) ((cw3.b0) bv4.n0.c(cw3.b0.class))).fa(11855, snsInfoJ1.getAdRecSrc(), 3, aDInfoU == null ? "" : aDInfoU.viewId, Integer.valueOf(snsInfoJ1.getAdRecSrc()));
            } else {
                str = "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$33";
            }
            com.tencent.mm.plugin.sns.storage.d dVar = hVar.f331473b.adUnlikeInfo;
            dVar.getClass();
            SnsMethodCalculate.markStartTimeMs("hasReasonOptions", "com.tencent.mm.plugin.sns.storage.ADInfo$AdUnlikeInfo");
            boolean z16 = dVar.a().size() > 0;
            SnsMethodCalculate.markEndTimeMs("hasReasonOptions", "com.tencent.mm.plugin.sns.storage.ADInfo$AdUnlikeInfo");
            if (z16) {
                com.tencent.mm.plugin.sns.ui.k kVar = (com.tencent.mm.plugin.sns.ui.k) adapterView.getAdapter();
                kVar.getClass();
                SnsMethodCalculate.markStartTimeMs("stepForward", "com.tencent.mm.plugin.sns.ui.AdUnLikeReasonAdapter");
                kVar.f159634g++;
                SnsMethodCalculate.markEndTimeMs("stepForward", "com.tencent.mm.plugin.sns.ui.AdUnLikeReasonAdapter");
                kVar.notifyDataSetChanged();
                adapterView.setOnItemClickListener(iVar2.P);
                iVar2.G(view);
                com.tencent.mm.plugin.sns.storage.c cVar = new com.tencent.mm.plugin.sns.storage.c();
                cVar.f156230d = 101;
                cVar.f156233g = iVar.f331489e;
                cVar.f156234h = 0L;
                q2 q2Var = new q2(snsInfoJ1.field_snsId, 8, cVar);
                j1.i();
                j1.n().f345592b.g(q2Var);
                str2 = str;
            } else {
                if (hVar.f331473b.forbidClick) {
                    ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$33", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
                    SnsMethodCalculate.markEndTimeMs("onItemClick", str);
                    return;
                }
                str2 = str;
                iVar2.H(view);
                com.tencent.mm.plugin.sns.storage.c cVar2 = new com.tencent.mm.plugin.sns.storage.c();
                cVar2.f156233g = iVar.f331489e;
                cVar2.f156234h = System.currentTimeMillis();
                q2 q2Var2 = new q2(snsInfoJ1.field_snsId, 8, cVar2);
                j1.i();
                j1.n().f345592b.g(q2Var2);
            }
        } else {
            com.tencent.mm.plugin.sns.storage.l lVar = hVar.f331472a.adFeedbackInfo;
            if (lVar == null) {
                m2.e("MicroMsg.TimelineClickListener", "click feedback item but no report url", null);
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$33", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
                SnsMethodCalculate.markEndTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$33");
                return;
            }
            int i17 = i16 - 1;
            if (i17 < ((LinkedList) lVar.f156313a).size()) {
                String strD = ((com.tencent.mm.plugin.sns.storage.m) ((LinkedList) lVar.f156313a).get(i17)).f156319d;
                try {
                    strD = mx3.z0.d(strD, String.format("snsid=%s", snsInfoJ1.getTimeLine().Id), String.format("aid=%s", snsInfoJ1.getAid()), String.format("traceid=%s", snsInfoJ1.getTraceid()), String.format("uin=%s", j1.b().j()));
                } catch (Exception unused) {
                }
                Intent intent = new Intent();
                intent.putExtra("rawUrl", strD);
                intent.putExtra("useJs", true);
                intent.putExtra("KPublisherId", "sns_" + pw3.x0.t0(snsInfoJ1.field_snsId));
                intent.putExtra("pre_username", snsInfoJ1.field_userName);
                intent.putExtra("prePublishId", "sns_" + pw3.x0.t0(snsInfoJ1.field_snsId));
                intent.putExtra("preUsername", snsInfoJ1.field_userName);
                ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.z(intent, i.s(iVar2));
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$33", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
        SnsMethodCalculate.markEndTimeMs("onItemClick", str2);
    }
}
