package com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import g75.a;
import il3.c;
import java.util.List;
import jl3.d;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/repairer/ui/demo/refresh/fragment/DemoEightFragment;", "Lcom/tencent/mm/plugin/repairer/ui/demo/refresh/fragment/BaseFragment;", "<init>", "()V", "ui-repairer_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class DemoEightFragment extends BaseFragment {

    /* renamed from: f, reason: collision with root package name */
    public RecyclerView f148747f;

    /* renamed from: g, reason: collision with root package name */
    public c f148748g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f148749h = true;

    @Override // com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.BaseFragment
    public void S() {
        if (this.f148749h) {
            this.f148749h = false;
            P().c();
        }
    }

    @Override // com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.BaseFragment
    public void T(View view) {
        o.g(view, "view");
        View viewFindViewById = view.findViewById(R.id.lq8);
        o.f(viewFindViewById, "findViewById(...)");
        this.f148747f = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.f42876lr1);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f148746e = (WxRefreshLayout) viewFindViewById2;
        List list = this.f148745d;
        Context context = getContext();
        o.d(context);
        this.f148748g = new c(list, context);
        RecyclerView recyclerView = this.f148747f;
        if (recyclerView == null) {
            o.o("recyclerView");
            throw null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        RecyclerView recyclerView2 = this.f148747f;
        if (recyclerView2 == null) {
            o.o("recyclerView");
            throw null;
        }
        c cVar = this.f148748g;
        if (cVar == null) {
            o.o("adapter");
            throw null;
        }
        recyclerView2.setAdapter(cVar);
        a aVar = new a();
        aVar.f236599a = 0.5f;
        aVar.f236600b = 300;
        aVar.f236601c = true;
        aVar.f236603e = true;
        aVar.f236604f = true;
        aVar.f236605g = true;
        aVar.f236606h = true;
        aVar.f236607i = false;
        aVar.f236608j = true;
        aVar.f236609k = true;
        aVar.f236610l = true;
        aVar.f236611m = true;
        aVar.f236612n = false;
        aVar.f236613o = true;
        aVar.f236614p = false;
        aVar.f236615q = false;
        P().setCommonConfig(aVar);
        P().setOnSimpleAction(new jl3.c(this));
        P().setOnMultiAction(new d());
    }

    @Override // com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.BaseFragment
    public void U() {
        c cVar = this.f148748g;
        if (cVar != null) {
            cVar.notifyDataSetChanged();
        } else {
            o.o("adapter");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.BaseFragment
    public int getLayoutId() {
        return R.layout.cf9;
    }
}
