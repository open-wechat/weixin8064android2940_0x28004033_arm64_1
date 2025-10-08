package com.tencent.mm.plugin.finder.search.ui;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.search.FinderMixSearchPresenter;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager;
import com.tencent.mm.plugin.finder.view.refreshloader.FinderLoaderMoreFooter;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import ph5.r0;
import pk2.a;
import rk2.d;
import rk2.e;
import rk2.f;
import rk2.i;
import rk2.j;
import t42.b8;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/search/ui/FinderMixSearchFeedFragment;", "Lcom/tencent/mm/plugin/finder/ui/fragment/FinderHomeTabFragment;", "rk2/d", "rk2/e", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderMixSearchFeedFragment extends FinderHomeTabFragment {
    public static final /* synthetic */ int A = 0;

    /* renamed from: t, reason: collision with root package name */
    public final int f118485t;

    /* renamed from: u, reason: collision with root package name */
    public final FinderMixSearchPresenter f118486u;

    /* renamed from: v, reason: collision with root package name */
    public List f118487v;

    /* renamed from: w, reason: collision with root package name */
    public final g f118488w;

    /* renamed from: x, reason: collision with root package name */
    public final g f118489x;

    /* renamed from: y, reason: collision with root package name */
    public b8 f118490y;

    /* renamed from: z, reason: collision with root package name */
    public final rk2.g f118491z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderMixSearchFeedFragment(a tabData, int i16, FinderMixSearchPresenter finderMixSearchPresenter) {
        super(0, tabData.f327983a);
        o.g(tabData, "tabData");
        this.f118485t = i16;
        this.f118486u = finderMixSearchPresenter;
        this.f118487v = tabData.f327985c;
        this.f118488w = h.a(new i(this));
        this.f118489x = h.a(new rk2.h(this));
        h.a(new j(this));
        this.f118491z = new rk2.g();
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public Set O() {
        return r0.f327433d;
    }

    public final RecyclerView d0() {
        return (RecyclerView) ((n) this.f118489x).getValue();
    }

    public final FinderRefreshLayout e0() {
        return (FinderRefreshLayout) ((n) this.f118488w).getValue();
    }

    public final boolean f0() {
        return this.f118485t == 13;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public int getLayoutId() {
        return f0() ? R.layout.b37 : R.layout.b36;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onCreate(bundle);
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        b8 b8Var;
        super.onDestroy();
        d0().U0(this.f118491z);
        if (((Number) a20.f118939a.x0().p()).intValue() != 1 || (b8Var = this.f118490y) == null) {
            return;
        }
        d0().U0(b8Var);
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        o.g(view, "view");
        super.onViewCreated(view, bundle);
        d0().setLayoutManager(new FinderStaggeredGridLayoutManager(2, 1));
        d0().setAdapter(new d(this));
        d0().N(new e(this, (int) (f0() ? getResources().getDimension(R.dimen.f36490c9) : getResources().getDimension(R.dimen.f36550dv))));
        FinderLoaderMoreFooter finderLoaderMoreFooter = new FinderLoaderMoreFooter(getActivity(), null);
        finderLoaderMoreFooter.j(f0() ? R.layout.bsc : R.layout.bs5);
        e0().D(finderLoaderMoreFooter);
        e0().setOnSimpleAction(new f(this));
        if (((Number) a20.f118939a.x0().p()).intValue() == 1) {
            FinderRefreshLayout finderRefreshLayoutE0 = e0();
            o.f(finderRefreshLayoutE0, "<get-rlLayout>(...)");
            b8 b8Var = new b8("Finder.MixSearchFeedFragment", finderRefreshLayoutE0, 2);
            this.f118490y = b8Var;
            d0().f(b8Var);
        }
        d0().f(this.f118491z);
    }
}
