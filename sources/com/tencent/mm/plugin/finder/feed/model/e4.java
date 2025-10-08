package com.tencent.mm.plugin.finder.feed.model;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.plugin.finder.feed.gr;
import com.tencent.mm.ui.MMActivity;
import dl.ka;
import dz0.pa;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import java.util.concurrent.CopyOnWriteArraySet;
import qb2.xd;

/* loaded from: classes2.dex */
public final class e4 extends h42.d implements c65.b, pp2.i7 {

    /* renamed from: y */
    public static long f101954y = -1;

    /* renamed from: g */
    public final String f101955g;

    /* renamed from: h */
    public final int f101956h;

    /* renamed from: i */
    public final CopyOnWriteArraySet f101957i;

    /* renamed from: m */
    public di5.p f101958m;

    /* renamed from: n */
    public final Vector f101959n;

    /* renamed from: o */
    public final Vector f101960o;

    /* renamed from: p */
    public Activity f101961p;

    /* renamed from: q */
    public Fragment f101962q;

    /* renamed from: r */
    public com.tencent.mm.plugin.finder.feed.o9 f101963r;

    /* renamed from: s */
    public final HashMap f101964s;

    /* renamed from: t */
    public final int f101965t;

    /* renamed from: u */
    public final int f101966u;

    /* renamed from: v */
    public final int f101967v;

    /* renamed from: w */
    public final int f101968w;

    /* renamed from: x */
    public final oh5.g f101969x;

    public e4(Activity activity) throws IllegalAccessException, InstantiationException {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f101955g = "FinderLiveNoticePreLoader";
        this.f101956h = 5;
        this.f101957i = new CopyOnWriteArraySet();
        this.f101959n = new Vector();
        this.f101960o = new Vector();
        HashMap map = new HashMap();
        this.f101964s = map;
        this.f101965t = 1;
        this.f101966u = 2;
        this.f101967v = 3;
        this.f101968w = 4;
        this.f101969x = oh5.h.a(new a4(this));
        this.f101961p = activity;
        d05.b bVarA = d05.u.f207372a.a(pp2.v4.class);
        ((n) ((pp2.v4) bVarA)).f102321g = activity;
        map.put(2, (p9) bVarA);
        MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
        if (mMActivity != null) {
            ((dz0.d2) ((pa) bv4.n0.c(pa.class))).getClass();
            this.f101963r = new gr(mMActivity);
        }
    }

    @Override // c65.b
    public void keep(c65.a aVar) {
        this.f101957i.add(aVar);
    }

    @Override // h42.d
    public void n0(h42.a ev5) {
        h42.s sVar;
        int i16;
        kotlin.jvm.internal.o.g(ev5, "ev");
        if ((ev5 instanceof h42.s) && (i16 = (sVar = (h42.s) ev5).f258965d) != 9) {
            if (i16 == 1) {
                f101954y = -1L;
            }
            long j16 = f101954y;
            String str = this.f101955g;
            if (j16 != -1) {
                com.tencent.mm.sdk.platformtools.m2.s(str, "isIgnorePreloadForFeedId", null);
                return;
            }
            int i17 = sVar.f258967f;
            int i18 = this.f101956h + i17;
            com.tencent.mm.sdk.platformtools.m2.j(str, "onEventHappen :" + ev5 + " firstItemPos:" + i17 + " lastItemPos:" + i18, null);
            if (i17 > i18) {
                return;
            } else {
                ah0.v.V(new c4(this, i17, i18, ev5));
            }
        }
    }

