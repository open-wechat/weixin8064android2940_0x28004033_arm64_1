package com.tencent.mm.plugin.finder.view;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class oo extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final di5.l f124774e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ to f124775f;

    public oo(to toVar, di5.l isLast) {
        kotlin.jvm.internal.o.g(isLast, "isLast");
        this.f124775f = toVar;
        this.f124774e = isLast;
    }

    @Override // c75.r
    public int e() {
        return R.layout.apm;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        Integer num;
        Integer num2;
        no item = (no) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        TextView textView = (TextView) holder.n(R.id.ezm);
        View viewN = holder.n(R.id.ezj);
        View viewN2 = holder.n(R.id.ezn);
        if (i16 == 0) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            num = 8;
            ie0.a.d(viewN2, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/LiveChargeBottomSheet$DataConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/view/LiveChargeBottomSheet$Data;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/view/LiveChargeBottomSheet$DataConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/view/LiveChargeBottomSheet$Data;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            num2 = 0;
        } else {
            num = 8;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            num2 = 0;
            ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/LiveChargeBottomSheet$DataConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/view/LiveChargeBottomSheet$Data;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/view/LiveChargeBottomSheet$DataConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/view/LiveChargeBottomSheet$Data;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (i16 == this.f124775f.f125099d.size() - 1) {
            textView.setTextSize(1, 17.0f);
            textView.setText(textView.getContext().getString(R.string.d8n));
        } else {
            textView.setTextSize(1, 20.0f);
            textView.setText(String.valueOf(item.f124689d));
        }
        if (((Boolean) this.f124774e.invoke(Integer.valueOf(i16))).booleanValue()) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(num2);
            Collections.reverse(arrayList3);
            ie0.a.d(viewN, arrayList3.toArray(), "com/tencent/mm/plugin/finder/view/LiveChargeBottomSheet$DataConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/view/LiveChargeBottomSheet$Data;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/view/LiveChargeBottomSheet$DataConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/view/LiveChargeBottomSheet$Data;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(num);
        Collections.reverse(arrayList4);
        ie0.a.d(viewN, arrayList4.toArray(), "com/tencent/mm/plugin/finder/view/LiveChargeBottomSheet$DataConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/view/LiveChargeBottomSheet$Data;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/view/LiveChargeBottomSheet$DataConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/view/LiveChargeBottomSheet$Data;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        TextView textView = (TextView) holder.n(R.id.ezm);
        kotlin.jvm.internal.o.d(textView);
        j42.n.b(textView, false);
        com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
    }
}
