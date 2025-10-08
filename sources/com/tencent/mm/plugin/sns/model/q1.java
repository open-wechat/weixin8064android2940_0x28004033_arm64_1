package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class q1 implements rj.h {
    public q1(i1 i1Var) {
    }

    @Override // rj.h
    public void a(Object obj, Object obj2, Object obj3) {
        SnsMethodCalculate.markStartTimeMs("preRemoveCallback", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$2");
        String str = (String) obj;
        com.tencent.mm.memory.r rVar = (com.tencent.mm.memory.r) obj2;
        com.tencent.mm.memory.r rVar2 = (com.tencent.mm.memory.r) obj3;
        SnsMethodCalculate.markStartTimeMs("preRemoveCallback", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$2");
        if (rVar != null && !rVar.e() && !rVar.equals(rVar2)) {
            rVar.f64965g.decrementAndGet();
            rVar.f();
        }
        if (rVar2 != null) {
            rVar2.d();
        }
        qu3.h0.d(str);
        SnsMethodCalculate.markEndTimeMs("preRemoveCallback", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$2");
        SnsMethodCalculate.markEndTimeMs("preRemoveCallback", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$2");
    }
}
