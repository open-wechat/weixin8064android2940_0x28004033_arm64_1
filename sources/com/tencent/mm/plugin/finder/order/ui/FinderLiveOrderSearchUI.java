package com.tencent.mm.plugin.finder.order.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.b;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMLiveFinderUI;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.search.FTSSearchView;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import d05.z;
import di5.s;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mi2.j;
import mi2.k;
import oh5.l;
import oi2.g;
import oi2.i;
import ph5.b1;
import ph5.o1;
import pi2.d;
import pi2.e;
import pi2.g0;
import pi2.h0;
import q35.m;
import q35.n;
import q35.v;
import q35.w;
import wk5.n0;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/plugin/finder/order/ui/FinderLiveOrderSearchUI;", "Lcom/tencent/mm/plugin/finder/ui/MMLiveFinderUI;", "Lq35/v;", "Lq35/m;", "Landroid/view/View;", "view", "Loh5/f0;", "onClickClearTextBtn", "onClickBackBtn", "onClickCancelBtn", "<init>", "()V", "plugin-order_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class FinderLiveOrderSearchUI extends MMLiveFinderUI implements v, m {
    public i B;

    /* renamed from: s, reason: collision with root package name */
    public RefreshLoadMoreLayout f115322s;

    /* renamed from: t, reason: collision with root package name */
    public WxRecyclerView f115323t;

    /* renamed from: u, reason: collision with root package name */
    public TextView f115324u;

    /* renamed from: v, reason: collision with root package name */
    public View f115325v;

    /* renamed from: w, reason: collision with root package name */
    public View f115326w;

    /* renamed from: x, reason: collision with root package name */
    public k f115327x;

    /* renamed from: z, reason: collision with root package name */
    public FTSSearchView f115329z;

    /* renamed from: y, reason: collision with root package name */
    public boolean f115328y = true;
    public String A = "";
    public final s C = new e(this);

    @Override // q35.m
    public boolean G0() {
        String string;
        hideVKB();
        FTSSearchView fTSSearchView = this.f115329z;
        if (fTSSearchView == null) {
            o.o("searchView");
            throw null;
        }
        String totalQuery = fTSSearchView.getFtsEditText().getTotalQuery();
        if (totalQuery == null || (string = n0.q0(totalQuery).toString()) == null) {
            string = "";
        }
        if (x8.K0(string)) {
            return true;
        }
        U6(string);
        i iVar = this.B;
        if (iVar != null) {
            g.f319966a.b(string);
            View view = iVar.f319974c;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/order/search/FinderOrderSearchHistoryLogic", "onTextSearch", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/plugin/finder/order/search/FinderOrderSearchHistoryLogic", "onTextSearch", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return false;
    }

    @Override // q35.m
    public void R1(boolean z16) {
    }

    public final void U6(String query) {
        o.g(query, "query");
        k kVar = this.f115327x;
        if (kVar == null) {
            o.o("feedLoader");
            throw null;
        }
        ah0.v.V(new j(kVar, query));
        View view = this.f115325v;
        if (view == null) {
            o.o("loadingView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/order/ui/FinderLiveOrderSearchUI", "startSearch", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/finder/order/ui/FinderLiveOrderSearchUI", "startSearch", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = this.f115324u;
        if (textView == null) {
            o.o("noResultView");
            throw null;
        }
        textView.setVisibility(8);
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f115322s;
        if (refreshLoadMoreLayout == null) {
            o.o("rlLayout");
            throw null;
        }
        refreshLoadMoreLayout.setVisibility(8);
        View view2 = this.f115326w;
        if (view2 == null) {
            o.o("retryView");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/order/ui/FinderLiveOrderSearchUI", "startSearch", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(view2, "com/tencent/mm/plugin/finder/order/ui/FinderLiveOrderSearchUI", "startSearch", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        WxRecyclerView wxRecyclerView = this.f115323t;
        if (wxRecyclerView == null) {
            o.o("recyclerView");
            throw null;
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        a.d(wxRecyclerView, arrayList3.toArray(), "com/tencent/mm/plugin/finder/order/ui/FinderLiveOrderSearchUI", "startSearch", "(Ljava/lang/String;)V", "Undefined", "scrollToPosition", "(I)V");
        wxRecyclerView.Z0(((Integer) arrayList3.get(0)).intValue());
        a.f(wxRecyclerView, "com/tencent/mm/plugin/finder/order/ui/FinderLiveOrderSearchUI", "startSearch", "(Ljava/lang/String;)V", "Undefined", "scrollToPosition", "(I)V");
        ((ni2.a) z.f207384a.a(this).a(ni2.a.class)).B3("go_to_search", b1.d(new l("current_page", "order_list")));
    }

    @Override // q35.m
    public void X4(int i16, w wVar) {
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.awl;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return o1.a(ni2.a.class);
    }

    @Override // q35.v
    public void onClickBackBtn(View view) {
        hideVKB();
        finish();
    }

    public void onClickCancelBtn(View view) {
        hideVKB();
        finish();
    }

    @Override // q35.m
    public void onClickClearTextBtn(View view) {
        FTSSearchView fTSSearchView = this.f115329z;
        if (fTSSearchView == null) {
            o.o("searchView");
            throw null;
        }
        fTSSearchView.getFtsEditText().m();
        showVKB();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FTSSearchView fTSSearchView = new FTSSearchView((Context) this, false);
        this.f115329z = fTSSearchView;
        fTSSearchView.setSearchViewListener(this);
        FTSSearchView fTSSearchView2 = this.f115329z;
        if (fTSSearchView2 == null) {
            o.o("searchView");
            throw null;
        }
        fTSSearchView2.getFtsEditText().setHint(getString(R.string.f46521y8));
        FTSSearchView fTSSearchView3 = this.f115329z;
        if (fTSSearchView3 == null) {
            o.o("searchView");
            throw null;
        }
        fTSSearchView3.getFtsEditText().setFtsEditTextListener(this);
        FTSSearchView fTSSearchView4 = this.f115329z;
        if (fTSSearchView4 == null) {
            o.o("searchView");
            throw null;
        }
        fTSSearchView4.getFtsEditText().setCanDeleteTag(false);
        FTSSearchView fTSSearchView5 = this.f115329z;
        if (fTSSearchView5 == null) {
            o.o("searchView");
            throw null;
        }
        fTSSearchView5.getFtsEditText().g();
        b supportActionBar = getSupportActionBar();
        o.d(supportActionBar);
        FTSSearchView fTSSearchView6 = this.f115329z;
        if (fTSSearchView6 == null) {
            o.o("searchView");
            throw null;
        }
        supportActionBar.y(fTSSearchView6);
        this.A = "";
        FTSSearchView fTSSearchView7 = this.f115329z;
        if (fTSSearchView7 == null) {
            o.o("searchView");
            throw null;
        }
        fTSSearchView7.getFtsEditText().m();
        FTSSearchView fTSSearchView8 = this.f115329z;
        if (fTSSearchView8 == null) {
            o.o("searchView");
            throw null;
        }
        fTSSearchView8.getFtsEditText().s();
        this.B = new i(this, new pi2.c(this), new d());
        String stringExtra = getIntent().getStringExtra("FROM_APP_ID");
        String str = stringExtra == null ? "" : stringExtra;
        AppCompatActivity context = getContext();
        o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        this.f115327x = new k((MMActivity) context, 0, 10, this.C, str);
        this.f115328y = true;
        View viewFindViewById = findViewById(R.id.m6e);
        o.f(viewFindViewById, "findViewById(...)");
        RefreshLoadMoreLayout refreshLoadMoreLayout = (RefreshLoadMoreLayout) viewFindViewById;
        this.f115322s = refreshLoadMoreLayout;
        RecyclerView recyclerView = refreshLoadMoreLayout.getRecyclerView();
        o.e(recyclerView, "null cannot be cast to non-null type com.tencent.mm.view.recyclerview.WxRecyclerView");
        this.f115323t = (WxRecyclerView) recyclerView;
        View viewFindViewById2 = findViewById(R.id.kcj);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f115324u = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.im7);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f115325v = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.m2d);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f115326w = viewFindViewById4;
        viewFindViewById4.setOnClickListener(new pi2.a(this));
        AppCompatActivity context2 = getContext();
        o.f(context2, "getContext(...)");
        WxRecyclerView wxRecyclerView = this.f115323t;
        if (wxRecyclerView == null) {
            o.o("recyclerView");
            throw null;
        }
        k kVar = this.f115327x;
        if (kVar == null) {
            o.o("feedLoader");
            throw null;
        }
        ArrayList dataList = kVar.f305492h;
        o.g(dataList, "dataList");
        wxRecyclerView.setLayoutManager(new FinderLinearLayoutManager(context2));
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new OrderUILogic$buildItemCoverts$1(), dataList, false);
        wxRecyclerView.setAdapter(wxRecyclerAdapter);
        wxRecyclerAdapter.f20416o = new g0(dataList, context2);
        wxRecyclerView.N(new h0(context2));
        RefreshLoadMoreLayout refreshLoadMoreLayout2 = this.f115322s;
        if (refreshLoadMoreLayout2 == null) {
            o.o("rlLayout");
            throw null;
        }
        refreshLoadMoreLayout2.setEnablePullDownHeader(false);
        RefreshLoadMoreLayout refreshLoadMoreLayout3 = this.f115322s;
        if (refreshLoadMoreLayout3 == null) {
            o.o("rlLayout");
            throw null;
        }
        View viewInflate = ad.b(getContext()).inflate(R.layout.bs5, (ViewGroup) null);
        o.f(viewInflate, "inflate(...)");
        refreshLoadMoreLayout3.setLoadMoreFooter(viewInflate);
        RefreshLoadMoreLayout refreshLoadMoreLayout4 = this.f115322s;
        if (refreshLoadMoreLayout4 == null) {
            o.o("rlLayout");
            throw null;
        }
        refreshLoadMoreLayout4.setActionCallback(new pi2.b(this));
        ((ni2.a) z.f207384a.a(this).a(ni2.a.class)).B3("enter_search", b1.d(new l("current_page", "order_list")));
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        i iVar = this.B;
        if (iVar != null) {
            g.f319968c.remove(Integer.valueOf(iVar.hashCode()));
        }
    }

    @Override // q35.l
    public void p2(String str, String str2, List list, n nVar) {
        String string;
        if (str == null || (string = n0.q0(str).toString()) == null) {
            string = "";
        }
        if (x8.K0(string)) {
            View view = this.f115325v;
            if (view == null) {
                o.o("loadingView");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/order/ui/FinderLiveOrderSearchUI", "onEditTextChange", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/tencent/mm/ui/search/FTSEditTextView$TextChangeStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/plugin/finder/order/ui/FinderLiveOrderSearchUI", "onEditTextChange", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/tencent/mm/ui/search/FTSEditTextView$TextChangeStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView = this.f115324u;
            if (textView == null) {
                o.o("noResultView");
                throw null;
            }
            textView.setVisibility(8);
            RefreshLoadMoreLayout refreshLoadMoreLayout = this.f115322s;
            if (refreshLoadMoreLayout == null) {
                o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout.setVisibility(8);
            View view2 = this.f115326w;
            if (view2 == null) {
                o.o("retryView");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/order/ui/FinderLiveOrderSearchUI", "onEditTextChange", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/tencent/mm/ui/search/FTSEditTextView$TextChangeStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(view2, "com/tencent/mm/plugin/finder/order/ui/FinderLiveOrderSearchUI", "onEditTextChange", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/tencent/mm/ui/search/FTSEditTextView$TextChangeStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        i iVar = this.B;
        if (iVar != null) {
            boolean zK0 = x8.K0(string);
            ListView listView = iVar.f319972a;
            if (zK0) {
                listView.setVisibility(0);
            } else {
                listView.setVisibility(8);
            }
        }
    }
}
