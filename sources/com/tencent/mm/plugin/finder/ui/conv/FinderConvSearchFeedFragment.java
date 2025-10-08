package com.tencent.mm.plugin.finder.ui.conv;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.j0;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.jd0;
import com.tencent.mm.plugin.finder.storage.wc0;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.plugin.finder.view.refreshloader.FinderLoaderMoreFooter;
import com.tencent.mm.plugin.finder.viewmodel.component.gu;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import h42.n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.z;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/conv/FinderConvSearchFeedFragment;", "Lcom/tencent/mm/plugin/finder/ui/fragment/FinderHomeTabFragment;", "Lq00/e;", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FinderConvSearchFeedFragment extends FinderHomeTabFragment implements q00.e {

    /* renamed from: t */
    public final String f121327t;

    /* renamed from: u */
    public final j0 f121328u;

    /* renamed from: v */
    public boolean f121329v;

    /* renamed from: w */
    public boolean f121330w;

    /* renamed from: x */
    public String f121331x;

    /* renamed from: y */
    public b f121332y;

    /* renamed from: z */
    public k f121333z;

    public FinderConvSearchFeedFragment(String conversation) {
        o.g(conversation, "conversation");
        this.f121327t = conversation;
        this.f121328u = new j0();
        this.f121331x = "";
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    /* renamed from: O */
    public Set getF116373n() {
        return z.y0(new Class[]{jz.class, gu.class});
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment
    /* renamed from: W */
    public int getF114601s() {
        return 197;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment
    public int c0() {
        return 3;
    }

    public void d0(String query, List dataList) {
        o.g(query, "query");
        o.g(dataList, "dataList");
        m2.j("Finder.ConvSearchFeedFragment", "onSearchResult query=" + query + " size=" + dataList.size(), null);
        this.f121331x = query;
        this.f121328u.postValue(dataList);
    }

    public void e0() {
        if (!this.f121329v) {
            this.f121330w = true;
            return;
        }
        k kVar = this.f121333z;
        if (kVar == null) {
            o.o("viewCallback");
            throw null;
        }
        FrameLayout frameLayout = kVar.f121354j;
        if (frameLayout == null) {
            o.o("loadingLayout");
            throw null;
        }
        frameLayout.setVisibility(0);
        View view = kVar.f121355k;
        if (view == null) {
            o.o("loadingView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/conv/FinderConvSearchFeedViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/ui/conv/FinderConvSearchFeedViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = kVar.f121356l;
        if (view2 == null) {
            o.o("nothingView");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/ui/conv/FinderConvSearchFeedViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/ui/conv/FinderConvSearchFeedViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = kVar.f121357m;
        if (view3 == null) {
            o.o("retryView");
            throw null;
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/ui/conv/FinderConvSearchFeedViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/ui/conv/FinderConvSearchFeedViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public int getLayoutId() {
        return R.layout.bcp;
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (this.f121332y != null) {
            return;
        }
        o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        n nVarM3;
        o.g(view, "view");
        super.onViewCreated(view, bundle);
        this.f121332y = new b();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        o.f(fragmentActivityRequireActivity, "requireActivity(...)");
        b bVar = this.f121332y;
        if (bVar == null) {
            o.o("presenter");
            throw null;
        }
        k kVar = new k(fragmentActivityRequireActivity, this, bVar, view, this.f121327t);
        this.f121333z = kVar;
        b bVar2 = this.f121332y;
        if (bVar2 == null) {
            o.o("presenter");
            throw null;
        }
        bVar2.f121336e = kVar;
        k kVarC = bVar2.c();
        kVarC.f121354j = (FrameLayout) kVarC.a(R.id.dg3);
        kVarC.f121355k = kVarC.a(R.id.lbi);
        kVarC.f121356l = kVarC.a(R.id.dft);
        kVarC.f121357m = kVarC.a(R.id.m2g);
        kVarC.f121351g = (FinderRefreshLayout) kVarC.a(R.id.m6e);
        View viewA = kVarC.a(R.id.ebt);
        kVarC.f121358n = viewA;
        Activity activity = kVarC.f121345a;
        viewA.setBackgroundColor(activity.getResources().getColor(R.color.c));
        View view2 = kVarC.f121358n;
        if (view2 == null) {
            o.o("dateHeaderContainer");
            throw null;
        }
        View viewFindViewById = view2.findViewById(R.id.ebs);
        o.f(viewFindViewById, "findViewById(...)");
        kVarC.f121359o = (TextView) viewFindViewById;
        FinderLoaderMoreFooter finderLoaderMoreFooter = new FinderLoaderMoreFooter(activity, null);
        finderLoaderMoreFooter.j(R.layout.bs5);
        kVarC.f121361q = finderLoaderMoreFooter;
        FinderRefreshLayout finderRefreshLayoutC = kVarC.c();
        i75.c cVar = kVarC.f121361q;
        o.d(cVar);
        finderRefreshLayoutC.D(cVar);
        RecyclerView recyclerView = kVarC.c().getRecyclerView();
        o.e(recyclerView, "null cannot be cast to non-null type com.tencent.mm.view.recyclerview.WxRecyclerView");
        kVarC.f121353i = (WxRecyclerView) recyclerView;
        WxRecyclerView wxRecyclerViewB = kVarC.b();
        jd0 jd0Var = kVarC.f121360p;
        wxRecyclerViewB.setLayoutManager(jd0Var.d(activity));
        kVarC.b().setItemAnimator(null);
        kVarC.f121352h = new WxRecyclerAdapter(new FinderConvSearchFeedStaggeredConfig$getItemConvertFactory$1((c) jd0Var, null), kVarC.f121347c.f121335d, false);
        kVarC.b().N(new wc0());
        WxRecyclerView wxRecyclerViewB2 = kVarC.b();
        WxRecyclerAdapter wxRecyclerAdapter = kVarC.f121352h;
        if (wxRecyclerAdapter == null) {
            o.o("adapter");
            throw null;
        }
        wxRecyclerViewB2.setAdapter(wxRecyclerAdapter);
        kVarC.b().f(new f(kVarC));
        FinderConvSearchFeedFragment fragment = kVarC.f121346b;
        o.g(fragment, "fragment");
        jz jzVar = (jz) d05.z.f207384a.b(fragment).e(jz.class);
        if (jzVar != null && (nVarM3 = jzVar.M3(-1)) != null) {
            nVarM3.d(kVarC.b());
        }
        WxRecyclerAdapter wxRecyclerAdapter2 = kVarC.f121352h;
        if (wxRecyclerAdapter2 == null) {
            o.o("adapter");
            throw null;
        }
        wxRecyclerAdapter2.f20416o = new g(kVarC);
        if (wxRecyclerAdapter2 == null) {
            o.o("adapter");
            throw null;
        }
        wxRecyclerAdapter2.f20415n = new j(kVarC);
        this.f121328u.observe(requireActivity(), new a(this));
        this.f121329v = true;
        if (this.f121330w) {
            e0();
        }
    }
}
