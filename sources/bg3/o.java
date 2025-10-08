package bg3;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class o extends r {
    @Override // c75.r
    public int e() {
        return R.layout.f44795e14;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        d item = (d) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        LinearLayout linearLayout = (LinearLayout) holder.n(R.id.ta_);
        kotlin.jvm.internal.o.d(linearLayout);
        int dimensionPixelSize = linearLayout.getResources().getDimensionPixelSize(item.f15694f);
        SnsMethodCalculate.markStartTimeMs("setPadding_top", "com.tencent.mm.plugin.sns.ad.dsl.DSLLayoutAttributeKt");
        linearLayout.setPadding(linearLayout.getPaddingLeft(), dimensionPixelSize, linearLayout.getPaddingRight(), linearLayout.getPaddingBottom());
        SnsMethodCalculate.markEndTimeMs("setPadding_top", "com.tencent.mm.plugin.sns.ad.dsl.DSLLayoutAttributeKt");
        ((TextView) linearLayout.findViewById(R.id.cd6)).setText(is4.a.r(linearLayout.getContext(), item.f15693e));
        if (item.f15695g) {
            View view = holder.itemView;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/more_info/InfoLabelConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/profile/ui/more_info/ContactInfoItem$Label;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/profile/ui/more_info/InfoLabelConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/profile/ui/more_info/ContactInfoItem$Label;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
            layoutParams.height = -2;
            holder.itemView.setLayoutParams(layoutParams);
            return;
        }
        View view2 = holder.itemView;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/more_info/InfoLabelConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/profile/ui/more_info/ContactInfoItem$Label;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/profile/ui/more_info/InfoLabelConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/profile/ui/more_info/ContactInfoItem$Label;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ViewGroup.LayoutParams layoutParams2 = holder.itemView.getLayoutParams();
        layoutParams2.height = 0;
        holder.itemView.setLayoutParams(layoutParams2);
    }
}
