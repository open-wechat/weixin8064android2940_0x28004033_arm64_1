package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderTagView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.vb5;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class hj extends c75.r {

    /* renamed from: i, reason: collision with root package name */
    public static int f97951i = -2;

    /* renamed from: e, reason: collision with root package name */
    public final gj2.b f97952e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f97953f;

    /* renamed from: g, reason: collision with root package name */
    public FinderTagView f97954g;

    /* renamed from: h, reason: collision with root package name */
    public final gj f97955h;

    public hj(gj2.b viewCallBackTag) {
        kotlin.jvm.internal.o.g(viewCallBackTag, "viewCallBackTag");
        this.f97952e = viewCallBackTag;
        this.f97955h = new gj(this);
    }

    @Override // c75.r
    public int e() {
        return R.layout.b9x;
    }

    @Override // c75.r
    public void g(RecyclerView recyclerView, WxRecyclerAdapter adapter) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(adapter, "adapter");
        super.g(recyclerView, adapter);
        gj gjVar = this.f97955h;
        recyclerView.U0(gjVar);
        recyclerView.f(gjVar);
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        sf2.t item = (sf2.t) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        f97951i = i16;
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).f7623i = true;
        }
        if (item.f355599d.getList(0).isEmpty()) {
            return;
        }
        View viewN = holder.n(R.id.nwt);
        kotlin.jvm.internal.o.f(viewN, "getView(...)");
        FrameLayout frameLayout = (FrameLayout) viewN;
        View viewA = this.f97952e.a();
        FinderTagView.f123659w.a();
        View viewFindViewById = viewA.findViewById(R.id.egh);
        if (viewFindViewById != null) {
            frameLayout.getLayoutParams().height = viewFindViewById.getLayoutParams().height;
            return;
        }
        if (frameLayout.getChildCount() != 0) {
            return;
        }
        FinderTagView finderTagView = new FinderTagView(holder.f20431e);
        vb5 vb5Var = item.f355599d;
        if (vb5Var != null) {
            LinkedList list2 = vb5Var.getList(0);
            if (list2 != null) {
                vr2 vr2Var = new vr2();
                vr2Var.set(0, finderTagView.getContext().getResources().getString(R.string.f6k));
                vr2Var.set(1, -1L);
                finderTagView.tagClickMap.put(Long.valueOf(vr2Var.getLong(1)), 1);
                list2.addFirst(vr2Var);
            }
            finderTagView.setTagData(vb5Var);
            finderTagView.getTagLayout().removeAllViews();
            ((ArrayList) finderTagView.getTagLayout().f123653d).clear();
            int size = finderTagView.getTagData().getList(0).size();
            for (int i18 = 0; i18 < size; i18++) {
                Object obj = finderTagView.getTagData().getList(0).get(i18);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                vr2 vr2Var2 = (vr2) obj;
                View viewInflate = com.tencent.mm.ui.ad.b(finderTagView.getRoot().getContext()).inflate(R.layout.b2e, (ViewGroup) null);
                View viewFindViewById2 = viewInflate.findViewById(R.id.frv);
                kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
                ((TextView) viewFindViewById2).setText(vr2Var2.getString(0));
                if (vr2Var2.getLong(1) == -1) {
                    finderTagView.c(true, viewInflate, i18);
                } else {
                    finderTagView.c(false, viewInflate, i18);
                }
                viewInflate.setOnClickListener(new com.tencent.mm.plugin.finder.view.pj(finderTagView));
                finderTagView.allAddViews.add(viewInflate);
                finderTagView.getTagLayout().addView(viewInflate);
            }
            finderTagView.b();
        }
        finderTagView.getTagLayout().post(new com.tencent.mm.plugin.finder.view.nj(finderTagView));
        FinderTagView.f123659w.a();
        finderTagView.setId(R.id.egh);
        finderTagView.setVisibility(4);
        frameLayout.addView(finderTagView);
        this.f97954g = finderTagView;
        finderTagView.setVisibility(0);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    @Override // c75.r
    public void j(RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        super.j(recyclerView);
    }

    public final void n(ViewGroup parent, c75.s0 holder, RecyclerView recylerView) {
        Object obj;
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(recylerView, "recylerView");
        if (this.f97953f) {
            this.f97953f = false;
            kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
            h0Var.f292782d = holder.n(R.id.nwt);
            kotlin.jvm.internal.h0 h0Var2 = new kotlin.jvm.internal.h0();
            FinderTagView.f123659w.a();
            View viewFindViewById = parent.findViewById(R.id.egh);
            h0Var2.f292782d = viewFindViewById;
            if (viewFindViewById == null || (obj = h0Var.f292782d) == null || ((FrameLayout) obj).getChildCount() != 0) {
                return;
            }
            recylerView.post(new fj(parent, h0Var2, h0Var));
        }
    }
}
