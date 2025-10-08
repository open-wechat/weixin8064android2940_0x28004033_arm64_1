package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class d9 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final /* synthetic */ p9 f111553d;

    public d9(p9 p9Var) {
        this.f111553d = p9Var;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f111553d.f112800j.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        e9 holder = (e9) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        ViewGroup.LayoutParams layoutParams = holder.f111665h.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.setMargins(com.tencent.mm.ui.lk.a(holder.itemView.getContext(), i16 == 0 ? 32 : 10), 0, 0, 0);
        }
        p9 p9Var = this.f111553d;
        Object obj = p9Var.f112800j.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        vi0.i0 i0Var = (vi0.i0) obj;
        vi0.i0 i0Var2 = p9Var.f112801k;
        String str = i0Var2 != null ? i0Var2.f382021a : null;
        ArrayList arrayList = p9Var.f112800j;
        boolean zB = kotlin.jvm.internal.o.b(str, ((vi0.i0) arrayList.get(i16)).f382021a);
        View view = holder.f111663f;
        int i17 = zB ? 0 : 4;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(i17));
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptFilterWidget$CameraOptFilterAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptFilterWidget$CameraOptFilterViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptFilterWidget$CameraOptFilterAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptFilterWidget$CameraOptFilterViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (zB) {
            p9Var.f112802l = holder;
            if (i16 == 0) {
                p9Var.f112794d.setVisibility(4);
                kotlinx.coroutines.q2 q2Var = p9Var.f112807q;
                if (q2Var != null) {
                    kotlinx.coroutines.o2.a(q2Var, null, 1, null);
                }
            }
        }
        View view2 = holder.f111664g;
        int i18 = (i16 == 0 || i0Var.f382024d == i0Var.f382028h) ? 8 : 0;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(Integer.valueOf(i18));
        Collections.reverse(arrayList3);
        ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptFilterWidget$CameraOptFilterAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptFilterWidget$CameraOptFilterViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptFilterWidget$CameraOptFilterAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptFilterWidget$CameraOptFilterViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        Object obj2 = arrayList.get(i16);
        kotlin.jvm.internal.o.f(obj2, "get(...)");
        holder.f111662e.setBackgroundColor(((vi0.i0) obj2).f382025e);
        holder.f111661d.setText(i0Var.f382023c);
        holder.itemView.setOnClickListener(new c9(holder, i0Var, this.f111553d, i16, this));
        View view3 = holder.f111666i;
        int i19 = vi0.d.f381963a.c(vi0.b.f381952g, i0Var.f382027g) ? 0 : 8;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(Integer.valueOf(i19));
        Collections.reverse(arrayList4);
        ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptFilterWidget$CameraOptFilterAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptFilterWidget$CameraOptFilterViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptFilterWidget$CameraOptFilterAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptFilterWidget$CameraOptFilterViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = View.inflate(parent.getContext(), R.layout.aoz, null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new e9(this.f111553d, viewInflate);
    }
}
