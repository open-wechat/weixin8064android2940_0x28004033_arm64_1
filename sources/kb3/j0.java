package kb3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mv.ui.widget.TimeSpansView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class j0 extends c2 {

    /* renamed from: d */
    public final LayoutInflater f288221d;

    /* renamed from: e */
    public final /* synthetic */ TimeSpansView f288222e;

    public j0(TimeSpansView timeSpansView) {
        this.f288222e = timeSpansView;
        this.f288221d = LayoutInflater.from(timeSpansView.getContext());
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return (int) Math.ceil(r0.getTotalDuration() / this.f288222e.V1);
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        i0 holder = (i0) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        double d16 = i16 * this.f288222e.V1;
        holder.f288216d.setText(cn5.b.a((long) d16, d16 >= 3600000.0d ? "H:mm:ss" : "mm:ss", true));
        if (i16 == getItemCount() - 1) {
            View view = holder.f288217e;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/widget/TimeSpansView$SpansAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/mv/ui/widget/TimeSpansView$SpanViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/mv/ui/widget/TimeSpansView$SpansAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/mv/ui/widget/TimeSpansView$SpanViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = holder.f288217e;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/mv/ui/widget/TimeSpansView$SpansAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/mv/ui/widget/TimeSpansView$SpanViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/mv/ui/widget/TimeSpansView$SpansAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/mv/ui/widget/TimeSpansView$SpanViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = this.f288221d.inflate(R.layout.c4o, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new i0(viewInflate);
    }
}
