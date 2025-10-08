package oc1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ArrayAdapter;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo;
import com.tencent.mm.ui.widget.sortlist.DragSortListView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public final class x extends ArrayAdapter {

    /* renamed from: d */
    public final ArrayList f317826d;

    /* renamed from: e */
    public DragSortListView f317827e;

    /* renamed from: f */
    public final oh5.g f317828f;

    /* renamed from: g */
    public final oh5.g f317829g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(Context context, ArrayList dataList) {
        super(context, R.layout.ej, dataList);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(dataList, "dataList");
        this.f317826d = dataList;
        oh5.i iVar = oh5.i.f319904e;
        this.f317828f = oh5.h.b(iVar, u.f317822d);
        this.f317829g = oh5.h.b(iVar, v.f317823d);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public long getItemId(int i16) {
        LocalUsageInfo localUsageInfo = (LocalUsageInfo) getItem(i16);
        StringBuilder sb6 = new StringBuilder();
        kotlin.jvm.internal.o.d(localUsageInfo);
        sb6.append(localUsageInfo.f71954d);
        sb6.append(localUsageInfo.f71956f);
        return sb6.toString().hashCode();
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i16, View view, ViewGroup parent) {
        a0 a0Var;
        kotlin.jvm.internal.o.g(parent, "parent");
        if (view == null || view.getTag() == null) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
            kotlin.jvm.internal.o.f(layoutInflaterFrom, "from(...)");
            View viewInflate = layoutInflaterFrom.inflate(R.layout.ej, parent, false);
            View viewInflate2 = ((ViewStub) viewInflate.findViewById(R.id.chv)).inflate();
            if (viewInflate2 != null) {
                viewInflate2.setBackground(null);
            }
            a0Var = new a0(viewInflate);
        } else {
            Object tag = view.getTag();
            kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.ui.collection.CollectionSortViewHolder");
            a0Var = (a0) tag;
        }
        Object item = getItem(i16);
        kotlin.jvm.internal.o.d(item);
        a0Var.h((LocalUsageInfo) item);
        a0Var.itemView.setClickable(false);
        String str = (String) this.f317828f.getValue();
        View view2 = a0Var.f317782o;
        view2.setContentDescription(str);
        int i17 = i16 == getCount() + (-1) ? 8 : 0;
        View view3 = a0Var.f317783p;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        Collections.reverse(arrayList);
        ie0.a.d(view3, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/collection/CollectionSortViewHolder", "setBottomLineVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/appbrand/ui/collection/CollectionSortViewHolder", "setBottomLineVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setOnClickListener(new w(this, i16));
        View itemView = a0Var.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        return itemView;
    }
}
