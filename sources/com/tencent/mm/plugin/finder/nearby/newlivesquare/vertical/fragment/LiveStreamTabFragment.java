package com.tencent.mm.plugin.finder.nearby.newlivesquare.vertical.fragment;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import bv4.n0;
import ch2.d;
import ch2.f;
import com.tencent.mm.R;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.NewEntranceItemConvertFactory;
import com.tencent.mm.plugin.finder.nest.FinderChildRecyclerView;
import com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment;
import com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager;
import com.tencent.mm.plugin.finder.view.refreshloader.FinderLoaderMoreFooter;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMProcessBar;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import d05.z;
import fg2.i0;
import fh2.j;
import hh2.g;
import hh2.h;
import hh2.i;
import hh2.k;
import hh2.l;
import hh2.m;
import hh2.n;
import hh2.p;
import ih2.a;
import java.util.ArrayList;
import java.util.Set;
import jh2.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.o1;
import rg2.y2;
import ri2.s;
import s00.x0;
import wq4.ac2;
import wq4.i52;
import xh0.y;
import yf2.e;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/finder/nearby/newlivesquare/vertical/fragment/LiveStreamTabFragment;", "Lcom/tencent/mm/plugin/finder/ui/fragment/MMFinderFragment;", "plugin-finder-nearby_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class LiveStreamTabFragment extends MMFinderFragment {

    /* renamed from: n */
    public final a f115147n;

    /* renamed from: o */
    public FinderChildRecyclerView f115148o;

    /* renamed from: p */
    public kh2.a f115149p;

    /* renamed from: q */
    public boolean f115150q;

    public LiveStreamTabFragment(a params) {
        o.g(params, "params");
        this.f115147n = params;
        m2.j("LiveThemeTagFragment", "LiveStreamTabFragment init id: " + params.f270040b + " pos: " + params.f270039a + " hashCode: " + hashCode(), null);
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    /* renamed from: O */
    public Set getF116373n() {
        return o1.a(kh2.a.class);
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment
    /* renamed from: W */
    public int getF114601s() {
        return 0;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onCreate(bundle);
        StringBuilder sb6 = new StringBuilder("LiveStreamTabFragment onCreate id: ");
        a aVar = this.f115147n;
        sb6.append(aVar.f270040b);
        sb6.append(" pos: ");
        sb6.append(aVar.f270039a);
        sb6.append(" hashCode: ");
        sb6.append(hashCode());
        m2.j("LiveThemeTagFragment", sb6.toString(), null);
        this.f115150q = true;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        String string;
        i0 i0Var;
        o.g(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        z zVar = z.f207384a;
        kh2.a aVar = (kh2.a) zVar.b(this).a(kh2.a.class);
        this.f115149p = aVar;
        if (aVar != null) {
            a params = this.f115147n;
            o.g(params, "params");
            Activity context = aVar.getContext();
            o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            View rootView = aVar.getRootView();
            Fragment fragment = aVar.getFragment();
            o.e(fragment, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment");
            hh2.z zVar2 = new hh2.z((MMActivity) context, rootView, (MMFinderFragment) fragment, params);
            aVar.f289503e = zVar2;
            System.currentTimeMillis();
            View view = zVar2.f261692b;
            View viewFindViewById = view.findViewById(R.id.nqo);
            o.f(viewFindViewById, "findViewById(...)");
            WxRecyclerView wxRecyclerView = (WxRecyclerView) viewFindViewById;
            zVar2.f261702l = wxRecyclerView;
            a aVar2 = zVar2.f261693c;
            i52 i52Var = aVar2.f270041c;
            if (i52Var != null) {
                wxRecyclerView.setLayoutManager(new LinearLayoutManager(wxRecyclerView.getContext(), 0, false));
                WxRecyclerView wxRecyclerView2 = zVar2.f261702l;
                if (wxRecyclerView2 == null) {
                    o.o("subTabLayout");
                    throw null;
                }
                c cVar = new c(i52Var, zVar2);
                zVar2.f261705o = cVar;
                wxRecyclerView2.setAdapter(cVar);
                WxRecyclerView wxRecyclerView3 = zVar2.f261702l;
                if (wxRecyclerView3 == null) {
                    o.o("subTabLayout");
                    throw null;
                }
                wxRecyclerView3.setBackgroundColor(wxRecyclerView3.getContext().getResources().getColor(R.color.u));
                if (i52Var.getList(6).isEmpty()) {
                    WxRecyclerView wxRecyclerView4 = zVar2.f261702l;
                    if (wxRecyclerView4 == null) {
                        o.o("subTabLayout");
                        throw null;
                    }
                    wxRecyclerView4.setVisibility(8);
                } else {
                    WxRecyclerView wxRecyclerView5 = zVar2.f261702l;
                    if (wxRecyclerView5 == null) {
                        o.o("subTabLayout");
                        throw null;
                    }
                    wxRecyclerView5.setVisibility(0);
                }
            }
            View viewFindViewById2 = view.findViewById(R.id.lr5);
            o.f(viewFindViewById2, "findViewById(...)");
            zVar2.f261711u = (MMProcessBar) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.lqa);
            o.f(viewFindViewById3, "findViewById(...)");
            FinderChildRecyclerView finderChildRecyclerView = (FinderChildRecyclerView) viewFindViewById3;
            zVar2.f261700j = finderChildRecyclerView;
            zVar2.C = new e(finderChildRecyclerView, 2);
            View viewFindViewById4 = view.findViewById(R.id.m6e);
            o.f(viewFindViewById4, "findViewById(...)");
            zVar2.f261703m = (WxRefreshLayout) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(R.id.auj);
            o.f(viewFindViewById5, "findViewById(...)");
            zVar2.f261701k = viewFindViewById5;
            FinderLoaderMoreFooter finderLoaderMoreFooter = viewFindViewById5 instanceof FinderLoaderMoreFooter ? (FinderLoaderMoreFooter) viewFindViewById5 : null;
            if (finderLoaderMoreFooter != null) {
                finderLoaderMoreFooter.setOnMoving(new h(zVar2));
            }
            FinderChildRecyclerView finderChildRecyclerView2 = zVar2.f261700j;
            if (finderChildRecyclerView2 == null) {
                o.o("recyclerView");
                throw null;
            }
            MMActivity mMActivity = zVar2.f261691a;
            ArrayList arrayList = zVar2.f261706p;
            boolean z16 = !((v4) ((x0) n0.c(x0.class))).ke();
            y yVar = y.f423708u;
            MMActivity activity = zVar2.f261691a;
            o.g(activity, "activity");
            jz jzVar = (jz) zVar.a(activity).a(jz.class);
            if (jzVar == null || (string = Integer.valueOf(jzVar.f126830m).toString()) == null) {
                string = "";
            }
            d dVar = new d(mMActivity, finderChildRecyclerView2, arrayList, false, 0, true, false, z16, null, yVar, 7, string, 0, 4352, null);
            dVar.f229087p = "Vertical_AutoPlayManager";
            dVar.E = new i(dVar, zVar2);
            zVar2.D = dVar;
            ac2 ac2VarG = ((j) aVar2.f270045g).f229341g.g();
            if (ac2VarG != null && (i0Var = zVar2.D) != null) {
                i0Var.f229091t.a(ac2VarG.getInteger(15));
            }
            i0 i0Var2 = zVar2.D;
            if (i0Var2 != null) {
                i0Var2.I(false);
            }
            i0 i0Var3 = zVar2.D;
            if (i0Var3 != null) {
                i0Var3.e(null);
            }
            FinderChildRecyclerView finderChildRecyclerView3 = zVar2.f261700j;
            if (finderChildRecyclerView3 == null) {
                o.o("recyclerView");
                throw null;
            }
            if (Build.VERSION.SDK_INT >= 26) {
                finderChildRecyclerView3.f(new s(activity.getClass().getSimpleName() + '#' + zVar2.f261694d));
            }
            hh2.j jVar = new hh2.j(zVar2);
            y2 y2Var = zVar2.A;
            f fVar = new f(arrayList, jVar, y2Var, new k(zVar2), new l(zVar2), 2);
            FinderChildRecyclerView finderChildRecyclerView4 = zVar2.f261700j;
            if (finderChildRecyclerView4 == null) {
                o.o("recyclerView");
                throw null;
            }
            finderChildRecyclerView4.f(fVar);
            NewEntranceItemConvertFactory newEntranceItemConvertFactory = new NewEntranceItemConvertFactory(zVar2.f261691a, false, false, 0, zVar2.f261704n, new m(zVar2), y2Var);
            zVar2.f261708r = newEntranceItemConvertFactory;
            tg2.h hVar = new tg2.h(newEntranceItemConvertFactory, arrayList);
            hVar.f20416o = new n(zVar2);
            hVar.f20415n = new p(zVar2);
            zVar2.f261707q = hVar;
            FinderChildRecyclerView finderChildRecyclerView5 = zVar2.f261700j;
            if (finderChildRecyclerView5 == null) {
                o.o("recyclerView");
                throw null;
            }
            finderChildRecyclerView5.N(new zh2.a(activity));
            FinderChildRecyclerView finderChildRecyclerView6 = zVar2.f261700j;
            if (finderChildRecyclerView6 == null) {
                o.o("recyclerView");
                throw null;
            }
            finderChildRecyclerView6.setLayoutManager(new FinderStaggeredGridLayoutManager(2, 1));
            FinderChildRecyclerView finderChildRecyclerView7 = zVar2.f261700j;
            if (finderChildRecyclerView7 == null) {
                o.o("recyclerView");
                throw null;
            }
            finderChildRecyclerView7.setAdapter(zVar2.f261707q);
            WxRefreshLayout wxRefreshLayout = zVar2.f261703m;
            if (wxRefreshLayout == null) {
                o.o("refreshLayout");
                throw null;
            }
            wxRefreshLayout.setOnSimpleAction(new hh2.e(zVar2));
            FinderChildRecyclerView finderChildRecyclerView8 = zVar2.f261700j;
            if (finderChildRecyclerView8 == null) {
                o.o("recyclerView");
                throw null;
            }
            c75.o.b(finderChildRecyclerView8, new hh2.f(zVar2), g.f261646d);
            aVar.f289502d = "LiveStreamTabFragmentUIC_" + params.f270040b + '_' + params.f270039a;
        }
        this.f115148o = viewOnCreateView != null ? (FinderChildRecyclerView) viewOnCreateView.findViewById(R.id.lqa) : null;
        return viewOnCreateView;
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        StringBuilder sb6 = new StringBuilder("LiveStreamTabFragment onDestroy id: ");
        a aVar = this.f115147n;
        sb6.append(aVar.f270040b);
        sb6.append(" pos: ");
        sb6.append(aVar.f270039a);
        sb6.append(" hashCode: ");
        sb6.append(hashCode());
        m2.j("LiveThemeTagFragment", sb6.toString(), null);
        this.f115150q = false;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        StringBuilder sb6 = new StringBuilder("LiveStreamTabFragment onResume id: ");
        a aVar = this.f115147n;
        sb6.append(aVar.f270040b);
        sb6.append(" pos: ");
        sb6.append(aVar.f270039a);
        sb6.append(" hashCode: ");
        sb6.append(hashCode());
        m2.j("LiveThemeTagFragment", sb6.toString(), null);
    }
}
