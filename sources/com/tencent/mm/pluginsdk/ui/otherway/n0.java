package com.tencent.mm.pluginsdk.ui.otherway;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class n0 extends m0 {
    @Override // com.tencent.mm.pluginsdk.ui.otherway.m0, c75.r
    public int e() {
        return R.layout.f44865e23;
    }

    @Override // com.tencent.mm.pluginsdk.ui.otherway.m0, c75.r
    /* renamed from: n */
    public void h(c75.s0 holder, u data, int i16, int i17, boolean z16, List list) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(data, "data");
        super.h(holder, data, i16, i17, z16, list);
        View viewN = holder.n(R.id.f40942sv0);
        View viewN2 = holder.n(R.id.d0v);
        if (viewN2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewN2, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/otherway/OpenWayLineItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/pluginsdk/ui/otherway/DisplayOpenWayInfo;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/pluginsdk/ui/otherway/OpenWayLineItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/pluginsdk/ui/otherway/DisplayOpenWayInfo;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        boolean z17 = data.f180588q;
        if (z17 && data.f180589r) {
            viewN.setBackgroundResource(R.drawable.clm);
            return;
        }
        if (z17) {
            viewN.setBackgroundResource(R.drawable.f37706cs0);
            return;
        }
        if (!data.f180589r) {
            viewN.setBackgroundColor(holder.f20431e.getResources().getColor(R.color.f35332c));
            return;
        }
        viewN.setBackgroundResource(R.drawable.cpm);
        if (viewN2 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/pluginsdk/ui/otherway/OpenWayLineItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/pluginsdk/ui/otherway/DisplayOpenWayInfo;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewN2, "com/tencent/mm/pluginsdk/ui/otherway/OpenWayLineItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/pluginsdk/ui/otherway/DisplayOpenWayInfo;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
