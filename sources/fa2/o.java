package fa2;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import md2.k4;
import wq4.th1;
import wq4.wa1;

/* loaded from: classes3.dex */
public final class o extends ea2.i {
    @Override // ea2.i, c75.r
    public int e() {
        return R.layout.am5;
    }

    @Override // ea2.i, c75.r
    /* renamed from: n */
    public void h(s0 holder, ga2.f item, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        ga2.b bVar = item instanceof ga2.b ? (ga2.b) item : null;
        boolean z17 = true;
        if (bVar == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        StaggeredGridLayoutManager.LayoutParams layoutParams2 = layoutParams instanceof StaggeredGridLayoutManager.LayoutParams ? (StaggeredGridLayoutManager.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.f7623i = true;
        }
        View view = holder.itemView;
        Context context = view.getContext();
        Object obj = u3.j.f369215a;
        view.setBackgroundColor(u3.f.a(context, R.color.c));
        int dimensionPixelSize = a3.f181960a.getResources().getDimensionPixelSize(R.dimen.cn);
        holder.itemView.setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
        View viewFindViewById = holder.itemView.findViewById(R.id.f6n);
        if (viewFindViewById != null) {
            if (bVar.f236956g) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/convert/FinderLiveMicAnchorItemConvert/FinderLiveMicAnchorWidgetMicItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/mic/pk/data/MicAnchorUserConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/mic/pk/convert/FinderLiveMicAnchorItemConvert/FinderLiveMicAnchorWidgetMicItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/mic/pk/data/MicAnchorUserConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/convert/FinderLiveMicAnchorItemConvert/FinderLiveMicAnchorWidgetMicItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/mic/pk/data/MicAnchorUserConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/mic/pk/convert/FinderLiveMicAnchorItemConvert/FinderLiveMicAnchorWidgetMicItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/mic/pk/data/MicAnchorUserConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        TextView textView = (TextView) holder.itemView.findViewById(R.id.f6u);
        if (textView != null) {
            wa1 wa1Var = bVar.f236958i;
            if (wa1Var == null) {
                th1 th1Var = bVar.f236964d;
                wa1Var = th1Var != null ? (wa1) th1Var.getCustom(17) : null;
            }
            if (wa1Var == null) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                String string = wa1Var.getString(1);
                if (string != null && string.length() != 0) {
                    z17 = false;
                }
                if (z17) {
                    string = k4.f304092a.T(wa1Var.getLong(0), 4);
                }
                String string2 = textView.getContext().getResources().getString(R.string.njw, k4.f304092a.T(wa1Var.getLong(2), 4));
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                if (!kotlin.jvm.internal.o.b(string, "0")) {
                    string2 = string2 + ' ' + textView.getContext().getResources().getString(R.string.njv, string);
                }
                textView.setText(string2);
            }
        }
        ViewGroup viewGroup = (ViewGroup) holder.itemView.findViewById(R.id.bx);
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        ViewGroup viewGroup2 = (ViewGroup) holder.itemView.findViewById(R.id.a3k);
        if (viewGroup2 == null) {
            return;
        }
        viewGroup2.setVisibility(8);
    }
}
