package com.tencent.mm.plugin.finder.feed.model;

import android.app.Activity;
import android.content.Context;
import android.os.Message;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import dl.ka;
import dz0.qa;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import wq4.ad2;
import wq4.al2;

/* loaded from: classes2.dex */
public final class n implements p9, pp2.v4 {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f102318d;

    /* renamed from: e, reason: collision with root package name */
    public final g f102319e;

    /* renamed from: f, reason: collision with root package name */
    public final g f102320f;

    /* renamed from: g, reason: collision with root package name */
    public Activity f102321g;

    /* renamed from: h, reason: collision with root package name */
    public Fragment f102322h;

    /* renamed from: i, reason: collision with root package name */
    public final String f102323i;

    /* renamed from: m, reason: collision with root package name */
    public final List f102324m;

    /* renamed from: n, reason: collision with root package name */
    public final Set f102325n;

    /* renamed from: o, reason: collision with root package name */
    public int f102326o;

    /* renamed from: p, reason: collision with root package name */
    public qp2.j f102327p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f102328q;

    public n() {
        this.f102318d = oh5.h.a(k.f102232d);
        g gVar = s.f102443a;
        this.f102319e = s.f102443a;
        this.f102320f = s.f102444b;
        this.f102323i = "";
        this.f102324m = Collections.synchronizedList(new ArrayList());
        this.f102325n = Collections.synchronizedSet(new HashSet());
        this.f102328q = oh5.h.a(new j(this));
    }

