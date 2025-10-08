package com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import il3.c;
import java.util.List;
import jl3.x;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/repairer/ui/demo/refresh/fragment/DemoSevFragment;", "Lcom/tencent/mm/plugin/repairer/ui/demo/refresh/fragment/BaseFragment;", "<init>", "()V", "ui-repairer_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class DemoSevFragment extends BaseFragment {

    /* renamed from: f */
    public RecyclerView f148764f;

    /* renamed from: g */
    public c f148765g;

    /* renamed from: h */
    public boolean f148766h = true;

    @Override // com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.BaseFragment
    public void S() {
        if (this.f148766h) {
            this.f148766h = false;
            P().c();
        }
    }

    @Override // com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.BaseFragment
    public void T(View view) {
        o.g(view, "view");
        View viewFindViewById = view.findViewById(R.id.lq8);
        o.f(viewFindViewById, "findViewById(...)");
        this.f148764f = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.lr1);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f148746e = (WxRefreshLayout) viewFindViewById2;
        List list = this.f148745d;
        Context context = getContext();
        o.d(context);
        this.f148765g = new c(list, context);
        RecyclerView recyclerView = this.f148764f;
        if (recyclerView == null) {
            o.o("recyclerView");
            throw null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        RecyclerView recyclerView2 = this.f148764f;
        if (recyclerView2 == null) {
            o.o("recyclerView");
            throw null;
        }
        c cVar = this.f148765g;
        if (cVar == null) {
            o.o("adapter");
            throw null;
        }
        recyclerView2.setAdapter(cVar);
        P().setOnSimpleAction(new x(this));
    }

    @Override // com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.BaseFragment
    public void U() {
        c cVar = this.f148765g;
        if (cVar != null) {
            cVar.notifyDataSetChanged();
        } else {
            o.o("adapter");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.BaseFragment
    public int getLayoutId() {
        return R.layout.cfd;
    }
}
