package com.tencent.mm.plugin.finder.view;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class rm extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final di5.l f124954e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ wm f124955f;

    public rm(wm wmVar, di5.l isLast) {
        kotlin.jvm.internal.o.g(isLast, "isLast");
        this.f124955f = wmVar;
        this.f124954e = isLast;
    }

    @Override // c75.r
    public int e() {
        return R.layout.are;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        qm item = (qm) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        TextView textView = (TextView) holder.n(R.id.ezm);
        View viewN = holder.n(R.id.ezj);
        if (i16 == this.f124955f.f125282g.size() - 1) {
            textView.setTextSize(1, 17.0f);
            textView.setTextColor(textView.getContext().getResources().getColor(R.color.Link_100));
            textView.setText(textView.getContext().getString(R.string.f47319d03));
        } else {
            textView.setTextSize(1, 20.0f);
            textView.setTextColor(textView.getContext().getResources().getColor(R.color.BW_100_Alpha_0_8));
            textView.setText(String.valueOf(item.f124866d));
        }
        if (((Boolean) this.f124954e.invoke(Integer.valueOf(i16))).booleanValue()) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/GameTeamSelectCoinBottomPage$DataConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/view/GameTeamSelectCoinBottomPage$Data;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/view/GameTeamSelectCoinBottomPage$DataConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/view/GameTeamSelectCoinBottomPage$Data;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/GameTeamSelectCoinBottomPage$DataConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/view/GameTeamSelectCoinBottomPage$Data;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/view/GameTeamSelectCoinBottomPage$DataConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/view/GameTeamSelectCoinBottomPage$Data;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
