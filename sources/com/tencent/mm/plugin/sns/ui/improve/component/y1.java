package com.tencent.mm.plugin.sns.ui.improve.component;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class y1 extends pb3.t0 {
    public x1 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(MvvmList mvvmList, c75.s itemConvertFactory, x1 x1Var) {
        super(mvvmList, itemConvertFactory, false);
        kotlin.jvm.internal.o.g(mvvmList, "mvvmList");
        kotlin.jvm.internal.o.g(itemConvertFactory, "itemConvertFactory");
        this.I = x1Var;
    }

    @Override // pb3.t0, pb3.m0
    public void i(pb3.o0 pendingData) {
        Object next;
        SnsMethodCalculate.markStartTimeMs("onUpdateAdapter", "com.tencent.mm.plugin.sns.ui.improve.component.SnsRecyclerAdapter");
        kotlin.jvm.internal.o.g(pendingData, "pendingData");
        x1 x1Var = this.I;
        if (x1Var != null) {
            x1Var.j2(pendingData);
        }
        super.i(pendingData);
        x1 x1Var2 = this.I;
        if (x1Var2 != null) {
            x1Var2.C1(pendingData);
        }
        Iterator it = pendingData.f326468c.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            pb3.b bVar = (pb3.b) next;
            if (bVar.f326391a == pb3.c.f326400d && bVar.f326392b == 0 && bVar.f326393c > 0) {
                break;
            }
        }
        if (((pb3.b) next) == null) {
            SnsMethodCalculate.markEndTimeMs("onUpdateAdapter", "com.tencent.mm.plugin.sns.ui.improve.component.SnsRecyclerAdapter");
            return;
        }
        if (kotlin.jvm.internal.o.b(((pz3.a) pendingData.f326466a.get(0)).k().getUserName(), nt0.w1.s())) {
            RecyclerView.LayoutManager layoutManager = Y().getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(linearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/improve/component/SnsRecyclerAdapter", "onUpdateAdapter", "(Lcom/tencent/mm/plugin/mvvmlist/MvvmListPendingData;)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                linearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
                ie0.a.f(linearLayoutManager, "com/tencent/mm/plugin/sns/ui/improve/component/SnsRecyclerAdapter", "onUpdateAdapter", "(Lcom/tencent/mm/plugin/mvvmlist/MvvmListPendingData;)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            } else if (layoutManager != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(layoutManager, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/improve/component/SnsRecyclerAdapter", "onUpdateAdapter", "(Lcom/tencent/mm/plugin/mvvmlist/MvvmListPendingData;)V", "Undefined", "scrollToPosition", "(I)V");
                layoutManager.scrollToPosition(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(layoutManager, "com/tencent/mm/plugin/sns/ui/improve/component/SnsRecyclerAdapter", "onUpdateAdapter", "(Lcom/tencent/mm/plugin/mvvmlist/MvvmListPendingData;)V", "Undefined", "scrollToPosition", "(I)V");
            }
        }
        SnsMethodCalculate.markEndTimeMs("onUpdateAdapter", "com.tencent.mm.plugin.sns.ui.improve.component.SnsRecyclerAdapter");
    }
}
