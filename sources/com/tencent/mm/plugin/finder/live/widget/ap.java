package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderLiveMultiNoticeListFooter;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import wq4.ax2;
import wq4.go1;

/* loaded from: classes3.dex */
public final class ap extends tw4.h {

    /* renamed from: g */
    public final Map f111269g;

    /* renamed from: h */
    public final /* synthetic */ ep f111270h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ap(ep epVar) {
        super(epVar.f111497e);
        this.f111270h = epVar;
        this.f111269g = new LinkedHashMap();
    }

    @Override // tw4.h
    public int a() {
        LinkedList list;
        go1 go1Var = this.f111270h.N;
        if (go1Var == null || (list = go1Var.getList(4)) == null) {
            return 0;
        }
        return list.size();
    }

    @Override // tw4.h
    public View b(View view, ViewGroup viewGroup, int i16) {
        LinkedList list;
        Map map = this.f111269g;
        View viewInflate = (View) ((LinkedHashMap) map).get(Integer.valueOf(i16));
        Context context = this.f367644d;
        if (viewInflate == null) {
            viewInflate = LayoutInflater.from(context).inflate(R.layout.dsd, viewGroup, false);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        }
        map.put(Integer.valueOf(i16), viewInflate);
        go1 go1Var = this.f111270h.N;
        ax2 ax2Var = (go1Var == null || (list = go1Var.getList(4)) == null) ? null : (ax2) ph5.n0.Y(list, i16);
        if (ax2Var != null) {
            ep epVar = this.f111270h;
            RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.lqa);
            WxRefreshLayout wxRefreshLayout = (WxRefreshLayout) viewInflate.findViewById(R.id.lr8);
            wo woVar = new wo(this, ax2Var);
            if (recyclerView != null) {
                recyclerView.setLayoutManager(new LinearLayoutManager(context));
            }
            if (recyclerView != null) {
                recyclerView.setAdapter(woVar);
            }
            if (wxRefreshLayout != null) {
                wxRefreshLayout.D(new FinderLiveMultiNoticeListFooter(context, null));
            }
            if (wxRefreshLayout != null) {
                wxRefreshLayout.setOnSimpleAction(new yo(epVar, ax2Var, wxRefreshLayout, this, woVar));
            }
            if (recyclerView != null) {
                s65.a1.g(recyclerView, new zo());
            }
        }
        return viewInflate;
    }

    @Override // tw4.h
    public void c(View view, int i16) {
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        LinkedList list;
        go1 go1Var = this.f111270h.N;
        if (go1Var == null || (list = go1Var.getList(4)) == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.viewpager.widget.a
    public CharSequence getPageTitle(int i16) {
        String string;
        LinkedList list;
        ax2 ax2Var;
        go1 go1Var = this.f111270h.N;
        if (go1Var == null || (list = go1Var.getList(4)) == null || (ax2Var = (ax2) ph5.n0.Y(list, i16)) == null || (string = ax2Var.getString(1)) == null) {
            string = "";
        }
        return " " + string + ' ';
    }
}
