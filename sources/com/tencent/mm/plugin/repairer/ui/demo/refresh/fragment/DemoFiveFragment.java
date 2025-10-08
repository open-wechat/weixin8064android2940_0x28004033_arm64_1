package com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import jl3.f;
import jl3.i;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/repairer/ui/demo/refresh/fragment/DemoFiveFragment;", "Lcom/tencent/mm/plugin/repairer/ui/demo/refresh/fragment/BaseFragment;", "<init>", "()V", "jl3/e", "jl3/f", "ui-repairer_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class DemoFiveFragment extends BaseFragment {

    /* renamed from: f, reason: collision with root package name */
    public RecyclerView f148750f;

    /* renamed from: g, reason: collision with root package name */
    public f f148751g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f148752h = true;

    @Override // com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.BaseFragment
    public void S() {
        if (this.f148752h) {
            this.f148752h = false;
            P().c();
        }
    }

    @Override // com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.BaseFragment
    public void T(View view) {
        o.g(view, "view");
        View viewFindViewById = view.findViewById(R.id.lq8);
        o.f(viewFindViewById, "findViewById(...)");
        this.f148750f = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.f42876lr1);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f148746e = (WxRefreshLayout) viewFindViewById2;
        f fVar = new f(this);
        this.f148751g = fVar;
        RecyclerView recyclerView = this.f148750f;
        if (recyclerView == null) {
            o.o("recyclerView");
            throw null;
        }
        recyclerView.setAdapter(fVar);
        P().setOnSimpleAction(new i(this));
    }

    @Override // com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.BaseFragment
    public void U() {
        f fVar = this.f148751g;
        if (fVar != null) {
            fVar.notifyDataSetChanged();
        } else {
            o.o("adapter");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.BaseFragment
    public int getLayoutId() {
        return R.layout.cf_;
    }
}
