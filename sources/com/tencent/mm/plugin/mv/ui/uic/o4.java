package com.tencent.mm.plugin.mv.ui.uic;

import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class o4 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v4 f142527d;

    public o4(v4 v4Var) {
        this.f142527d = v4Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        if (((qb3.o) obj).f335231a == qb3.p.f335235f) {
            v4 v4Var = this.f142527d;
            WxLinearLayoutManager wxLinearLayoutManager = (WxLinearLayoutManager) ((oh5.n) v4Var.f142679n).getValue();
            int size = v4Var.f142676h.f143239o.size() - 1;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            arrayList.add(Integer.valueOf(size));
            Collections.reverse(arrayList);
            ie0.a.d(wxLinearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvMakerFlexEditUIC$initEditUI$1", "onChanged", "(Lcom/tencent/mm/plugin/mvvmlist/datasource/MvvmListLoadData;)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            wxLinearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            ie0.a.f(wxLinearLayoutManager, "com/tencent/mm/plugin/mv/ui/uic/MusicMvMakerFlexEditUIC$initEditUI$1", "onChanged", "(Lcom/tencent/mm/plugin/mvvmlist/datasource/MvvmListLoadData;)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        }
    }
}
