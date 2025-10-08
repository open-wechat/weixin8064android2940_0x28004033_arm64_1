package com.tencent.mm.plugin.sns.ui.listener;

import android.view.View;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class k0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f159826d;

    public k0(i iVar) {
        this.f159826d = iVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$32");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$32", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i iVar = this.f159826d;
        iVar.J(view);
        if (view.getTag() == null || !(view.getTag() instanceof pw3.i)) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$32", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$32");
            return;
        }
        pw3.i iVar2 = (pw3.i) view.getTag();
        SnsInfo snsInfoJ1 = l4.ic().J1(iVar2.f331487c);
        if (snsInfoJ1 == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$32", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$32");
            return;
        }
        if (snsInfoJ1.isAd()) {
            iVar2.f331489e = System.currentTimeMillis();
            SnsAdClick snsAdClick = new SnsAdClick(i.o(iVar), i.o(iVar) == 0 ? 1 : 2, snsInfoJ1.field_snsId, 20, 0);
            pw3.l0.e(snsAdClick, iVar.f159800h, snsInfoJ1, 20);
            pw3.x0.x0(snsAdClick);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$32", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$32");
    }
}
