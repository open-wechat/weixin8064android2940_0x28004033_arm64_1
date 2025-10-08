package com.tencent.mm.plugin.finder.ui.fav;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.c2;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.b3;
import com.tencent.mm.plugin.fav.ui.x2;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.gu;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.finder.viewmodel.component.pd;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import org.json.JSONException;
import ph5.p0;
import sf2.j5;
import vz1.o3;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/fav/FinderGlobalFavFeedFragment;", "Lcom/tencent/mm/plugin/finder/ui/fragment/FinderHomeTabFragment;", "Lq00/g;", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public class FinderGlobalFavFeedFragment extends FinderHomeTabFragment implements q00.g {

    /* renamed from: t */
    public final String f121452t;

    /* renamed from: u */
    public a f121453u;

    /* renamed from: v */
    public u f121454v;

    /* renamed from: w */
    public q00.h f121455w;

    public FinderGlobalFavFeedFragment(String source) {
        kotlin.jvm.internal.o.g(source, "source");
        this.f121452t = "Finder.GlobalFavFeedFragment_".concat(source);
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    /* renamed from: O */
    public Set getF116373n() {
        return ph5.z.y0(new Class[]{jz.class, gu.class});
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment
    /* renamed from: W */
    public int getF114601s() {
        return this.f121455w != null ? 188 : 164;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment
    public void b0() throws JSONException {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Intent intent = new Intent();
            fz.e(jz.f126821y1, activity, intent, 0L, null, 0, 0, false, 0, 252, null);
            ((com.tencent.mm.plugin.finder.assist.j0) n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Fd(activity, intent, 7, p0.f327427d);
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment
    public int c0() {
        return 3;
    }

    public void d0(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        u uVar = this.f121454v;
        if (uVar == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        if (i16 == 1 && i17 == -1) {
            int intExtra = intent != null ? intent.getIntExtra("DATA_SIZE", 0) : 0;
            a aVar = uVar.f121523c;
            g gVar = aVar instanceof g ? (g) aVar : null;
            if (gVar == null) {
                return;
            }
            ArrayList arrayList = gVar.f121469d;
            if (intExtra > arrayList.size()) {
                m2.j("FinderGlobalFavViewCallback", "onActivityResult detailSize: " + intExtra + ", listSize:" + arrayList.size(), null);
                int size = intExtra - arrayList.size();
                o3 o3Var = (o3) n0.c(o3.class);
                int iH = ph5.c0.h(arrayList);
                ((x2) o3Var).getClass();
                oh5.l lVarC = b3.f94946c.a().c(iH, size);
                gVar.t((List) lVarC.f319908e, false, ((Boolean) lVarC.f319907d).booleanValue());
            }
        }
    }

    public void e0(int i16) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            d05.z zVar = d05.z.f207384a;
            if (!(activity instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((pd) zVar.a((AppCompatActivity) activity).a(pd.class)).f127382d = true;
            u uVar = this.f121454v;
            if (uVar == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            j5 j5Var = (j5) ph5.n0.Y(uVar.f121523c.c(), i16);
            if (j5Var != null) {
                Activity context = uVar.f121521a;
                kotlin.jvm.internal.o.g(context, "context");
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                pd pdVar = (pd) zVar.a((AppCompatActivity) context).a(pd.class);
                pdVar.f127383e.put(Long.valueOf(j5Var.getItemId()), Boolean.TRUE);
                c2 adapter = uVar.d().getAdapter();
                if (adapter != null) {
                    adapter.notifyDataSetChanged();
                }
            }
        }
    }

    public void f0() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            d05.z zVar = d05.z.f207384a;
            if (!(activity instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((pd) zVar.a((AppCompatActivity) activity).a(pd.class)).f127382d = false;
            u uVar = this.f121454v;
            if (uVar == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            Activity context = uVar.f121521a;
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar2 = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((pd) zVar2.a((AppCompatActivity) context).a(pd.class)).f127383e.clear();
            c2 adapter = uVar.d().getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public int getLayoutId() {
        return R.layout.ak1;
    }

    public a h0() {
        q00.h hVar = this.f121455w;
        return hVar != null ? new g(hVar) : new o();
    }

    public u j0(View view, a presenter) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(presenter, "presenter");
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        kotlin.jvm.internal.o.f(fragmentActivityRequireActivity, "requireActivity(...)");
        return new u(fragmentActivityRequireActivity, this, presenter, view);
    }

    public void k0(List positionList) {
        kotlin.jvm.internal.o.g(positionList, "positionList");
        u uVar = this.f121454v;
        if (uVar != null) {
            uVar.i(positionList);
        } else {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        a aVar = this.f121453u;
        if (aVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        aVar.onDetach();
        this.f121455w = null;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onPause() throws JSONException {
        super.onPause();
        if (this.f121455w != null) {
            ((gu) d05.z.f207384a.b(this).a(gu.class)).E3(true);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() throws JSONException {
        super.onResume();
        if (this.f121455w != null) {
            ((gu) d05.z.f207384a.b(this).a(gu.class)).E3(false);
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.o.g(view, "view");
        m2.j(this.f121452t, "onViewCreated action=" + this.f121455w, null);
        super.onViewCreated(view, bundle);
        a aVarH0 = h0();
        this.f121453u = aVarH0;
        if (aVarH0 == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        u uVarJ0 = j0(view, aVarH0);
        this.f121454v = uVarJ0;
        a aVar = this.f121453u;
        if (aVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        if (uVarJ0 != null) {
            aVar.i(uVarJ0);
        } else {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
    }
}
