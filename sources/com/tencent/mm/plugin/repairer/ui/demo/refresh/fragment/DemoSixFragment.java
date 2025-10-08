package com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v1;
import com.tencent.mm.R;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import jl3.c0;
import jl3.z;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/repairer/ui/demo/refresh/fragment/DemoSixFragment;", "Lcom/tencent/mm/plugin/repairer/ui/demo/refresh/fragment/BaseFragment;", "<init>", "()V", "jl3/y", "jl3/z", "ui-repairer_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class DemoSixFragment extends BaseFragment {

    /* renamed from: f, reason: collision with root package name */
    public RecyclerView f148767f;

    /* renamed from: g, reason: collision with root package name */
    public z f148768g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f148769h = true;

    @Override // com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.BaseFragment
    public void S() {
        if (this.f148769h) {
            this.f148769h = false;
            P().c();
        }
    }

    @Override // com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.BaseFragment
    public void T(View view) {
        o.g(view, "view");
        View viewFindViewById = view.findViewById(R.id.f42876lr1);
        o.f(viewFindViewById, "findViewById(...)");
        this.f148746e = (WxRefreshLayout) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.lq8);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f148767f = (RecyclerView) viewFindViewById2;
        this.f148768g = new z(this);
        RecyclerView recyclerView = this.f148767f;
        if (recyclerView == null) {
            o.o("recyclerView");
            throw null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        RecyclerView recyclerView2 = this.f148767f;
        if (recyclerView2 == null) {
            o.o("recyclerView");
            throw null;
        }
        z zVar = this.f148768g;
        if (zVar == null) {
            o.o("adapter");
            throw null;
        }
        recyclerView2.setAdapter(zVar);
        RecyclerView recyclerView3 = this.f148767f;
        if (recyclerView3 == null) {
            o.o("recyclerView");
            throw null;
        }
        recyclerView3.setHasFixedSize(true);
        v1 v1Var = new v1();
        RecyclerView recyclerView4 = this.f148767f;
        if (recyclerView4 == null) {
            o.o("recyclerView");
            throw null;
        }
        v1Var.b(recyclerView4);
        P().setOnSimpleAction(new c0(this));
    }

    @Override // com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.BaseFragment
    public void U() {
        z zVar = this.f148768g;
        if (zVar != null) {
            zVar.notifyDataSetChanged();
        } else {
            o.o("adapter");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.BaseFragment
    public int getLayoutId() {
        return R.layout.cfe;
    }
}
