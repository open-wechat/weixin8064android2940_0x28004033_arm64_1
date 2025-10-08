package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import wq4.tb2;

/* loaded from: classes.dex */
public final class vr extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f99115e = oh5.h.a(ur.f99031d);

    @Override // c75.r
    public int e() {
        return R.layout.aia;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        c42.a item = (c42.a) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        tb2 tb2Var = item.f19512d;
        oe2.z3 z3Var = new oe2.z3(tb2Var.getString(6), f40.f119622f);
        oe2.p1 p1Var = oe2.p1.f319052a;
        fj0.d dVarE = p1Var.e();
        View viewN = holder.n(R.id.f43475o70);
        kotlin.jvm.internal.o.f(viewN, "getView(...)");
        dVarE.c(z3Var, (ImageView) viewN, p1Var.h(oe2.o1.C));
        ((TextView) holder.n(R.id.ebv)).setText(tb2Var.getString(1));
        ((TextView) holder.n(R.id.l1s)).setVisibility(0);
        TextView textView = (TextView) holder.n(R.id.l1s);
        Object[] objArr = {Integer.valueOf(tb2Var.getInteger(3))};
        Context context = holder.f20431e;
        textView.setText(context.getString(R.string.npb, objArr));
        View viewN2 = holder.n(R.id.eig);
        if (viewN2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN2, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderProfileNativeDramaConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/drama/NativeDramaData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderProfileNativeDramaConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/drama/NativeDramaData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewN3 = holder.n(R.id.fuv);
        if (viewN3 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderProfileNativeDramaConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/drama/NativeDramaData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/convert/FinderProfileNativeDramaConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/drama/NativeDramaData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewN4 = holder.n(R.id.e_e);
        if (viewN4 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewN4, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderProfileNativeDramaConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/drama/NativeDramaData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN4.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewN4, "com/tencent/mm/plugin/finder/convert/FinderProfileNativeDramaConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/drama/NativeDramaData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewN5 = holder.n(R.id.f40027a85);
        if (viewN5 != null) {
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewN5, arrayList4.toArray(), "com/tencent/mm/plugin/finder/convert/FinderProfileNativeDramaConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/drama/NativeDramaData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN5.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewN5, "com/tencent/mm/plugin/finder/convert/FinderProfileNativeDramaConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/drama/NativeDramaData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewN6 = holder.n(R.id.f41453g12);
        if (viewN6 != null) {
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal5 = je0.c.f279565a;
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(viewN6, arrayList5.toArray(), "com/tencent/mm/plugin/finder/convert/FinderProfileNativeDramaConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/drama/NativeDramaData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN6.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewN6, "com/tencent/mm/plugin/finder/convert/FinderProfileNativeDramaConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/drama/NativeDramaData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ImageView imageView = (ImageView) holder.n(R.id.f43475o70);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int iIntValue = (((Number) ((oh5.n) this.f99115e).getValue()).intValue() - ((int) context.getResources().getDimension(R.dimen.f36518cz))) / 2;
        layoutParams.width = iIntValue;
        layoutParams.height = (iIntValue / 3) * 4;
        imageView.setLayoutParams(layoutParams);
        Map mapJ = ph5.c1.j(new oh5.l("native_drama_id", ah0.v.t(tb2Var.getLong(0))), new oh5.l("profile_tabid", 16));
        tr trVar = new tr(holder);
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        j42.o0.a(itemView, "native_drama_card", 0, 0, mapJ, trVar, 6, null);
        View itemView2 = holder.itemView;
        kotlin.jvm.internal.o.f(itemView2, "itemView");
        j42.o0.e(itemView2, "native_drama_card", 0, 0, false, false, mapJ, trVar, 30, null);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.i(recyclerView, holder, i16);
        TextView textView = (TextView) holder.n(R.id.l1s);
        if (textView == null) {
            return;
        }
        com.tencent.mm.ui.wj.d(textView, (int) holder.f20431e.getResources().getDimension(R.dimen.f36550dv));
    }
}
