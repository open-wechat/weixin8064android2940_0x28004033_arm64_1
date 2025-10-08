package com.tencent.mm.plugin.sns.ui.listener;

import android.view.View;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.r2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import java.util.ArrayList;
import rg0.j1;

/* loaded from: classes4.dex */
public class r0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f159843d;

    public r0(i iVar) {
        this.f159843d = iVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$3");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getTag() == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$3");
            return;
        }
        SnsInfo snsInfoA = i.a(this.f159843d, view);
        if (snsInfoA == null || !snsInfoA.isAd()) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$3");
            return;
        }
        if (snsInfoA.getAdSnsInfo().getAdXml().hasVoteInfo()) {
            int iB = r2.b(snsInfoA.getAdSnsInfo().getAdXml().getAdVoteComponentUrl(), snsInfoA.getUxinfo());
            int i16 = iB > 0 ? 1 : 0;
            String adVoteComponentUrl = snsInfoA.getAdSnsInfo().getAdXml().getAdVoteComponentUrl();
            String uxinfo = snsInfoA.getUxinfo();
            String strJ = j1.b().j();
            if (i16 == 0) {
                iB = 2;
            }
            r2.l(adVoteComponentUrl, uxinfo, strJ, iB, i16 ^ 1, "");
            z16 = (i16 ^ 1) == true ? 1 : 0;
        } else {
            z16 = false;
        }
        TimeLineObject timeLine = snsInfoA.getTimeLine();
        if (timeLine.ContentObj.f408747e == 15 && timeLine.sightFolded != 1) {
            i.b(this.f159843d, view, snsInfoA, 1002, snsInfoA.getAdSnsInfo().getAdXml().getRightCanvasInfo(), z16);
        } else if ((snsInfoA.isPhoto() && timeLine.ContentObj.f408750h.size() == 1) || timeLine.ContentObj.f408747e == 7) {
            i.k(this.f159843d, view, snsInfoA, 1002, snsInfoA.getAdSnsInfo().getAdXml().getRightCanvasInfo(), z16);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$3");
    }
}
