package com.tencent.mm.plugin.finder.ui.fragment;

import android.os.Bundle;
import bv4.n0;
import by1.g;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.eh;
import com.tencent.mm.plugin.finder.viewmodel.component.g60;
import com.tencent.mm.plugin.finder.viewmodel.component.hh;
import com.tencent.mm.plugin.finder.viewmodel.component.jf;
import com.tencent.mm.plugin.finder.viewmodel.component.l1;
import com.tencent.mm.plugin.finder.viewmodel.component.mw;
import com.tencent.mm.plugin.finder.viewmodel.component.u70;
import dj2.h;
import f73.n;
import iw1.f0;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import kq1.a;
import lq1.v;
import mz.m;
import nz.q;
import ph5.p1;
import qq1.c;
import sk2.e;
import sk2.u;
import tl2.p;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/fragment/FinderFriendTabFragment;", "Lcom/tencent/mm/plugin/finder/ui/fragment/FinderHomeTabFragment;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderFriendTabFragment extends FinderHomeTabFragment {
    public FinderFriendTabFragment() {
        super(R.string.f6e, 1);
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public Set O() {
        HashSet hashSetB = p1.b(u70.class, l1.class, g60.class, n.class, h.class, mw.class, jf.class);
        hashSetB.add(hh.class);
        hashSetB.add(eh.class);
        hashSetB.add(u.class);
        hashSetB.add(e.class);
        return hashSetB;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment, com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment
    public void T() {
        super.T();
        ((a) ((v) n0.c(v.class))).Wd(this, "special_enter_source", Integer.valueOf(((g) ((f0) n0.c(f0.class))).ga()));
        q qVar = (q) n0.c(q.class);
        String strValueOf = String.valueOf(18);
        ((m) qVar).getClass();
        ex1.a.f(strValueOf);
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment
    /* renamed from: W */
    public int getF114601s() {
        return 18;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment
    public void X() {
        ((u70) N(u70.class)).L3(true);
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onCreate(bundle);
        ((a) ((v) n0.c(v.class))).Ld(this, c.FinderFriendTabFragment);
        ((a) ((v) n0.c(v.class))).sd(this, qq1.a.Finder);
        ((a) ((v) n0.c(v.class))).Rd(this, "FinderFriendTabFragment");
        ((a) ((v) n0.c(v.class))).Qd(this, true);
        ((a) ((v) n0.c(v.class))).ae(this, 40, 24184);
        ((a) ((v) n0.c(v.class))).da(this, p.f365461a);
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ((a) ((v) n0.c(v.class))).Wd(this, "special_enter_source", Integer.valueOf(((g) ((f0) n0.c(f0.class))).ga()));
    }
}
