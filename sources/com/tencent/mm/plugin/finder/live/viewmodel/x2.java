package com.tencent.mm.plugin.finder.live.viewmodel;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class x2 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z2 f111053d;

    public x2(z2 z2Var) {
        this.f111053d = z2Var;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f111053d.f111087g.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        oh5.f0 f0Var;
        n2 holder = (n2) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        z2 z2Var = this.f111053d;
        Object obj = z2Var.f111087g.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        m2 m2Var = (m2) obj;
        holder.f110815f.setText(m2Var.f110790b);
        holder.f110816g.setText(m2Var.f110791c);
        View view = holder.f110817h;
        int i17 = m2Var.f110792d ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderJoinLiveVisibleInfoUIC$mAdapter$2$1", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/viewmodel/FinderJoinLiveVisibleInfoUIC$VisibleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/viewmodel/FinderJoinLiveVisibleInfoUIC$mAdapter$2$1", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/viewmodel/FinderJoinLiveVisibleInfoUIC$VisibleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        holder.f110814e.setOnClickListener(new u2(m2Var, z2Var, this));
        l2 l2Var = m2Var.f110793e;
        if (l2Var != null) {
            holder.f110819m.setText(l2Var.f110757b);
            holder.f110820n.setText(l2Var.f110758c);
            boolean z16 = l2Var.f110759d;
            MMSwitchBtn mMSwitchBtn = holder.f110821o;
            mMSwitchBtn.setCheck(z16);
            mMSwitchBtn.setSwitchListener(new w2(z2Var, l2Var, this));
            if (m2Var.f110792d) {
                View view2 = holder.f110818i;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderJoinLiveVisibleInfoUIC$mAdapter$2$1", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/viewmodel/FinderJoinLiveVisibleInfoUIC$VisibleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/viewmodel/FinderJoinLiveVisibleInfoUIC$mAdapter$2$1", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/viewmodel/FinderJoinLiveVisibleInfoUIC$VisibleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                View view3 = holder.f110818i;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderJoinLiveVisibleInfoUIC$mAdapter$2$1", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/viewmodel/FinderJoinLiveVisibleInfoUIC$VisibleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/viewmodel/FinderJoinLiveVisibleInfoUIC$mAdapter$2$1", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/viewmodel/FinderJoinLiveVisibleInfoUIC$VisibleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            View view4 = holder.f110818i;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderJoinLiveVisibleInfoUIC$mAdapter$2$1", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/viewmodel/FinderJoinLiveVisibleInfoUIC$VisibleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/viewmodel/FinderJoinLiveVisibleInfoUIC$mAdapter$2$1", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/viewmodel/FinderJoinLiveVisibleInfoUIC$VisibleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(this.f111053d.getContext()).inflate(R.layout.f44961e44, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new n2(viewInflate);
    }
}
