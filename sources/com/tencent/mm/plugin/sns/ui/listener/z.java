package com.tencent.mm.plugin.sns.ui.listener;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.s5;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import nt0.w1;
import wq4.hw5;

/* loaded from: classes4.dex */
public class z implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f159860d;

    public z(i iVar) {
        this.f159860d = iVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$22");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$22", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getTag() instanceof SnsInfo) {
            SnsInfo snsInfo = (SnsInfo) view.getTag();
            if (snsInfo.getTypeFlag() == 21 && w1.s().equals(snsInfo.getUserName())) {
                SnsMethodCalculate.markStartTimeMs("reportHBDetail", "com.tencent.mm.plugin.sns.lucky.report.ReportHbReceivePoZhu");
                String str = snsInfo.getTimeLine().Id;
                ThreadLocal threadLocal = uw3.k.f376494a;
                SnsMethodCalculate.markStartTimeMs("getTotalMoney", "com.tencent.mm.plugin.sns.lucky.model.SnsLuckyUtil");
                uw3.k.e(snsInfo, null);
                SnsMethodCalculate.markEndTimeMs("getTotalMoney", "com.tencent.mm.plugin.sns.lucky.model.SnsLuckyUtil");
                uw3.k.d(snsInfo);
                System.currentTimeMillis();
                SnsMethodCalculate.markEndTimeMs("reportHBDetail", "com.tencent.mm.plugin.sns.lucky.report.ReportHbReceivePoZhu");
                uw3.b.a(24);
            }
            Intent intent = new Intent();
            intent.putExtra("key_sendid", snsInfo.getSnsId());
            intent.putExtra("key_feedid", snsInfo.getLocalid());
            intent.setClassName(i.s(this.f159860d), "com.tencent.mm.plugin.sns.lucky.ui.SnsLuckyMoneyDetailUI");
            Activity activityS = i.s(this.f159860d);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(activityS, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$22", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activityS.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(activityS, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$22", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            String localid = snsInfo.getLocalid();
            snsInfo.getSnsId();
            SnsMethodCalculate.markStartTimeMs("prepareSnsLuckyDetailArray", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$22");
            SnsInfo snsInfoE1 = l4.ic().e1(l4.ic().J1(localid).field_snsId);
            if (snsInfoE1 != null) {
                TimeLineObject timeLine = snsInfoE1.getTimeLine();
                if (timeLine != null) {
                    LinkedList linkedList = timeLine.ContentObj.f408750h;
                    if (linkedList.size() > 0) {
                    }
                }
                SnsObject snsObjectE = s5.e(snsInfoE1);
                ArrayList arrayList3 = new ArrayList();
                LinkedList linkedList2 = snsObjectE.SnsRedEnvelops.f401133e;
                if (linkedList2 != null) {
                    for (int i16 = 0; i16 < linkedList2.size(); i16++) {
                        hw5 hw5Var = (hw5) linkedList2.get(i16);
                        e13.a aVar = new e13.a();
                        aVar.f217704a = hw5Var.f401112d;
                        aVar.f217705b = hw5Var.f401113e;
                        aVar.f217706c = hw5Var.f401114f;
                        arrayList3.add(aVar);
                    }
                }
                synchronized (e13.b.class) {
                    e13.b.f217708b = localid;
                    e13.b.f217707a = arrayList3;
                }
            }
            SnsMethodCalculate.markEndTimeMs("prepareSnsLuckyDetailArray", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$22");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$22", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$22");
    }
}
