package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class zj implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsMsgUI f161827d;

    public zj(SnsMsgUI snsMsgUI) {
        this.f161827d = snsMsgUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) throws ClassNotFoundException {
        SnsMethodCalculate.markStartTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$9");
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsMsgUI$9", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        SnsMsgUI snsMsgUI = this.f161827d;
        if (i16 == SnsMsgUI.K6(snsMsgUI).getCount()) {
            snsMsgUI.g7();
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsMsgUI$9", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            SnsMethodCalculate.markEndTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$9");
            return;
        }
        com.tencent.mm.plugin.sns.storage.q1 q1Var = (com.tencent.mm.plugin.sns.storage.q1) SnsMsgUI.K6(snsMsgUI).getItem(i16);
        if (q1Var != null) {
            SnsInfo snsInfoE1 = com.tencent.mm.plugin.sns.model.l4.ic().e1(q1Var.field_snsID);
            SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
            snsMsgUI.getClass();
            SnsMethodCalculate.markStartTimeMs("skipClick", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
            boolean z16 = snsInfoE1 != null && snsInfoE1.getTypeFlag() == 7;
            SnsMethodCalculate.markEndTimeMs("skipClick", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
            SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
            if (!z16) {
                SnsMsgUI.S6(snsMsgUI, q1Var);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsMsgUI$9", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
        SnsMethodCalculate.markEndTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$9");
    }
}
