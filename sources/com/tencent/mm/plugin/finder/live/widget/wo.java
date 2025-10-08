package com.tencent.mm.plugin.finder.live.widget;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.ax2;
import wq4.hu1;
import wq4.ny2;
import wq4.zw2;

/* loaded from: classes3.dex */
public final class wo extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final ax2 f113553d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ap f113554e;

    public wo(ap apVar, ax2 categoryInfo) {
        kotlin.jvm.internal.o.g(categoryInfo, "categoryInfo");
        this.f113554e = apVar;
        this.f113553d = categoryInfo;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f113553d.getList(2).size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        zd2.z0 z0Var;
        kotlinx.coroutines.flow.i2 i2Var;
        ny2 ny2Var;
        zw2 zw2Var;
        String string;
        kotlinx.coroutines.flow.i2 i2Var2;
        to holder = (to) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        hu1 hu1Var = null;
        holder.f20435i = null;
        ax2 ax2Var = this.f113553d;
        LinkedList list = ax2Var.getList(2);
        kotlin.jvm.internal.o.f(list, "getGame_app_info_list(...)");
        zw2 zw2Var2 = (zw2) ph5.n0.Y(list, i16);
        if (zw2Var2 != null) {
            ep epVar = this.f113554e.f111270h;
            holder.f20435i = zw2Var2;
            String string2 = zw2Var2.getString(1);
            String str = "";
            if (string2 == null) {
                string2 = "";
            }
            holder.f113224o.setText(string2);
            bv4.m mVarC = bv4.n0.c(v52.d5.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            v52.d5 d5Var = (v52.d5) mVarC;
            String string3 = zw2Var2.getString(2);
            v52.d5.M8(d5Var, string3 == null ? "" : string3, holder.f113223n, null, 4, null);
            epVar.getClass();
            md2.k4 k4Var = md2.k4.f304092a;
            qb2.nc ncVar = qb2.nc.f334681a;
            zd2.z0 z0Var2 = (zd2.z0) ncVar.i(zd2.z0.class);
            if (z0Var2 != null && (i2Var2 = z0Var2.f444362f) != null) {
                hu1Var = (hu1) ((kotlinx.coroutines.flow.g3) i2Var2).getValue();
            }
            if (k4Var.T1(hu1Var) && (z0Var = (zd2.z0) ncVar.i(zd2.z0.class)) != null && (i2Var = z0Var.f444365i) != null && (ny2Var = (ny2) ((kotlinx.coroutines.flow.g3) i2Var).getValue()) != null && (zw2Var = (zw2) ny2Var.getCustom(1)) != null && (string = zw2Var.getString(0)) != null) {
                str = string;
            }
            holder.f113225p.setVisibility(kotlin.jvm.internal.o.b(str, zw2Var2.getString(0)) ? 0 : 8);
            holder.itemView.setOnClickListener(new vo(zw2Var2, epVar));
            View view = holder.f113226q;
            int i17 = i16 != ax2Var.getList(2).size() - 1 ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLivePostGameChoosePanel$CustomFragmentPagerAdapter$RecyclerAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/FinderLivePostGameChoosePanel$CustomFragmentPagerAdapter$RecyclerAdapter$ItemHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLivePostGameChoosePanel$CustomFragmentPagerAdapter$RecyclerAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/FinderLivePostGameChoosePanel$CustomFragmentPagerAdapter$RecyclerAdapter$ItemHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(this.f113554e.f367644d).inflate(R.layout.dkh, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new to(this, viewInflate);
    }
}
