package com.tencent.mm.plugin.sns.ui.improve.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.storage.d3;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class l1 implements kt4.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveObserverUIC f159049d;

    public l1(ImproveObserverUIC improveObserverUIC) {
        this.f159049d = improveObserverUIC;
    }

    @Override // at4.a
    public void onChanged(Object obj) {
        nz3.p pVarK;
        String userName;
        SnsMethodCalculate.markStartTimeMs("onChanged", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC$contactObserver$1");
        kt4.c event = (kt4.c) obj;
        SnsMethodCalculate.markStartTimeMs("onChanged", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC$contactObserver$1");
        kotlin.jvm.internal.o.g(event, "event");
        Iterator it = ImproveObserverUIC.B3(this.f159049d).B3().iterator();
        while (it.hasNext()) {
            jz3.s0 s0Var = (jz3.s0) it.next();
            if (s0Var instanceof jz3.e) {
                jz3.i2 i2Var = (jz3.i2) ((jz3.e) s0Var);
                i2Var.getClass();
                SnsMethodCalculate.markStartTimeMs("contactChangeCallback", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
                d3 d3Var = (d3) event.f294028d;
                if (d3Var != null) {
                    pz3.a data = i2Var.getData();
                    if (((data == null || (pVarK = data.k()) == null || (userName = pVarK.getUserName()) == null || d3Var.h1().hashCode() != userName.hashCode()) ? false : true) && d3Var.l2().hashCode() != i2Var.getNickNameText().getF123717i().hashCode()) {
                        i2Var.x("MicroMsg.Improve.Notify", "contactObserver: refresh nickname old:" + ((Object) i2Var.getNickNameText().getF123717i()) + ", new:" + d3Var.l2());
                        i2Var.u();
                    }
                }
                SnsMethodCalculate.markEndTimeMs("contactChangeCallback", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
            }
        }
        SnsMethodCalculate.markEndTimeMs("onChanged", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC$contactObserver$1");
        SnsMethodCalculate.markEndTimeMs("onChanged", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC$contactObserver$1");
    }
}
