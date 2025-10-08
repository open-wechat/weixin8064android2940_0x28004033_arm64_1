package com.tencent.mm.plugin.sns.ui.listener;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.WechatWorkSnsStruct;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.q2;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import rg0.j1;

/* loaded from: classes4.dex */
public class w0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f159855d;

    public w0(i iVar) {
        this.f159855d = iVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsInfo snsInfoJ1;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$40");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$40", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f159855d.E(view);
        if (view.getTag() != null && (view.getTag() instanceof pw3.m) && (snsInfoJ1 = l4.ic().J1(((pw3.m) view.getTag()).f331534b)) != null) {
            com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
            String userName = snsInfoJ1.getUserName();
            l0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("reportWechatWorkUnlike", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
            WechatWorkSnsStruct wechatWorkSnsStruct = new WechatWorkSnsStruct();
            wechatWorkSnsStruct.f60075f = wechatWorkSnsStruct.b("OpenimUsername", userName, true);
            wechatWorkSnsStruct.f60073d = 1L;
            wechatWorkSnsStruct.f60074e = 1L;
            wechatWorkSnsStruct.k();
            SnsMethodCalculate.markEndTimeMs("reportWechatWorkUnlike", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
            q2 q2Var = new q2(snsInfoJ1.field_snsId, 9);
            j1.i();
            j1.n().f345592b.g(q2Var);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$40", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$40");
    }
}