    public static final void a(n nVar, Message message) {
        nVar.getClass();
        Object obj = message.obj;
        List list = obj instanceof List ? (List) obj : null;
        if (list == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.AdInfoPreLoader", "type error: not list", null);
            return;
        }
        synchronized (nVar) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.AdInfoPreLoader", "batchLoad request ids size = " + list.size(), null);
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (true) {
                boolean z16 = true;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                oh5.l lVar = (oh5.l) next;
                boolean zContains = nVar.f102325n.contains(Long.valueOf(((Number) lVar.f319907d).longValue()));
                boolean zContains2 = nVar.f102324m.contains(lVar.f319907d);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.AdInfoPreLoader", "id: " + ah0.v.t(((Number) lVar.f319907d).longValue()) + " isInCache " + zContains + " isInLoading:" + zContains2, null);
                if (zContains2 || zContains) {
                    z16 = false;
                }
                if (z16) {
                    arrayList.add(next);
                }
            }
            LinkedList linkedList = new LinkedList(arrayList);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.AdInfoPreLoader", "filteredIds size = " + linkedList.size(), null);
            if (!linkedList.isEmpty()) {
                List list2 = nVar.f102324m;
                ArrayList arrayList2 = new ArrayList(ph5.d0.q(linkedList, 10));
                Iterator it5 = linkedList.iterator();
                while (it5.hasNext()) {
                    arrayList2.add(Long.valueOf(((Number) ((oh5.l) it5.next()).f319907d).longValue()));
                }
                list2.addAll(arrayList2);
                Context activity = nVar.f102321g;
                if (activity == null) {
                    Fragment fragment = nVar.f102322h;
                    activity = fragment != null ? fragment.getActivity() : null;
                }
                MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
                Context activity2 = nVar.f102321g;
                if (activity2 == null) {
                    Fragment fragment2 = nVar.f102322h;
                    activity2 = fragment2 != null ? fragment2.getActivity() : null;
                }
                if (mMActivity != null && !mMActivity.isFinishing()) {
                    qa qaVar = (qa) bv4.n0.c(qa.class);
                    int i16 = nVar.f102326o;
                    int i17 = i16 != 1 ? i16 != 2 ? -1 : 4 : 2;
                    int iE = nVar.e();
                    String finderUserName = np2.c.e(mMActivity);
                    String strG = nVar.g();
                    if (strG == null) {
                        strG = "";
                    }
                    al2 al2VarAa = activity2 != null ? ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).aa(activity2) : null;
                    ((f12.a1) qaVar).getClass();
                    kotlin.jvm.internal.o.g(finderUserName, "finderUserName");
                    g32.q qVar = new g32.q(linkedList, i17, iE, finderUserName, strG, al2VarAa);
                    qVar.j().i(new h(nVar)).m(mMActivity);
                    nVar.f102327p = qVar;
                }
            }
        }
    }

    public static final void b(n nVar, ArrayList arrayList, int i16) {
        nVar.getClass();
        if (arrayList != null) {
            if (!(!arrayList.isEmpty())) {
                arrayList = null;
            }
            if (arrayList != null) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.AdInfoPreLoader", "type: " + i16 + ", publishEvent size:" + arrayList.size(), null);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    long jLongValue = ((Number) it.next()).longValue();
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.AdInfoPreLoader", "type: " + i16 + " publishEvent id :" + jLongValue, null);
                    FeedUpdateEvent feedUpdateEvent = new FeedUpdateEvent();
                    ka kaVar = feedUpdateEvent.f51600g;
                    kaVar.f213389a = jLongValue;
                    kaVar.f213390b = i16;
                    feedUpdateEvent.e();
                }
            }
        }
    }

    public final void c(ad2 ad2Var, ArrayList arrayList) {
        a aVar;
        LinkedList<String> list = ad2Var.getList(2);
        if (list != null) {
            aVar = null;
            for (String str : list) {
                if (kotlin.jvm.internal.o.b("{}", str)) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.AdInfoPreLoader", "mutual info is empty return", null);
                    return;
                }
                lf0.g gVar = new lf0.g(str);
                if (!kotlin.jvm.internal.o.b("3021461725186497", gVar.opt("ad_posid"))) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.AdInfoPreLoader", "not h5 type pos id", null);
                }
                aVar = new a(ad2Var.getLong(0), gVar);
            }
        } else {
            aVar = null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AdInfoPreLoader", "save mutual cache and notify adCache:" + aVar, null);
        if (aVar != null) {
            long j16 = ad2Var.getLong(0);
            g gVar2 = this.f102319e;
            if (gVar2.b(j16)) {
                gVar2.d(j16);
            }
            gVar2.a(aVar);
            arrayList.add(Long.valueOf(j16));
        }
    }

    public final void d(ad2 ad2Var, ArrayList arrayList) {
        b bVar;
        LinkedList<String> list = ad2Var.getList(3);
        if (list != null) {
            bVar = null;
            for (String str : list) {
                if (kotlin.jvm.internal.o.b("{}", str)) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.AdInfoPreLoader", "sns info is empty return", null);
                    return;
                }
                bVar = new b(ad2Var.getLong(0), new lf0.g(str));
            }
        } else {
            bVar = null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AdInfoPreLoader", "save sns cache and notify " + bVar, null);
        if (bVar != null) {
            long j16 = ad2Var.getLong(0);
            g gVar = this.f102320f;
            if (gVar.b(j16)) {
                gVar.d(j16);
            }
            gVar.a(bVar);
            arrayList.add(Long.valueOf(j16));
        }
    }

    public final int e() {
        Context activity = this.f102321g;
        if (activity == null) {
            Fragment fragment = this.f102322h;
            activity = (fragment == null || fragment == null) ? null : fragment.getActivity();
        }
        int integer = 0;
        if (activity != null) {
            jz jzVar = activity instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) activity).a(jz.class) : null;
            if (jzVar != null) {
                integer = jzVar.J3().getInteger(5);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AdInfoPreLoader", "commentScene: " + integer, null);
        return integer;
    }

    public final com.tencent.mm.sdk.platformtools.q3 f() {
        return (com.tencent.mm.sdk.platformtools.q3) this.f102328q.getValue();
    }

    public final String g() {
        Activity activity = this.f102321g;
        String str = "";
        if (activity != null) {
            try {
                jz jzVar = activity instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) activity).a(jz.class) : null;
                String str2 = jzVar != null ? jzVar.f126848w : null;
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                    lf0.g gVarB = new lf0.g(str2).b("sns_ad");
                    String strOptString = gVarB != null ? gVarB.optString("uxinfo") : null;
                    if (strOptString != null) {
                        str = strOptString;
                    }
                }
            } catch (lf0.f e16) {
                com.tencent.mm.sdk.platformtools.m2.n("Finder.AdInfoPreLoader", e16, "parse json error", new Object[0]);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AdInfoPreLoader", "getUxInfo: ".concat(str), null);
        return !com.tencent.mm.sdk.platformtools.x8.K0(str) ? str : this.f102323i;
    }

    public final void h(ArrayList arrayList, ArrayList arrayList2) {
        f().removeMessages(1001);
        f().sendMessage(f().obtainMessage(1001, new oh5.l(arrayList, arrayList2)));
    }

    public n(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f102318d = oh5.h.a(k.f102232d);
        g gVar = s.f102443a;
        this.f102319e = s.f102443a;
        this.f102320f = s.f102444b;
        this.f102323i = "";
        this.f102324m = Collections.synchronizedList(new ArrayList());
        this.f102325n = Collections.synchronizedSet(new HashSet());
        this.f102328q = oh5.h.a(new j(this));
        this.f102321g = activity;
    }

    public n(Fragment fragment) {
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f102318d = oh5.h.a(k.f102232d);
        g gVar = s.f102443a;
        this.f102319e = s.f102443a;
        this.f102320f = s.f102444b;
        this.f102323i = "";
        this.f102324m = Collections.synchronizedList(new ArrayList());
        this.f102325n = Collections.synchronizedSet(new HashSet());
        this.f102328q = oh5.h.a(new j(this));
        this.f102322h = fragment;
    }
}
