package com.tencent.mm.plugin.appbrand.widget.recyclerview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import je0.c;
import me1.g;
import me1.h;
import me1.i;
import me1.j;

/* loaded from: classes9.dex */
public class LoadMoreRecyclerView extends MRecyclerView {
    public View Y1;
    public j Z1;

    /* renamed from: a2, reason: collision with root package name */
    public boolean f86830a2;

    public LoadMoreRecyclerView(Context context) {
        super(context);
        g1();
    }

    private void g1() {
        LinearLayoutManager linearLayoutManagerJ1 = j1();
        super.setLayoutManager(linearLayoutManagerJ1);
        f(new h(this, linearLayoutManagerJ1));
        this.U1.registerAdapterDataObserver(new i(this, linearLayoutManagerJ1));
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.recyclerview.MRecyclerView
    public void addFooterView(View view) {
        int size = ((LinkedList) this.U1.f304429h).size() - 1;
        if (this.Y1 == null || size < 0) {
            super.addFooterView(view);
            return;
        }
        g gVar = this.U1;
        ((LinkedList) gVar.f304429h).add(size, view);
        gVar.notifyItemRangeChanged(gVar.getItemCount() - 1, 1);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.recyclerview.MRecyclerView
    public boolean i1() {
        return this.Y1 != null ? this.U1.getItemCount() == 1 && ((LinkedList) this.U1.f304429h).size() == 1 : super.i1();
    }

    public LinearLayoutManager j1() {
        return new LinearLayoutManager(getContext());
    }

    public void k1(boolean z16) {
        if (this.f86830a2 == z16) {
            return;
        }
        this.f86830a2 = z16;
        View view = this.Y1;
        if (view != null) {
            int i16 = z16 ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/recyclerview/LoadMoreRecyclerView", "showLoading", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/plugin/appbrand/widget/recyclerview/LoadMoreRecyclerView", "showLoading", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
    }

    public void setLoadingView(View view) {
        View view2 = this.Y1;
        if (view2 == view) {
            return;
        }
        if (view2 != null && !view2.equals(view)) {
            h1(this.Y1);
        }
        this.Y1 = view;
        if (view != null) {
            addFooterView(view);
            View view3 = this.Y1;
            int i16 = this.f86830a2 ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            a.d(view3, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/recyclerview/LoadMoreRecyclerView", "setLoadingView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view3, "com/tencent/mm/plugin/appbrand/widget/recyclerview/LoadMoreRecyclerView", "setLoadingView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public void setOnLoadingStateChangedListener(j jVar) {
        this.Z1 = jVar;
    }

    public LoadMoreRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        g1();
    }

    public LoadMoreRecyclerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        g1();
    }

    public void setLoadingView(int i16) {
        setLoadingView(LayoutInflater.from(getContext()).inflate(i16, (ViewGroup) this, false));
    }
}
