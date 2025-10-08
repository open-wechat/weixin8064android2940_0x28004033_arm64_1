package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class qq extends c75.r {
    public static final boolean n(kj2.b bVar) {
        return bVar.f290576n && !bVar.f290577o;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0171  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void o(android.view.View r13, kj2.b r14, android.view.View r15, android.view.View r16, android.view.View r17, android.widget.TextView r18, android.widget.TextView r19) {
        /*
            Method dump skipped, instructions count: 397
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.qq.o(android.view.View, kj2.b, android.view.View, android.view.View, android.view.View, android.widget.TextView, android.widget.TextView):void");
    }

    @Override // c75.r
    public int e() {
        return R.layout.b6b;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        kj2.b item = (kj2.b) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        TextView textView = (TextView) holder.n(R.id.e_9);
        TextView textView2 = (TextView) holder.n(R.id.svr);
        TextView textView3 = (TextView) holder.n(R.id.svo);
        View viewN = holder.n(R.id.nej);
        View viewN2 = holder.n(R.id.e_8);
        View viewN3 = holder.n(R.id.d0v);
        View viewN4 = holder.n(R.id.svp);
        View viewN5 = holder.n(R.id.svq);
        if (i16 != 0) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderProfileAllHeaderConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/profile/item/FinderProfileAllHeaderItem;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderProfileAllHeaderConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/profile/item/FinderProfileAllHeaderItem;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderProfileAllHeaderConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/profile/item/FinderProfileAllHeaderItem;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderProfileAllHeaderConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/profile/item/FinderProfileAllHeaderItem;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(item.f290570e);
        int i18 = item.f290572g;
        sb6.append(i18 > 0 ? holder.f20431e.getResources().getString(R.string.ckp, Integer.valueOf(i18)) : "");
        textView.setText(sb6.toString());
        kotlin.jvm.internal.o.d(viewN2);
        lq1.a.h(viewN2, "profile_more");
        lq1.a.a(viewN2, new nq(holder, item));
        lq1.a.k(viewN2, 40, 25496);
        viewN2.setOnClickListener(new oq(item));
        textView2.setText(item.f290578p);
        String str = item.f290579q;
        textView3.setText(str != null ? wk5.i0.s(str, '\n', ' ', false, 4, null) : "");
        o(viewN2, item, viewN3, viewN5, viewN4, textView3, textView2);
        if (n(item)) {
            holder.itemView.setOnClickListener(new pq(item, holder, viewN2, viewN3, viewN5, viewN4, textView3, textView2));
        }
    }
}
