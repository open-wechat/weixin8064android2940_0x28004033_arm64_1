package com.tencent.mm.plugin.finder.nearby.ui.special.fragment;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import bi2.d;
import bi2.h;
import bi2.i;
import bi2.j;
import bi2.l;
import bi2.m;
import bi2.n;
import bi2.x;
import bi2.y;
import bv4.n0;
import ch2.f;
import com.tencent.mm.R;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.finder.assist.z3;
import com.tencent.mm.plugin.finder.nearby.ui.special.factory.ThemeLargeLivingItemConvertFactory;
import com.tencent.mm.plugin.finder.nearby.ui.special.factory.ThemeLivingItemConvertFactory;
import com.tencent.mm.plugin.finder.nearby.ui.special.factory.ThemeSmallLivingItemConvertFactory;
import com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment;
import com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.lk;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import di2.a;
import ei2.p;
import fg2.i0;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lf0.g;
import ph5.z;
import rg2.t2;
import ri2.s;
import s00.x0;
import yc2.z0;
import yf2.e;
import zh2.b;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/finder/nearby/ui/special/fragment/LiveThemeTagFragment;", "Lcom/tencent/mm/plugin/finder/ui/fragment/MMFinderFragment;", "plugin-finder-nearby_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class LiveThemeTagFragment extends MMFinderFragment {

    /* renamed from: n, reason: collision with root package name */
    public final a f115177n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f115178o;

    public LiveThemeTagFragment(a params) {
        o.g(params, "params");
        this.f115177n = params;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    /* renamed from: O */
    public Set getF116373n() {
        return z.y0(new Class[]{jz.class, y.class});
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment
    public void T() {
        Intent intent;
        super.T();
        this.f115178o = true;
        FragmentActivity activity = getActivity();
        int intExtra = 0;
        if (activity != null && (intent = activity.getIntent()) != null) {
            intExtra = intent.getIntExtra("KEY_SHARE_TYPE", 0);
        }
        z3 z3Var = z3.f97244a;
        String strValueOf = String.valueOf(hashCode());
        String strValueOf2 = String.valueOf(getF114601s());
        String strValueOf3 = String.valueOf(getF114601s());
        g gVar = new g();
        a aVar = this.f115177n;
        gVar.s("topic_id", aVar.f211698b);
        gVar.s("topic_title", aVar.f211700d);
        gVar.s("tag_id", aVar.f211699c);
        if (intExtra > 0) {
            gVar.o("share_type", intExtra);
        }
        String string = gVar.toString();
        o.f(string, "toString(...)");
        z3Var.c(strValueOf, strValueOf2, strValueOf3, string);
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment
    public void U() {
        super.U();
        this.f115178o = false;
        String hashCode = String.valueOf(hashCode());
        o.g(hashCode, "hashCode");
        z0.a(z0.f434729a, hashCode, null, 2, null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment
    /* renamed from: W */
    public int getF114601s() {
        a aVar = this.f115177n;
        if (aVar.f211706j == 2) {
            return 329;
        }
        int i16 = aVar.f211701e;
        if (i16 == 4 || i16 == 11) {
            return 261;
        }
        return i16 == 10 ? 260 : 0;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        String string;
        o.g(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        y yVar = (y) d05.z.f207384a.b(this).a(y.class);
        yVar.getClass();
        a params = this.f115177n;
        o.g(params, "params");
        Activity context = yVar.getContext();
        o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        View rootView = yVar.getRootView();
        Fragment fragment = yVar.getFragment();
        o.e(fragment, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment");
        x xVar = new x((MMActivity) context, rootView, (MMFinderFragment) fragment, params);
        yVar.f16377d = xVar;
        View view = xVar.f16352b;
        View viewFindViewById = view.findViewById(R.id.lqa);
        o.f(viewFindViewById, "findViewById(...)");
        WxRecyclerView wxRecyclerView = (WxRecyclerView) viewFindViewById;
        xVar.f16363m = wxRecyclerView;
        int i16 = xVar.f16358h;
        xVar.f16376z = new e(wxRecyclerView, (i16 == 11 || i16 == 4) ? 2 : 1);
        View viewFindViewById2 = view.findViewById(R.id.m6e);
        o.f(viewFindViewById2, "findViewById(...)");
        xVar.f16364n = (WxRefreshLayout) viewFindViewById2;
        WxRecyclerView wxRecyclerView2 = xVar.f16363m;
        if (wxRecyclerView2 == null) {
            o.o("recyclerView");
            throw null;
        }
        int i17 = Build.VERSION.SDK_INT;
        MMFinderFragment fragment2 = xVar.f16353c;
        MMActivity activity = xVar.f16351a;
        if (i17 >= 26) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(activity.getClass().getSimpleName());
            sb6.append('#');
            o.g(fragment2, "fragment");
            jz jzVar = (jz) d05.z.f207384a.b(fragment2).a(jz.class);
            sb6.append(jzVar != null ? Integer.valueOf(jzVar.f126830m) : null);
            wxRecyclerView2.f(new s(sb6.toString()));
        }
        ArrayList arrayList = xVar.f16367q;
        f fVar = new f(arrayList, new bi2.g(xVar), xVar.f16373w, new h(xVar), new i(xVar), (i16 == 11 || i16 == 4) ? 2 : 1);
        WxRecyclerView wxRecyclerView3 = xVar.f16363m;
        if (wxRecyclerView3 == null) {
            o.o("recyclerView");
            throw null;
        }
        wxRecyclerView3.f(fVar);
        xVar.f16374x = fVar;
        a aVar = xVar.f16354d;
        if (i16 == 11 || i16 == 4) {
            xVar.f16369s = new ThemeSmallLivingItemConvertFactory(xVar.f16351a, fragment2.getF114601s(), 0.0f, 4, null);
            xVar.f16365o = new FinderStaggeredGridLayoutManager(2, 1);
            WxRecyclerView wxRecyclerView4 = xVar.f16363m;
            if (wxRecyclerView4 == null) {
                o.o("recyclerView");
                throw null;
            }
            zh2.a aVar2 = new zh2.a(activity);
            if (aVar.f211705i == 1) {
                aVar2.f444815g = lk.a(a3.f181960a, 12);
            }
            wxRecyclerView4.N(aVar2);
        } else {
            xVar.f16369s = new ThemeLargeLivingItemConvertFactory(activity, fragment2.getF114601s(), xVar.B);
            xVar.f16365o = new FinderStaggeredGridLayoutManager(1, 1);
            WxRecyclerView wxRecyclerView5 = xVar.f16363m;
            if (wxRecyclerView5 == null) {
                o.o("recyclerView");
                throw null;
            }
            wxRecyclerView5.N(new b(activity));
        }
        ThemeLivingItemConvertFactory themeLivingItemConvertFactory = xVar.f16369s;
        o.d(themeLivingItemConvertFactory);
        bi2.a aVar3 = new bi2.a(themeLivingItemConvertFactory, arrayList);
        aVar3.f20416o = new j(xVar);
        aVar3.f20415n = new l(xVar);
        xVar.f16368r = aVar3;
        WxRecyclerView wxRecyclerView6 = xVar.f16363m;
        if (wxRecyclerView6 == null) {
            o.o("recyclerView");
            throw null;
        }
        RecyclerView.LayoutManager layoutManager = xVar.f16365o;
        if (layoutManager == null) {
            o.o("recyclerViewLayoutManager");
            throw null;
        }
        wxRecyclerView6.setLayoutManager(layoutManager);
        WxRecyclerView wxRecyclerView7 = xVar.f16363m;
        if (wxRecyclerView7 == null) {
            o.o("recyclerView");
            throw null;
        }
        wxRecyclerView7.setAdapter(xVar.f16368r);
        WxRefreshLayout wxRefreshLayout = xVar.f16364n;
        if (wxRefreshLayout == null) {
            o.o("refreshLayout");
            throw null;
        }
        wxRefreshLayout.setOnSimpleAction(new m(xVar));
        WxRecyclerView wxRecyclerView8 = xVar.f16363m;
        if (wxRecyclerView8 == null) {
            o.o("recyclerView");
            throw null;
        }
        c75.o.b(wxRecyclerView8, new n(xVar), d.f16311d);
        WxRecyclerView wxRecyclerView9 = xVar.f16363m;
        if (wxRecyclerView9 == null) {
            o.o("recyclerView");
            throw null;
        }
        MMActivity mMActivity = xVar.f16351a;
        boolean z16 = !((v4) ((x0) n0.c(x0.class))).ke();
        int i18 = aVar.f211705i;
        xh0.y yVar2 = i18 == 1 ? xh0.y.f423713z : xh0.y.f423708u;
        int i19 = i18 == 1 ? 7 : 20;
        o.g(fragment2, "fragment");
        d05.z zVar = d05.z.f207384a;
        jz jzVar2 = (jz) zVar.b(fragment2).a(jz.class);
        if (jzVar2 == null || (string = Integer.valueOf(jzVar2.f126830m).toString()) == null) {
            string = "";
        }
        i0 i0Var = new i0(mMActivity, wxRecyclerView9, arrayList, false, 0, true, false, z16, null, yVar2, i19, string, (i16 == 11 || i16 == 4) ? 2 : 1, false, null, 24832, null);
        i0Var.f229087p = "Theme_AutoPlayManager";
        i0Var.E = new bi2.e(xVar);
        xVar.A = i0Var;
        i0Var.e(null);
        if (xVar.f16363m == null) {
            o.o("recyclerView");
            throw null;
        }
        bi2.a aVar4 = xVar.f16368r;
        if (aVar4 != null) {
            o.g(activity, "activity");
            t2 t2Var = (t2) zVar.a(activity).a(t2.class);
            WxRecyclerView wxRecyclerView10 = xVar.f16363m;
            if (wxRecyclerView10 == null) {
                o.o("recyclerView");
                throw null;
            }
            t2Var.E3(wxRecyclerView10, aVar4);
        }
        o.g(activity, "activity");
        p pVar = (p) zVar.a(activity).e(p.class);
        if (pVar != null) {
            View viewFindViewById3 = view.findViewById(R.id.ilk);
            if (viewFindViewById3 != null) {
                viewFindViewById3.setPadding(viewFindViewById3.getPaddingLeft(), viewFindViewById3.getPaddingTop(), viewFindViewById3.getPaddingRight(), activity.getResources().getDimensionPixelOffset(R.dimen.f36473bt));
            }
            WxRecyclerView wxRecyclerView11 = xVar.f16363m;
            if (wxRecyclerView11 == null) {
                o.o("recyclerView");
                throw null;
            }
            wxRecyclerView11.f(new bi2.f(pVar));
        }
        if (viewOnCreateView != null) {
        }
        return viewOnCreateView;
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        if (this.f115178o) {
            String hashCode = String.valueOf(hashCode());
            o.g(hashCode, "hashCode");
            z0.a(z0.f434729a, hashCode, null, 2, null);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        Intent intent;
        super.onResume();
        if (this.f115178o) {
            FragmentActivity activity = getActivity();
            int intExtra = 0;
            if (activity != null && (intent = activity.getIntent()) != null) {
                intExtra = intent.getIntExtra("KEY_SHARE_TYPE", 0);
            }
            z3 z3Var = z3.f97244a;
            String strValueOf = String.valueOf(hashCode());
            String strValueOf2 = String.valueOf(getF114601s());
            String strValueOf3 = String.valueOf(getF114601s());
            g gVar = new g();
            a aVar = this.f115177n;
            gVar.s("topic_id", aVar.f211698b);
            gVar.s("topic_title", aVar.f211700d);
            gVar.s("tag_id", aVar.f211699c);
            if (intExtra > 0) {
                gVar.o("share_type", intExtra);
            }
            String string = gVar.toString();
            o.f(string, "toString(...)");
            z3Var.c(strValueOf, strValueOf2, strValueOf3, string);
        }
    }
}
