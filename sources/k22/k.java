package k22;

import android.view.View;
import android.widget.TextView;
import c75.s0;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class k extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final List f285826e;

    public k(List dataList) {
        kotlin.jvm.internal.o.g(dataList, "dataList");
        this.f285826e = dataList;
    }

    @Override // c75.r
    public int e() {
        return R.layout.b_o;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        l22.d item = (l22.d) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        TextView textView = (TextView) holder.itemView.findViewById(R.id.ogz);
        textView.setTextSize(1, 12.0f);
        textView.setText(item.f295302d.getString(1));
        textView.setTextColor(holder.f20431e.getColor(i16 == item.f295303e.f369184a ? R.color.FG_0 : R.color.FG_1));
        View viewFindViewById = holder.itemView.findViewById(R.id.ogy);
        int i18 = i16 == this.f285826e.size() - 1 ? 8 : 0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i18));
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/activity/poi/convert/FinderPoiInnerTabItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/activity/poi/data/FinderPoiInnerTabData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/activity/poi/convert/FinderPoiInnerTabItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/activity/poi/data/FinderPoiInnerTabData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
