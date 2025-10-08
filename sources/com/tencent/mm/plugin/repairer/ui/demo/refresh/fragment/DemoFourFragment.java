package com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment;

import android.content.Context;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import il3.a;
import java.util.ArrayList;
import jl3.l;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/repairer/ui/demo/refresh/fragment/DemoFourFragment;", "Lcom/tencent/mm/plugin/repairer/ui/demo/refresh/fragment/BaseFragment;", "Landroid/widget/AdapterView$OnItemClickListener;", "<init>", "()V", "ui-repairer_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class DemoFourFragment extends BaseFragment implements AdapterView.OnItemClickListener {

    /* renamed from: f, reason: collision with root package name */
    public ListView f148753f;

    /* renamed from: g, reason: collision with root package name */
    public a f148754g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f148755h = true;

    @Override // com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.BaseFragment
    public void S() {
        if (this.f148755h) {
            this.f148755h = false;
            P().c();
        }
    }

    @Override // com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.BaseFragment
    public void T(View view) {
        o.g(view, "view");
        View viewFindViewById = view.findViewById(R.id.f42876lr1);
        o.f(viewFindViewById, "findViewById(...)");
        this.f148746e = (WxRefreshLayout) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.i3a);
        o.f(viewFindViewById2, "findViewById(...)");
        ListView listView = (ListView) viewFindViewById2;
        this.f148753f = listView;
        listView.setOnItemClickListener(this);
        Context context = getContext();
        o.d(context);
        a aVar = new a(context, this.f148745d);
        this.f148754g = aVar;
        ListView listView2 = this.f148753f;
        if (listView2 == null) {
            o.o("listView");
            throw null;
        }
        listView2.setAdapter((ListAdapter) aVar);
        P().setOnSimpleAction(new l(this));
    }

    @Override // com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.BaseFragment
    public void U() {
        a aVar = this.f148754g;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        } else {
            o.o("adapter");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.BaseFragment
    public int getLayoutId() {
        return R.layout.cfa;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/refresh/fragment/DemoFourFragment", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        co.a.makeText(getContext(), i16 + "", 0).show();
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/refresh/fragment/DemoFourFragment", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
