package com.tencent.mm.plugin.finder.ui.fragment;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.na;
import com.tencent.mm.plugin.finder.feed.ua;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.g60;
import com.tencent.mm.plugin.finder.viewmodel.component.hh;
import com.tencent.mm.plugin.finder.viewmodel.component.jf;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.finder.viewmodel.component.k80;
import com.tencent.mm.plugin.finder.viewmodel.component.l1;
import com.tencent.mm.plugin.finder.viewmodel.component.mw;
import com.tencent.mm.plugin.finder.viewmodel.component.u70;
import com.tencent.mm.ui.MMFragmentActivity;
import d05.z;
import fk2.f3;
import iw1.f0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import je0.c;
import kotlin.Metadata;
import kq1.a;
import lq1.v;
import mz.m;
import nz.q;
import oh5.g;
import oh5.h;
import oh5.n;
import ph5.p1;
import sk2.e;
import sk2.u;
import tl2.o;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/fragment/FinderFollowTabFragment;", "Lcom/tencent/mm/plugin/finder/ui/fragment/FinderHomeTabFragment;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderFollowTabFragment extends FinderHomeTabFragment {

    /* renamed from: t, reason: collision with root package name */
    public final g f121577t;

    public FinderFollowTabFragment() {
        super(R.string.f6c, 3);
        this.f121577t = h.a(o.f365460d);
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    /* renamed from: O */
    public Set getF116373n() {
        g gVar = this.f121577t;
        HashSet hashSetB = p1.b((Class) ((n) gVar).getValue(), l1.class, g60.class, f73.n.class, dj2.h.class, mw.class, jf.class);
        hashSetB.add(hh.class);
        if (kotlin.jvm.internal.o.b((Class) ((n) gVar).getValue(), u70.class)) {
            hashSetB.add(u.class);
            hashSetB.add(e.class);
        }
        return hashSetB;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment, com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment
    public void T() {
        super.T();
        ((a) ((v) n0.c(v.class))).Wd(this, "special_enter_source", Integer.valueOf(((by1.g) ((f0) n0.c(f0.class))).ga()));
        q qVar = (q) n0.c(q.class);
        String strValueOf = String.valueOf(getF114601s());
        ((m) qVar).getClass();
        ex1.a.f(strValueOf);
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment
    /* renamed from: W */
    public int getF114601s() {
        return kotlin.jvm.internal.o.b((Class) ((n) this.f121577t).getValue(), u70.class) ? 17 : 155;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment
    public void X() {
        if (kotlin.jvm.internal.o.b((Class) ((n) this.f121577t).getValue(), u70.class)) {
            ((u70) N(u70.class)).L3(true);
        } else {
            k80 k80Var = (k80) N(k80.class);
            ua uaVar = k80Var.f126885f;
            if (uaVar == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            RecyclerView.LayoutManager layoutManager = uaVar.getRecyclerView().getLayoutManager();
            StaggeredGridLayoutManager staggeredGridLayoutManager = layoutManager instanceof StaggeredGridLayoutManager ? (StaggeredGridLayoutManager) layoutManager : null;
            if (staggeredGridLayoutManager != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(0);
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(staggeredGridLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderTwoFlowTimelineUIC", "onActionbarClick", "(Z)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                staggeredGridLayoutManager.O(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
                ie0.a.f(staggeredGridLayoutManager, "com/tencent/mm/plugin/finder/viewmodel/component/FinderTwoFlowTimelineUIC", "onActionbarClick", "(Z)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            }
            ua uaVar2 = k80Var.f126885f;
            if (uaVar2 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            uaVar2.f101166n.postDelayed(new na(uaVar2, false), 150L);
            if (((Number) a20.f118939a.Z().p()).intValue() == 1) {
                AppCompatActivity context = k80Var.getActivity();
                kotlin.jvm.internal.o.g(context, "context");
                jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a(context).a(jz.class) : null;
                if (jzVar != null) {
                    ((f3) n0.c(f3.class)).Ba(jzVar.J3(), 5, k80Var.B3());
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onCreate(bundle);
        ((a) ((v) n0.c(v.class))).Ld(this, qq1.c.FinderFollowTabFragment);
        ((a) ((v) n0.c(v.class))).sd(this, qq1.a.Finder);
        ((a) ((v) n0.c(v.class))).Rd(this, "FinderFollowTabFragment");
        ((a) ((v) n0.c(v.class))).Qd(this, true);
        ((a) ((v) n0.c(v.class))).ae(this, 40, 24184);
        ((a) ((v) n0.c(v.class))).da(this, tl2.n.f365459a);
    }
}
