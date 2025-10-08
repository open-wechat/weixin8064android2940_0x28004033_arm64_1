package ux1;

import android.app.Activity;
import android.util.Pair;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponentActivity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public final class y {

    /* renamed from: a */
    public static final y f376797a = new y();

    /* renamed from: b */
    public static final HashMap f376798b;

    /* renamed from: c */
    public static final ie0.d f376799c;

    /* renamed from: d */
    public static final List f376800d;

    /* renamed from: e */
    public static final b0 f376801e;

    /* renamed from: f */
    public static final h f376802f;

    /* renamed from: g */
    public static final e0 f376803g;

    /* renamed from: h */
    public static final sx1.j f376804h;

    /* renamed from: i */
    public static final px1.g f376805i;

    /* renamed from: j */
    public static final wx1.g f376806j;

    /* renamed from: k */
    public static final f f376807k;

    /* renamed from: l */
    public static final g0 f376808l;

    static {
        HashMap map = new HashMap();
        f376798b = map;
        f376800d = new ArrayList();
        ArrayList arrayList = new ArrayList();
        arrayList.add(Pair.create("onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V"));
        arrayList.add(Pair.create("onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V"));
        map.put("androidx/recyclerview/widget/RecyclerView$OnScrollListener", arrayList);
        f376799c = new x();
        f376801e = new b0();
        f376802f = new h();
        f376803g = new e0();
        f376804h = new sx1.j();
        f376805i = new px1.g();
        f376806j = new wx1.g();
        f376807k = new f();
        f376808l = new g0();
    }

    public static final Fragment a() {
        WeakReference weakReference;
        h hVar = f376802f;
        sx1.f fVar = hVar.f376734e;
        Fragment fragment = (fVar == null || (weakReference = fVar.f359478a) == null) ? null : (Fragment) weakReference.get();
        if (fragment != null) {
            return fragment;
        }
        WeakReference weakReference2 = hVar.f376735f;
        return hVar.b(weakReference2 != null ? (UIComponentActivity) weakReference2.get() : null, -1);
    }

    public static final void b(Activity activity, long j16) {
        String strH;
        String strH2;
        wx1.g gVar = f376806j;
        gVar.getClass();
        if (com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.f94238a.j()) {
            if (activity == null) {
                return;
            }
            String name = activity.getClass().getName();
            if (o.I.contains(name) && (strH2 = fx1.b.h(name)) != null) {
                int iHashCode = activity.hashCode();
                String stringExtra = activity.getIntent().getStringExtra("key_enter_source_info");
                if (stringExtra == null) {
                    stringExtra = "";
                }
                gVar.f417875c = null;
                String str = stringExtra;
                gVar.d(strH2, iHashCode, j16, str);
                gVar.e(strH2, iHashCode, j16, str);
                if (wx1.e.b(strH2)) {
                    gVar.f417876d = false;
                    return;
                }
                return;
            }
            return;
        }
        if (activity == null) {
            return;
        }
        String name2 = activity.getClass().getName();
        if (o.I.contains(name2) && (strH = fx1.b.h(name2)) != null) {
            int iHashCode2 = activity.hashCode();
            String stringExtra2 = activity.getIntent().getStringExtra("key_enter_source_info");
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            gVar.f417875c = null;
            String str2 = stringExtra2;
            gVar.d(strH, iHashCode2, j16, str2);
            gVar.e(strH, iHashCode2, j16, str2);
            if (kotlin.jvm.internal.o.b("com.tencent.mm.plugin.finder.ui.FinderShareFeedAffinityUI", strH) || kotlin.jvm.internal.o.b("FinderShareFeedAffinityUI", strH)) {
                gVar.f417876d = false;
            }
        }
    }

    public static final void g(String str) {
        h hVar = f376802f;
        hVar.f376730a = str;
        if (kotlin.jvm.internal.o.b("com.tencent.mm.plugin.finder.ui.FinderHomeUI", str) || kotlin.jvm.internal.o.b("com.tencent.mm.plugin.finder.ui.FinderHomeAffinityUI", str) || kotlin.jvm.internal.o.b("com.tencent.mm.plugin.finder.ui.FinderConversationUI", str)) {
            m2.j("HABBYGE-MALI.FinderFragmentCallback", "monitor...", null);
            hVar.f376738i = -1;
            hVar.f376732c = true;
            hVar.f376733d = false;
            synchronized (hVar.f376740k) {
                if (!hVar.f376739j) {
                    hVar.f376739j = true;
                    he0.a.h().m(hVar.f376741l, hVar.f376742m);
                }
            }
        }
    }

    public static final void h(Activity activity, Fragment fragment, long j16, int i16) {
        sx1.j jVar = f376804h;
        jVar.getClass();
        String name = fragment == null ? activity != null ? activity.getClass().getName() : null : fragment.getClass().getName();
        if (o.f376757J.contains(name)) {
            m2.j("HABBYGE-MALI.WaterfallsFlowMonitor", "monitor: poageName=" + name, null);
            y yVar = f376797a;
            sx1.i listener = jVar.f359488b;
            synchronized (yVar) {
                kotlin.jvm.internal.o.g(listener, "listener");
                List list = f376800d;
                if (!((ArrayList) list).contains(listener)) {
                    ((ArrayList) list).add(listener);
                }
            }
            wx1.n nVar = new wx1.n(activity, fragment);
            jVar.f359487a = nVar;
            if (fragment == null) {
                String name2 = activity != null ? activity.getClass().getName() : null;
                if (!kotlin.jvm.internal.o.b(name2, o.E)) {
                    m2.j("HABBYGE-MALI.WaterfallsFlowStatistics", "startCompute, ACTION: Back to activity !!", null);
                    nVar.g(activity, j16);
                } else if (kotlin.jvm.internal.o.b(name2, o.G)) {
                    m2.j("HABBYGE-MALI.WaterfallsFlowStatistics", "startCompute, ACTION: 7Event !!", null);
                    nVar.g(activity, j16);
                } else {
                    m2.j("HABBYGE-MALI.WaterfallsFlowStatistics", "startCompute, ACTION: startActivity !!", null);
                }
                o.F = null;
                o.E = null;
            } else if (i16 == 0 || i16 == 2) {
                nVar.g(fragment, j16);
            } else {
                m2.n("HABBYGE-MALI.WaterfallsFlowStatistics", new NullPointerException("startCompute, fragment, miss !!"), "", new Object[0]);
            }
            wx1.c listener2 = nVar.f417946n.f417869e;
            kotlin.jvm.internal.o.g(listener2, "listener");
            synchronized (f376807k) {
                List list2 = f.f376716k;
                if (!((ArrayList) list2).contains(listener2)) {
                    ((ArrayList) list2).add(listener2);
                }
            }
        }
    }

    public static final void i(String str) {
        h hVar = f376802f;
        hVar.f376731b = str;
        if (kotlin.jvm.internal.o.b("com.tencent.mm.plugin.finder.ui.FinderHomeUI", str) || kotlin.jvm.internal.o.b("com.tencent.mm.plugin.finder.ui.FinderHomeAffinityUI", str) || kotlin.jvm.internal.o.b("com.tencent.mm.plugin.finder.ui.FinderConversationUI", str)) {
            m2.j("HABBYGE-MALI.FinderFragmentCallback", "unmonitor...", null);
            hVar.f376732c = false;
            hVar.f376733d = true;
            synchronized (hVar.f376740k) {
                he0.a.h().q(hVar.f376741l, hVar.f376742m);
                hVar.f376739j = false;
            }
        }
    }

    public static final void j(String str) {
        RecyclerView recyclerView;
        b0 b0Var = f376801e;
        b0Var.getClass();
        if ((kotlin.jvm.internal.o.b("com.tencent.mm.plugin.finder.ui.FinderTimelineMachineUI", str) || kotlin.jvm.internal.o.b("com.tencent.mm.plugin.finder.search.FinderMixSearchUI", str) || kotlin.jvm.internal.o.b("com.tencent.mm.plugin.finder.feed.ui.FinderFavFeedUI", str)) ? false : true) {
            return;
        }
        m2.j("HABBYGE-MALI.RecyclerItemDecorationCallback", "unmonitor", null);
        WeakReference weakReference = b0Var.f376698a;
        if (weakReference != null && (recyclerView = (RecyclerView) weakReference.get()) != null) {
            recyclerView.U0(b0Var.f376701d);
        }
        WeakReference weakReference2 = b0Var.f376698a;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        b0Var.f376698a = null;
        he0.a.h().q(b0Var.f376699b, b0Var.f376700c);
    }

    public static final void k(String str) {
        boolean zB = kotlin.jvm.internal.o.b("com.tencent.mm.plugin.finder.ui.FinderHomeUI", str);
        f fVar = f376807k;
        if (zB || kotlin.jvm.internal.o.b("com.tencent.mm.plugin.finder.ui.FinderHomeAffinityUI", str) || kotlin.jvm.internal.o.b("com.tencent.mm.plugin.finder.ui.FinderConversationUI", str)) {
            fVar.c();
            return;
        }
        String strC = com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.f94238a.c();
        if (strC != null) {
            switch (strC.hashCode()) {
                case 48626:
                    if (!strC.equals("101")) {
                        return;
                    }
                    break;
                case 48627:
                    if (!strC.equals("102")) {
                        return;
                    }
                    break;
                case 48690:
                    if (!strC.equals("123")) {
                        return;
                    }
                    break;
                case 56601:
                    if (!strC.equals("999")) {
                        return;
                    }
                    break;
                default:
                    return;
            }
            if (kotlin.jvm.internal.o.b("com.tencent.mm.plugin.finder.feed.ui.FinderTopicFeedUI", str) || kotlin.jvm.internal.o.b("com.tencent.mm.plugin.finder.feed.ui.FinderProfileUI", str) || kotlin.jvm.internal.o.b("com.tencent.mm.plugin.finder.feed.ui.FinderNewUIB", str)) {
                fVar.c();
            }
        }
    }

    public static final void l(Activity activity, Fragment fragment, long j16, int i16) {
        sx1.j jVar = f376804h;
        jVar.getClass();
        String name = fragment == null ? activity != null ? activity.getClass().getName() : null : fragment.getClass().getName();
        i iVar = o.f376758a;
        if (o.f376757J.contains(name)) {
            m2.j("HABBYGE-MALI.WaterfallsFlowMonitor", "unmonitor: poageName=" + name, null);
            y yVar = f376797a;
            sx1.i listener = jVar.f359488b;
            synchronized (yVar) {
                kotlin.jvm.internal.o.g(listener, "listener");
                ((ArrayList) f376800d).remove(listener);
            }
            wx1.n nVar = jVar.f359487a;
            if (nVar != null) {
                boolean z16 = true;
                if (fragment == null) {
                    String name2 = activity != null ? activity.getClass().getName() : null;
                    if (kotlin.jvm.internal.o.b(name2, o.F)) {
                        nVar.f417938f = 1;
                    } else {
                        if (kotlin.jvm.internal.o.b(name2, o.E) || o.E == null) {
                            nVar.f417938f = 2;
                        } else {
                            nVar.f417938f = 1;
                        }
                        z16 = false;
                    }
                    nVar.h(activity, j16);
                    if (z16) {
                        m2.j("HABBYGE-MALI.HellFinderConfig", "resetFeedIdCache...", null);
                        ((ArrayList) o.f376782y).clear();
                        ((ArrayList) o.f376783z).clear();
                        ((ArrayList) o.A).clear();
                    }
                } else if (i16 == 1) {
                    nVar.f417938f = 1;
                    nVar.h(fragment, j16);
                } else if (i16 != 3) {
                    m2.n("HABBYGE-MALI.WaterfallsFlowStatistics", new NullPointerException("startCompute, fragment, miss !!"), "", new Object[0]);
                } else {
                    nVar.f417938f = 2;
                    nVar.h(fragment, j16);
                }
                wx1.c listener2 = nVar.f417946n.f417869e;
                kotlin.jvm.internal.o.g(listener2, "listener");
                synchronized (f376807k) {
                    ((ArrayList) f.f376716k).remove(listener2);
                }
            }
            jVar.f359487a = null;
        }
    }

    public final synchronized void c(String str, c0 c0Var) {
        Iterator it = ((ArrayList) f376800d).iterator();
        while (it.hasNext()) {
            ((s) it.next()).a(str, c0Var);
        }
    }

    public final synchronized void d(String str, c0 c0Var) {
        Iterator it = ((ArrayList) f376800d).iterator();
        while (it.hasNext()) {
            ((s) it.next()).b(str, c0Var);
        }
    }

    public final synchronized void e(RecyclerView recyclerView, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        Iterator it = ((ArrayList) f376800d).iterator();
        while (it.hasNext()) {
            ((s) it.next()).f(recyclerView, i16);
        }
    }

    public final synchronized void f(RecyclerView recyclerView, int i16, int i17) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        Iterator it = ((ArrayList) f376800d).iterator();
        while (it.hasNext()) {
            ((s) it.next()).e(recyclerView, i16, i17);
        }
    }
}
