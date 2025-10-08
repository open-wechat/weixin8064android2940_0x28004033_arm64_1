package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes9.dex */
public final class j3 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public vi0.j f110043d;

    /* renamed from: e */
    public final List f110044e;

    /* renamed from: f */
    public final /* synthetic */ FinderLiveCameraOptBeautyPowerfulDetailsViewV2 f110045f;

    public j3(FinderLiveCameraOptBeautyPowerfulDetailsViewV2 finderLiveCameraOptBeautyPowerfulDetailsViewV2) {
        vi0.h hVarA;
        List list;
        vi0.h hVarA2;
        List list2;
        this.f110045f = finderLiveCameraOptBeautyPowerfulDetailsViewV2;
        vi0.d0 d0Var = vi0.d0.f381965a;
        vi0.k kVar = vi0.d0.f381967c;
        this.f110043d = (kVar == null || (hVarA2 = kVar.a(qb2.d.f334249a.c())) == null || (list2 = hVarA2.f381995f) == null) ? null : (vi0.j) ph5.n0.X(list2);
        vi0.k kVar2 = vi0.d0.f381967c;
        this.f110044e = (kVar2 == null || (hVarA = kVar2.a(qb2.d.f334249a.c())) == null || (list = hVarA.f381995f) == null) ? ph5.p0.f327427d : list;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f110044e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        String str;
        k3 holder = (k3) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        List list = this.f110044e;
        vi0.j jVar = (vi0.j) list.get(i16);
        String str2 = "live_beauty_" + jVar.f382037a;
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        View view = holder.f110064d;
        aVar.pe(view, str2);
        s65.a1.h(view, new g3());
        vi0.j jVar2 = (vi0.j) ph5.n0.Y(list, i16);
        if (jVar2 == null || (str = jVar2.f382038b) == null) {
            str = "";
        }
        TextView textView = holder.f110065e;
        textView.setText(str);
        boolean zB = kotlin.jvm.internal.o.b(jVar, this.f110043d);
        sj.a(textView);
        textView.setTextColor(zB ? holder.itemView.getContext().getResources().getColor(R.color.BW_100_Alpha_0_8) : holder.itemView.getContext().getResources().getColor(R.color.BW_100_Alpha_0_3));
        View view2 = holder.f110066f;
        int i17 = zB ? 0 : 4;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$BeautyTypeAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$BeautyTypeViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$BeautyTypeAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$BeautyTypeViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        holder.itemView.setTag(jVar);
        holder.itemView.setOnClickListener(new i3(holder, this, this.f110045f));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = View.inflate(parent.getContext(), R.layout.aoi, null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        k3 k3Var = new k3(viewInflate);
        md2.k4 k4Var = md2.k4.f304092a;
        k4Var.q3(k3Var.f110064d, false);
        TextView textView = k3Var.f110065e;
        k4Var.q3(textView, false);
        k4Var.q3(k3Var.f110066f, false);
        vc4.c cVar = vc4.c.f380935a;
        Context context = textView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        textView.setTextSize(1, cVar.a(context, 15.0f));
        return k3Var;
    }

    public final void v(vi0.j type) {
        kotlin.jvm.internal.o.g(type, "type");
        this.f110043d = type;
        notifyDataSetChanged();
        int iA0 = ph5.n0.a0(this.f110044e, this.f110043d);
        if (iA0 >= 0) {
            RecyclerView recyclerView = this.f110045f.f109434u;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(iA0));
            Collections.reverse(arrayList);
            ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$BeautyTypeAdapter", "setSelected", "(Lcom/tencent/mm/live/core/util/LiveBeautyUtil$BeautyOptionGroup;)V", "Undefined", "smoothScrollToPosition", "(I)V");
            recyclerView.b1(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$BeautyTypeAdapter", "setSelected", "(Lcom/tencent/mm/live/core/util/LiveBeautyUtil$BeautyOptionGroup;)V", "Undefined", "smoothScrollToPosition", "(I)V");
        }
    }
}
