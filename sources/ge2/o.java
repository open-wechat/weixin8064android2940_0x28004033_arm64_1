package ge2;

import android.text.format.DateFormat;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import md2.k4;
import wq4.ry1;

/* loaded from: classes.dex */
public final class o extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public di5.l f237762d;

    /* renamed from: e, reason: collision with root package name */
    public int f237763e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f237764f = new LinkedList();

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f237764f.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        m holder = (m) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = this.f237764f.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        ry1 ry1Var = (ry1) obj;
        TextView textView = holder.f237756e;
        oj.n0(textView.getPaint());
        View viewFindViewById = holder.itemView.findViewById(R.id.f41359ro2);
        View viewFindViewById2 = holder.itemView.findViewById(R.id.f41360ro3);
        int i17 = i16 == 0 ? 4 : 0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/adapters/FinderLiveTaskTimeAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/adapters/FinderLiveTaskTimeAdapter$TaskTimeViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/widget/adapters/FinderLiveTaskTimeAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/adapters/FinderLiveTaskTimeAdapter$TaskTimeViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int i18 = i16 == getItemCount() - 1 ? 4 : 0;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(i18));
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/adapters/FinderLiveTaskTimeAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/adapters/FinderLiveTaskTimeAdapter$TaskTimeViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/widget/adapters/FinderLiveTaskTimeAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/adapters/FinderLiveTaskTimeAdapter$TaskTimeViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        holder.itemView.setOnClickListener(new n(this, i16));
        ((TextView) holder.itemView.findViewById(R.id.ro8)).setText(String.valueOf(i16));
        boolean z16 = i16 == this.f237763e;
        TextView textView2 = holder.f237757f;
        if (z16) {
            View view = holder.f237755d;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/widget/adapters/FinderLiveTaskTimeAdapter$TaskTimeViewHolder", "selected", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList3.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/adapters/FinderLiveTaskTimeAdapter$TaskTimeViewHolder", "selected", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            textView.setAlpha(1.0f);
            textView2.setAlpha(1.0f);
        } else {
            View view2 = holder.f237755d;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(Float.valueOf(0.3f));
            Collections.reverse(arrayList4);
            ie0.a.d(view2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/widget/adapters/FinderLiveTaskTimeAdapter$TaskTimeViewHolder", "selected", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view2.setAlpha(((Float) arrayList4.get(0)).floatValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/adapters/FinderLiveTaskTimeAdapter$TaskTimeViewHolder", "selected", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            textView.setAlpha(0.3f);
            textView2.setAlpha(0.3f);
        }
        if (k4.f304092a.y1(ry1Var)) {
            View view3 = holder.f237759h;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view3, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/widget/adapters/FinderLiveTaskTimeAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/adapters/FinderLiveTaskTimeAdapter$TaskTimeViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/widget/adapters/FinderLiveTaskTimeAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/adapters/FinderLiveTaskTimeAdapter$TaskTimeViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = holder.f237758g;
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(view4, arrayList6.toArray(), "com/tencent/mm/plugin/finder/live/widget/adapters/FinderLiveTaskTimeAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/adapters/FinderLiveTaskTimeAdapter$TaskTimeViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/widget/adapters/FinderLiveTaskTimeAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/adapters/FinderLiveTaskTimeAdapter$TaskTimeViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView.setText(holder.itemView.getContext().getString(R.string.mpd));
            textView2.setVisibility(8);
            return;
        }
        View view5 = holder.f237759h;
        ArrayList arrayList7 = new ArrayList();
        arrayList7.add(0);
        Collections.reverse(arrayList7);
        ie0.a.d(view5, arrayList7.toArray(), "com/tencent/mm/plugin/finder/live/widget/adapters/FinderLiveTaskTimeAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/adapters/FinderLiveTaskTimeAdapter$TaskTimeViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList7.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/plugin/finder/live/widget/adapters/FinderLiveTaskTimeAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/adapters/FinderLiveTaskTimeAdapter$TaskTimeViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view6 = holder.f237758g;
        ArrayList arrayList8 = new ArrayList();
        arrayList8.add(8);
        Collections.reverse(arrayList8);
        ie0.a.d(view6, arrayList8.toArray(), "com/tencent/mm/plugin/finder/live/widget/adapters/FinderLiveTaskTimeAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/adapters/FinderLiveTaskTimeAdapter$TaskTimeViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view6.setVisibility(((Integer) arrayList8.get(0)).intValue());
        ie0.a.f(view6, "com/tencent/mm/plugin/finder/live/widget/adapters/FinderLiveTaskTimeAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/adapters/FinderLiveTaskTimeAdapter$TaskTimeViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        textView.setText(holder.itemView.getContext().getString(R.string.mpc));
        textView2.setVisibility(0);
        textView2.setText(DateFormat.format(holder.itemView.getContext().getString(R.string.mpg), ry1Var.getLong(2) * 1000));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = ad.b(parent.getContext()).inflate(R.layout.dti, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new m(viewInflate);
    }
}
