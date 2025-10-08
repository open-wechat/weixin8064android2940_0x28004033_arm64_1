package com.tencent.mm.plugin.finder.order;

import ah0.v;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.order.ui.FinderLiveOrderUI;
import com.tencent.mm.plugin.finder.order.ui.OrderUILogic$buildItemCoverts$1;
import com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import di5.s;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import je0.c;
import ki2.i;
import ki2.j;
import ki2.k;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mi2.e;
import mi2.f;
import pi2.g0;
import pi2.h0;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/finder/order/OrderTabFragment;", "Lcom/tencent/mm/plugin/finder/ui/fragment/MMFinderFragment;", "plugin-order_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class OrderTabFragment extends MMFinderFragment {

    /* renamed from: z */
    public static final /* synthetic */ int f115309z = 0;

    /* renamed from: n */
    public final int f115310n;

    /* renamed from: o */
    public RefreshLoadMoreLayout f115311o;

    /* renamed from: p */
    public WxRecyclerView f115312p;

    /* renamed from: q */
    public TextView f115313q;

    /* renamed from: r */
    public View f115314r;

    /* renamed from: s */
    public View f115315s;

    /* renamed from: t */
    public f f115316t;

    /* renamed from: v */
    public boolean f115318v;

    /* renamed from: w */
    public String f115319w;

    /* renamed from: x */
    public boolean f115320x;

    /* renamed from: u */
    public boolean f115317u = true;

    /* renamed from: y */
    public final s f115321y = new i(this);

    public OrderTabFragment(int i16) {
        this.f115310n = i16;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    /* renamed from: O */
    public Set getF116373n() {
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment
    public void T() {
        super.T();
        this.f115320x = true;
        if (this.f115318v) {
            return;
        }
        X();
    }

    public final void X() {
        f fVar = this.f115316t;
        if (fVar == null) {
            return;
        }
        this.f115318v = true;
        v.V(new e(fVar, ""));
        View view = this.f115314r;
        if (view == null) {
            o.o("loadingView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/order/OrderTabFragment", "refresh", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/finder/order/OrderTabFragment", "refresh", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = this.f115313q;
        if (textView == null) {
            o.o("noResultView");
            throw null;
        }
        textView.setVisibility(8);
        View view2 = this.f115315s;
        if (view2 == null) {
            o.o("retryView");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/order/OrderTabFragment", "refresh", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(view2, "com/tencent/mm/plugin/finder/order/OrderTabFragment", "refresh", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f115311o;
        if (refreshLoadMoreLayout != null) {
            refreshLoadMoreLayout.setVisibility(8);
        } else {
            o.o("rlLayout");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public int getLayoutId() {
        return R.layout.awo;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        String str = this.f115319w;
        if (str != null) {
            f fVar = this.f115316t;
            if (fVar != null) {
                v.V(new e(fVar, str));
            } else {
                o.o("feedLoader");
                throw null;
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        o.g(view, "view");
        super.onViewCreated(view, bundle);
        Context context = view.getContext();
        o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        f fVar = new f((MMActivity) context, this.f115310n, "", 10, this.f115321y);
        this.f115316t = fVar;
        FragmentActivity activity = getActivity();
        FinderLiveOrderUI finderLiveOrderUI = activity instanceof FinderLiveOrderUI ? (FinderLiveOrderUI) activity : null;
        if (finderLiveOrderUI == null || (str = finderLiveOrderUI.f115336y) == null) {
            str = "";
        }
        fVar.f305478i = str;
        this.f115317u = true;
        View viewFindViewById = view.findViewById(R.id.m6e);
        o.f(viewFindViewById, "findViewById(...)");
        RefreshLoadMoreLayout refreshLoadMoreLayout = (RefreshLoadMoreLayout) viewFindViewById;
        this.f115311o = refreshLoadMoreLayout;
        RecyclerView recyclerView = refreshLoadMoreLayout.getRecyclerView();
        o.e(recyclerView, "null cannot be cast to non-null type com.tencent.mm.view.recyclerview.WxRecyclerView");
        this.f115312p = (WxRecyclerView) recyclerView;
        View viewFindViewById2 = view.findViewById(R.id.kcj);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f115313q = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.im7);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f115314r = viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.m2d);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f115315s = viewFindViewById4;
        viewFindViewById4.setOnClickListener(new j(this));
        Context context2 = view.getContext();
        o.f(context2, "getContext(...)");
        WxRecyclerView wxRecyclerView = this.f115312p;
        if (wxRecyclerView == null) {
            o.o("recyclerView");
            throw null;
        }
        f fVar2 = this.f115316t;
        if (fVar2 == null) {
            o.o("feedLoader");
            throw null;
        }
        ArrayList dataList = fVar2.f305477h;
        o.g(dataList, "dataList");
        wxRecyclerView.setLayoutManager(new FinderLinearLayoutManager(context2));
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new OrderUILogic$buildItemCoverts$1(), dataList, false);
        wxRecyclerView.setAdapter(wxRecyclerAdapter);
        wxRecyclerAdapter.f20416o = new g0(dataList, context2);
        wxRecyclerView.N(new h0(context2));
        RefreshLoadMoreLayout refreshLoadMoreLayout2 = this.f115311o;
        if (refreshLoadMoreLayout2 == null) {
            o.o("rlLayout");
            throw null;
        }
        refreshLoadMoreLayout2.setEnablePullDownHeader(false);
        RefreshLoadMoreLayout refreshLoadMoreLayout3 = this.f115311o;
        if (refreshLoadMoreLayout3 == null) {
            o.o("rlLayout");
            throw null;
        }
        View viewInflate = ad.b(getContext()).inflate(R.layout.bs5, (ViewGroup) null);
        o.f(viewInflate, "inflate(...)");
        refreshLoadMoreLayout3.setLoadMoreFooter(viewInflate);
        RefreshLoadMoreLayout refreshLoadMoreLayout4 = this.f115311o;
        if (refreshLoadMoreLayout4 == null) {
            o.o("rlLayout");
            throw null;
        }
        refreshLoadMoreLayout4.setActionCallback(new k(this));
        if (!this.f115320x || this.f115318v) {
            return;
        }
        X();
    }
}
