package com.tencent.mm.plugin.finder.ui.fragment;

import ah0.b0;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.gz;
import com.tencent.mm.plugin.finder.feed.or;
import com.tencent.mm.plugin.finder.feed.uy;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.cs;
import com.tencent.mm.plugin.finder.viewmodel.component.g60;
import com.tencent.mm.plugin.finder.viewmodel.component.hh;
import com.tencent.mm.plugin.finder.viewmodel.component.jf;
import com.tencent.mm.plugin.finder.viewmodel.component.l1;
import com.tencent.mm.plugin.finder.viewmodel.component.mw;
import com.tencent.mm.plugin.finder.viewmodel.component.q70;
import com.tencent.mm.plugin.finder.viewmodel.component.u70;
import com.tencent.mm.plugin.finder.viewmodel.component.xc;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import dj2.h;
import f73.n;
import iw1.f0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kq1.a;
import lq1.v;
import mz.m;
import nz.q;
import o32.g;
import ph5.p1;
import rg0.j1;
import sk2.e;
import sk2.u;
import tl2.z;
import wq4.ec2;
import wq4.xh4;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/fragment/FinderMachineTabFragment;", "Lcom/tencent/mm/plugin/finder/ui/fragment/FinderHomeTabFragment;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderMachineTabFragment extends FinderHomeTabFragment {
    public FinderMachineTabFragment() {
        super(R.string.f6h, 4);
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    /* renamed from: O */
    public Set getF116373n() {
        boolean z16 = false;
        HashSet hashSetB = p1.b(u70.class, l1.class, g60.class, n.class, h.class, mw.class, jf.class);
        hashSetB.add(hh.class);
        hashSetB.add(u.class);
        hashSetB.add(e.class);
        a20 a20Var = a20.f118939a;
        if (((Number) ((g) ((oh5.n) a20.f119124m5).getValue()).p()).intValue() == 1) {
            hashSetB.add(xc.class);
        }
        ec2 ec2Var = new ec2();
        try {
            Object objM = j1.u().d().m(y2.USERINFO_FINDER_TIMELINE_NEGATIVE_FEED_BACK_CONF_STRING_SYNC, "");
            o.e(objM, "null cannot be cast to non-null type kotlin.String");
            ec2Var.parseFrom(x8.h((String) objM));
            StringBuilder sb6 = new StringBuilder("get FinderNegativeFeedbackConfig=");
            Object obj = (xh4) ec2Var.getCustom(0);
            if (obj == null) {
                obj = "";
            }
            sb6.append(b0.g(obj));
            m2.j("MicroMsg.UIComponentFragment", sb6.toString(), null);
        } catch (Exception e16) {
            m2.n("MicroMsg.UIComponentFragment", e16, "", new Object[0]);
        }
        xh4 xh4Var = (xh4) ec2Var.getCustom(0);
        if (xh4Var != null && xh4Var.getInteger(0) == 1) {
            xh4 xh4Var2 = (xh4) ec2Var.getCustom(0);
            if ((xh4Var2 != null ? xh4Var2.getInteger(1) : 0) > 0) {
                z16 = true;
            }
        }
        if (z16) {
            hashSetB.add(cs.class);
        }
        return hashSetB;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment, com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment
    public void T() {
        super.T();
        ((a) ((v) n0.c(v.class))).Wd(this, "special_enter_source", Integer.valueOf(((by1.g) ((f0) n0.c(f0.class))).ga()));
        q qVar = (q) n0.c(q.class);
        String strValueOf = String.valueOf(20);
        ((m) qVar).getClass();
        ex1.a.f(strValueOf);
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment
    /* renamed from: W */
    public int getF114601s() {
        return 20;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment
    public void X() {
        ((u70) N(u70.class)).L3(true);
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment
    public void Z(l75.a extInfo) {
        boolean z16;
        o.g(extInfo, "extInfo");
        u70 u70Var = (u70) N(u70.class);
        or orVar = u70Var.f127987e;
        if (orVar == null) {
            o.o("viewCallback");
            throw null;
        }
        RecyclerView.LayoutManager layoutManager = ((gz) orVar).getRecyclerView().getLayoutManager();
        o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int iW = ((LinearLayoutManager) layoutManager).w();
        or orVar2 = u70Var.f127987e;
        if (orVar2 == null) {
            o.o("viewCallback");
            throw null;
        }
        RecyclerView.LayoutManager layoutManager2 = ((gz) orVar2).getRecyclerView().getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager2 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager2 : null;
        if (linearLayoutManager != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            arrayList.add(0);
            Collections.reverse(arrayList);
            z16 = false;
            ie0.a.d(linearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderTimelineUIC", "onRequest", "(Lcom/tencent/mm/view/refreshLayout/model/LoaderExtInfo;)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            linearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            ie0.a.f(linearLayoutManager, "com/tencent/mm/plugin/finder/viewmodel/component/FinderTimelineUIC", "onRequest", "(Lcom/tencent/mm/view/refreshLayout/model/LoaderExtInfo;)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        } else {
            z16 = false;
        }
        if (iW <= -1) {
            or orVar3 = u70Var.f127987e;
            if (orVar3 == null) {
                o.o("viewCallback");
                throw null;
            }
            ((gz) orVar3).getRecyclerView().post(new q70(linearLayoutManager));
        }
        or orVar4 = u70Var.f127987e;
        if (orVar4 == null) {
            o.o("viewCallback");
            throw null;
        }
        gz gzVar = (gz) orVar4;
        gzVar.g().postDelayed(new uy(gzVar, z16, true, extInfo), 150L);
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onCreate(bundle);
        ((a) ((v) n0.c(v.class))).Ld(this, qq1.c.FinderMachineTabFragment);
        ((a) ((v) n0.c(v.class))).sd(this, qq1.a.Finder);
        ((a) ((v) n0.c(v.class))).Rd(this, "FinderMachineTabFragment");
        ((a) ((v) n0.c(v.class))).Qd(this, true);
        ((a) ((v) n0.c(v.class))).ae(this, 40, 24184);
        ((a) ((v) n0.c(v.class))).da(this, z.f365478a);
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ((a) ((v) n0.c(v.class))).Wd(this, "special_enter_source", Integer.valueOf(((by1.g) ((f0) n0.c(f0.class))).ga()));
    }
}
