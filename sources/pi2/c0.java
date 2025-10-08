package pi2;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class c0 extends c75.r {
    public c0() {
        oh5.h.a(b0.f327469d);
    }

    @Override // c75.r
    public int e() {
        return R.layout.awp;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        String str;
        mi2.l item = (mi2.l) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        TextView textView = (TextView) holder.n(R.id.kll);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(item.f305495e);
        if (item.f305496f > 0) {
            str = " " + item.f305496f;
        } else {
            str = "";
        }
        sb6.append(str);
        textView.setText(sb6.toString());
        View viewN = holder.n(R.id.klk);
        boolean z17 = item.f305497g;
        Context context = holder.f20431e;
        if (z17) {
            if (viewN != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/order/ui/OrderTabConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/order/data/OrderTabFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/order/ui/OrderTabConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/order/data/OrderTabFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            textView.setTextColor(context.getResources().getColor(R.color.FG_0));
        } else {
            if (viewN != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/order/ui/OrderTabConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/order/data/OrderTabFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/order/ui/OrderTabConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/order/data/OrderTabFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            textView.setTextColor(context.getResources().getColor(R.color.FG_1));
        }
        textView.post(new a0(viewN, textView));
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
