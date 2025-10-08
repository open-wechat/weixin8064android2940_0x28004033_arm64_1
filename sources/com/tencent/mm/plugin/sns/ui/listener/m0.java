package com.tencent.mm.plugin.sns.ui.listener;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.q2;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import rg0.j1;

/* loaded from: classes4.dex */
public class m0 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f159833d;

    public m0(i iVar) {
        this.f159833d = iVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        SnsMethodCalculate.markStartTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$34");
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$34", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        if (view.getTag() != null && (view.getTag() instanceof pw3.i)) {
            pw3.i iVar = (pw3.i) view.getTag();
            if (i16 < iVar.f331485a.f331473b.adUnlikeInfo.a().size()) {
                ADInfo aDInfo = iVar.f331485a.f331473b;
                if (aDInfo.forbidClick) {
                    ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$34", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
                    SnsMethodCalculate.markEndTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$34");
                    return;
                }
                com.tencent.mm.plugin.sns.storage.c cVar = (com.tencent.mm.plugin.sns.storage.c) aDInfo.adUnlikeInfo.a().get(i16);
                m2.j("MicroMsg.TimelineClickListener", "unlike item click, reason=%s, id=%s", cVar.f156227a, Integer.valueOf(cVar.f156230d));
                SnsInfo snsInfoJ1 = l4.ic().J1(iVar.f331487c);
                if (snsInfoJ1 == null) {
                    ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$34", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
                    SnsMethodCalculate.markEndTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$34");
                    return;
                }
                this.f159833d.H(view);
                cVar.f156233g = iVar.f331489e;
                cVar.f156234h = System.currentTimeMillis();
                q2 q2Var = new q2(snsInfoJ1.field_snsId, 8, cVar);
                j1.i();
                j1.n().f345592b.g(q2Var);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$34", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
        SnsMethodCalculate.markEndTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$34");
    }
}