    public void onDetach() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f101955g, "onDetach", null);
        this.f101958m = null;
        Iterator it = this.f101964s.entrySet().iterator();
        while (it.hasNext()) {
            n nVar = (n) ((p9) ((Map.Entry) it.next()).getValue());
            nVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("Finder.AdInfoPreLoader", "onDetach", null);
            nVar.f().removeCallbacksAndMessages(null);
            nVar.f102324m.clear();
            nVar.f102325n.clear();
            qp2.j jVar = nVar.f102327p;
            if (jVar != null) {
                jVar.e();
            }
            nVar.f102321g = null;
            nVar.f102322h = null;
        }
        com.tencent.mm.plugin.finder.feed.o9 o9Var = this.f101963r;
        if (o9Var != null) {
            o9Var.b();
        }
        this.f101963r = null;
        CopyOnWriteArraySet copyOnWriteArraySet = this.f101957i;
        Iterator it5 = copyOnWriteArraySet.iterator();
        while (it5.hasNext()) {
            ((c65.a) it5.next()).dead();
        }
        copyOnWriteArraySet.clear();
        this.f101959n.clear();
        t0().removeMessages(this.f101965t);
        t0().removeMessages(this.f101966u);
        t0().removeMessages(this.f101968w);
        this.f101960o.clear();
        this.f101962q = null;
        this.f101961p = null;
    }

    public void r0(int i16, long j16) {
        p9 p9Var;
        Integer numValueOf = Integer.valueOf(i16);
        HashMap map = this.f101964s;
        if (!map.containsKey(numValueOf) || (p9Var = (p9) map.get(Integer.valueOf(i16))) == null) {
            return;
        }
        n nVar = (n) p9Var;
        g gVar = nVar.f102320f;
        lf0.g gVar2 = new lf0.g();
        try {
            gVar2.o("ad_type", 8);
            b bVar = new b(j16, gVar2);
            if (gVar.b(j16)) {
                gVar.d(j16);
            }
            gVar.a(bVar);
        } catch (lf0.f e16) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.AdInfoPreLoader", e16.getMessage(), null);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Long.valueOf(j16));
        nVar.h(arrayList, arrayList2);
    }

    public q9 s0(long j16, int i16) {
        p9 p9Var;
        com.tencent.mm.plugin.finder.feed.model.internal.a aVarC;
        Integer numValueOf = Integer.valueOf(i16);
        HashMap map = this.f101964s;
        if (!map.containsKey(numValueOf) || (p9Var = (p9) map.get(Integer.valueOf(i16))) == null) {
            return null;
        }
        n nVar = (n) p9Var;
        long jLongValue = Long.valueOf(j16).longValue();
        if (i16 == 1) {
            aVarC = nVar.f102319e.c(jLongValue);
        } else {
            if (i16 != 2) {
                return null;
            }
            aVarC = nVar.f102320f.c(jLongValue);
        }
        return aVarC;
    }

    public final com.tencent.mm.sdk.platformtools.q3 t0() {
        return (com.tencent.mm.sdk.platformtools.q3) this.f101969x.getValue();
    }

    public void u0(String finderUsername) {
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        com.tencent.mm.sdk.platformtools.m2.j(this.f101955g, "notifyLiveEnd: finderUsername=".concat(finderUsername), null);
        xd xdVarF = j1.f102216a.f(finderUsername);
        if (xdVarF != null) {
            xdVarF.f335145c = true;
            y0(ph5.b0.c(finderUsername));
        }
    }

    public void v0(String userName) {
        kotlin.jvm.internal.o.g(userName, "userName");
        com.tencent.mm.sdk.platformtools.q3 q3VarT0 = t0();
        int i16 = this.f101967v;
        q3VarT0.removeMessages(i16);
        t0().sendMessage(t0().obtainMessage(i16, userName));
    }

    public void x0(di5.p pVar, RecyclerView recyclerView) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f101955g, "onAttach", null);
        this.f101958m = pVar;
        for (Map.Entry entry : this.f101964s.entrySet()) {
            p9 p9Var = (p9) entry.getValue();
            int iIntValue = ((Number) entry.getKey()).intValue();
            n nVar = (n) p9Var;
            nVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("Finder.AdInfoPreLoader", "onAttach", null);
            nVar.f102326o = iIntValue;
        }
        com.tencent.mm.plugin.finder.feed.o9 o9Var = this.f101963r;
        if (o9Var != null) {
            ((gr) o9Var).f102776g = recyclerView;
        }
    }

    public final void y0(List nameList) {
        FeedUpdateEvent feedUpdateEvent = new FeedUpdateEvent();
        kotlin.jvm.internal.o.g(nameList, "nameList");
        StringBuilder sb6 = new StringBuilder("");
        Iterator it = nameList.iterator();
        while (it.hasNext()) {
            sb6.append((String) it.next());
            sb6.append(",");
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strW = wk5.n0.W(string, ",");
        ka kaVar = feedUpdateEvent.f51600g;
        kaVar.f213395g = strW;
        kaVar.f213390b = 11;
        feedUpdateEvent.e();
    }

    public e4(Fragment fragment) throws IllegalAccessException, InstantiationException {
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f101955g = "FinderLiveNoticePreLoader";
        this.f101956h = 5;
        this.f101957i = new CopyOnWriteArraySet();
        this.f101959n = new Vector();
        this.f101960o = new Vector();
        HashMap map = new HashMap();
        this.f101964s = map;
        this.f101965t = 1;
        this.f101966u = 2;
        this.f101967v = 3;
        this.f101968w = 4;
        this.f101969x = oh5.h.a(new a4(this));
        this.f101962q = fragment;
        d05.b bVarA = d05.u.f207372a.a(pp2.v4.class);
        ((n) ((pp2.v4) bVarA)).f102322h = fragment;
        map.put(2, (p9) bVarA);
        FragmentActivity activity = fragment.getActivity();
        MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
        if (mMActivity != null) {
            ((dz0.d2) ((pa) bv4.n0.c(pa.class))).getClass();
            this.f101963r = new gr(mMActivity);
        }
    }
}
