package com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.R;
import com.tencent.mm.view.refreshLayout.horizontal.WxHRefreshLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import jl3.n;
import jl3.q;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/repairer/ui/demo/refresh/fragment/DemoNineFragment;", "Lcom/tencent/mm/plugin/repairer/ui/demo/refresh/fragment/BaseFragment;", "<init>", "()V", "jl3/m", "ui-repairer_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class DemoNineFragment extends BaseFragment {

    /* renamed from: f, reason: collision with root package name */
    public RecyclerView f148756f;

    /* renamed from: g, reason: collision with root package name */
    public c2 f148757g;

    /* renamed from: i, reason: collision with root package name */
    public WxHRefreshLayout f148759i;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f148758h = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    public boolean f148760m = true;

    @Override // com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.BaseFragment
    public void N(int i16) {
        ArrayList arrayList = this.f148758h;
        arrayList.clear();
        arrayList.addAll(W());
        U();
    }

    @Override // com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.BaseFragment
    public void S() {
        if (this.f148760m) {
            this.f148760m = false;
            WxHRefreshLayout wxHRefreshLayout = this.f148759i;
            if (wxHRefreshLayout != null) {
                wxHRefreshLayout.c();
            } else {
                o.o("hRefreshLayout");
                throw null;
            }
        }
    }

    @Override // com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.BaseFragment
    public void T(View view) {
        o.g(view, "view");
        View viewFindViewById = view.findViewById(R.id.lq8);
        o.f(viewFindViewById, "findViewById(...)");
        this.f148756f = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.f42876lr1);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f148759i = (WxHRefreshLayout) viewFindViewById2;
        this.f148757g = new n(this);
        RecyclerView recyclerView = this.f148756f;
        if (recyclerView == null) {
            o.o("recyclerView");
            throw null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        RecyclerView recyclerView2 = this.f148756f;
        if (recyclerView2 == null) {
            o.o("recyclerView");
            throw null;
        }
        c2 c2Var = this.f148757g;
        if (c2Var == null) {
            o.o("adapter");
            throw null;
        }
        recyclerView2.setAdapter(c2Var);
        WxHRefreshLayout wxHRefreshLayout = this.f148759i;
        if (wxHRefreshLayout != null) {
            wxHRefreshLayout.setOnSimpleAction(new q(this));
        } else {
            o.o("hRefreshLayout");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.BaseFragment
    public void U() {
        c2 c2Var = this.f148757g;
        if (c2Var != null) {
            c2Var.notifyDataSetChanged();
        } else {
            o.o("adapter");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.BaseFragment
    public void V() {
        this.f148758h.addAll(W());
        U();
    }

    public final Collection W() {
        List listAsList = Arrays.asList(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        o.f(listAsList, "asList(...)");
        return listAsList;
    }

    @Override // com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.BaseFragment
    public int getLayoutId() {
        return R.layout.cfb;
    }
}
