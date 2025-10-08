package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import wq4.na2;
import wq4.ns0;

/* loaded from: classes.dex */
public final class g0 implements pp2.xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderAggregationSettingUI f121595d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f121596e;

    public g0(FinderAggregationSettingUI finderAggregationSettingUI, View view) {
        this.f121595d = finderAggregationSettingUI;
        this.f121596e = view;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        na2 req = (na2) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        this.f121595d.setResult(-1);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_ACCOUNT_SELF_HISTORY_SETTING_BOOLEAN_SYNC, Boolean.TRUE);
        View view = this.f121596e;
        if (view == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderAggregationSettingUI$onCreate$2$2", "onModifyResult", "(Lcom/tencent/mm/protocal/protobuf/FinderModPlayHistoryRequest;Lcom/tencent/mm/protocal/protobuf/FinderCmdRet;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/ui/FinderAggregationSettingUI$onCreate$2$2", "onModifyResult", "(Lcom/tencent/mm/protocal/protobuf/FinderModPlayHistoryRequest;Lcom/tencent/mm/protocal/protobuf/FinderCmdRet;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
