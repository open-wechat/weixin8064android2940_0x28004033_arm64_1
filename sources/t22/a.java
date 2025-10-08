package t22;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import c75.c;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.o;
import u22.b;

/* loaded from: classes2.dex */
public final class a extends r {

    /* renamed from: e, reason: collision with root package name */
    public final List f360339e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f360340f;

    public a(List dataList, boolean z16) {
        o.g(dataList, "dataList");
        this.f360339e = dataList;
        this.f360340f = z16;
    }

    @Override // c75.r
    public int e() {
        return R.layout.b_o;
    }

    @Override // c75.r
    public void h(s0 holder, c cVar, int i16, int i17, boolean z16, List list) {
        b item = (b) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        TextView textView = (TextView) holder.itemView.findViewById(R.id.ogz);
        textView.setTextSize(1, 12.0f);
        textView.setText(item.f369185d.getString(0));
        boolean z17 = i16 == item.f369186e.f369184a;
        boolean z18 = this.f360340f;
        Context context = holder.f20431e;
        textView.setTextColor(z17 ? !z18 ? context.getColor(R.color.FG_0) : context.getColor(R.color.f35812mj) : !z18 ? context.getColor(R.color.FG_1) : context.getColor(R.color.f35817mo));
        View viewFindViewById = holder.itemView.findViewById(R.id.ogy);
        int i18 = i16 == this.f360339e.size() - 1 ? 8 : 0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i18));
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/activity/topic/convert/FinderTopicInnerTabItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/activity/topic/data/FinderTopicInnerTabData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/activity/topic/convert/FinderTopicInnerTabItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/activity/topic/data/FinderTopicInnerTabData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
