package com.tencent.mm.plugin.appbrand.ui.recents;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.luggage.sdk.processes.LuggageServiceType;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.StartNearbyFromLauncherRecentsListEvent;
import com.tencent.mm.autogen.mmdata.rpt.WAMainFrameEnterHistoryListExposeStruct;
import com.tencent.mm.plugin.appbrand.AppBrandRuntimeSuspendingMainProcessTriggerCheckEvent;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appusage.AppBrandRecentTaskInfo;
import com.tencent.mm.plugin.appbrand.appusage.f3;
import com.tencent.mm.plugin.appbrand.appusage.w2;
import com.tencent.mm.plugin.appbrand.appusage.x2;
import com.tencent.mm.plugin.appbrand.appusage.x5;
import com.tencent.mm.plugin.appbrand.service.r5;
import com.tencent.mm.plugin.appbrand.ui.AppBrandLauncherBlankPage;
import com.tencent.mm.plugin.appbrand.ui.AppBrandLauncherUI;
import com.tencent.mm.plugin.appbrand.ui.k5;
import com.tencent.mm.plugin.appbrand.ui.l5;
import com.tencent.mm.plugin.appbrand.ui.n5;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.LoadMoreRecyclerView;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.wcdb.core.Database;
import gl.d4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes8.dex */
public final class AppBrandLauncherRecentsList extends AppBrandLauncherUI.Fragment {

    /* renamed from: y0 */
    public static final /* synthetic */ int f84769y0 = 0;
    public final q3 A;
    public final r0 B;
    public final c2 C;
    public v0 D;
    public View E;
    public View F;
    public c G;
    public f1 H;
    public final a2 I;

    /* renamed from: J */
    public int f84770J;
    public int K;
    public boolean L;
    public boolean M;
    public String N;
    public boolean P;
    public int Q;
    public final Object R;
    public final androidx.recyclerview.widget.o1 S;
    public final s0 T;
    public final ht4.o0 U;
    public final ht4.o0 V;
    public final ht4.o0 W;
    public final ht4.o0 X;
    public final u0 Y;
    public boolean Z;

    /* renamed from: h */
    public final int f84771h;

    /* renamed from: i */
    public final boolean f84772i;

    /* renamed from: m */
    public final boolean f84773m;

    /* renamed from: n */
    public final boolean f84774n;

    /* renamed from: o */
    public final m1 f84775o;

    /* renamed from: p */
    public final com.tencent.mm.plugin.appbrand.appusage.c1 f84776p;

    /* renamed from: p0 */
    public int f84777p0;

    /* renamed from: q */
    public final Bundle f84778q;

    /* renamed from: r */
    public final AtomicLong f84779r;

    /* renamed from: s */
    public final AtomicLong f84780s;

    /* renamed from: t */
    public final AtomicBoolean f84781t;

    /* renamed from: u */
    public final AtomicLong f84782u;

    /* renamed from: v */
    public final AtomicBoolean f84783v;

    /* renamed from: w */
    public LoadMoreRecyclerView f84784w;

    /* renamed from: x */
    public LinearLayoutManager f84785x;

    /* renamed from: x0 */
    public Dialog f84786x0;

    /* renamed from: y */
    public e2 f84787y;

    /* renamed from: z */
    public final o1 f84788z;

    public AppBrandLauncherRecentsList() {
        this(true);
    }

    public static void U(AppBrandLauncherRecentsList appBrandLauncherRecentsList, boolean z16, long j16, boolean z17) {
        ArrayList arrayList;
        long j17;
        long j18;
        FragmentActivity activity;
        FragmentActivity activity2;
        if (appBrandLauncherRecentsList.f84783v.get() || (activity2 = appBrandLauncherRecentsList.getActivity()) == null || activity2.isFinishing()) {
            return;
        }
        o1 o1VarClone = appBrandLauncherRecentsList.f84788z.clone();
        if (!x8.L0(o1VarClone) || z16) {
            synchronized (o1VarClone) {
                arrayList = o1VarClone.f84906e;
            }
            if (x8.L0(arrayList)) {
                j17 = 0;
                j18 = Database.DictDefaultMatchValue;
            } else {
                long j19 = ((AppBrandRecentTaskInfo) arrayList.get(arrayList.size() - 1)).C;
                long jMax = Math.max(((AppBrandRecentTaskInfo) arrayList.get(0)).C, j16);
                j17 = j19;
                j18 = jMax;
            }
            ht4.i0 i0Var = h9.Na().f72027f.f72020a.f72026e;
            Locale locale = Locale.US;
            ArrayList arrayListS0 = f3.S0(i0Var.k("AppBrandLauncherLayoutItem", null, String.format(locale, "%s>=? and %s<=? and %s=?", d4.COL_UPDATETIME, d4.COL_UPDATETIME, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE), new String[]{String.valueOf(j17), String.valueOf(j18), String.valueOf(2)}, null, null, String.format(locale, " %s desc ", d4.COL_UPDATETIME), 2));
            appBrandLauncherRecentsList.f84775o.getClass();
            ArrayList arrayList2 = appBrandLauncherRecentsList.f84773m ? new ArrayList(0) : appBrandLauncherRecentsList.f84772i ? ((w2) h9.Ma(w2.class)).t0(-1, x5.ASC) : null;
            o1 o1Var = new o1();
            ue.c.b(o1Var.f84905d, arrayList2);
            ue.c.b(o1Var.f84906e, arrayListS0);
            o1VarClone.size();
            o1Var.size();
            if (appBrandLauncherRecentsList.f84783v.get() || (activity = appBrandLauncherRecentsList.getActivity()) == null || activity.isFinishing()) {
                return;
            }
            if (x8.L0(o1Var)) {
                appBrandLauncherRecentsList.S(new b0(appBrandLauncherRecentsList));
                appBrandLauncherRecentsList.b0();
            } else {
                if (x8.L0(o1VarClone)) {
                    appBrandLauncherRecentsList.S(new g0(appBrandLauncherRecentsList, o1Var));
                    appBrandLauncherRecentsList.b0();
                    return;
                }
                androidx.recyclerview.widget.c0 c0VarA = androidx.recyclerview.widget.h0.a(new p1(o1VarClone, o1Var), z17);
                int i16 = r0.f84913b;
                r0 r0Var = appBrandLauncherRecentsList.B;
                r0Var.a();
                r0Var.sendMessage(r0Var.obtainMessage(1, new h0(appBrandLauncherRecentsList, o1Var, c0VarA)));
                appBrandLauncherRecentsList.b0();
            }
        }
    }

    public static void V(AppBrandLauncherRecentsList appBrandLauncherRecentsList, ArrayList arrayList, ArrayList arrayList2, boolean z16) {
        appBrandLauncherRecentsList.getClass();
        m2.j("MicroMsg.AppBrandLauncherRecentsList", "onFirstPageFetched fromSvr %b", Boolean.valueOf(z16));
        Dialog dialog = appBrandLauncherRecentsList.f84786x0;
        if (dialog != null) {
            dialog.dismiss();
        }
        appBrandLauncherRecentsList.f84786x0 = null;
        boolean z17 = true;
        appBrandLauncherRecentsList.f84784w.k1(true);
        o1 o1Var = appBrandLauncherRecentsList.f84788z;
        if (z16) {
            appBrandLauncherRecentsList.M = true;
            appBrandLauncherRecentsList.f84781t.set(false);
            appBrandLauncherRecentsList.H.a(com.tencent.mm.plugin.appbrand.appusage.c1.q0());
            o1 o1VarClone = o1Var.clone();
            o1 o1VarClone2 = o1Var.clone();
            o1VarClone2.h(arrayList, arrayList2);
            appBrandLauncherRecentsList.A.post(new d0(appBrandLauncherRecentsList, o1VarClone, o1VarClone2));
        } else {
            o1Var.h(arrayList, arrayList2);
            appBrandLauncherRecentsList.f84787y.notifyItemRangeChanged(0, o1Var.size());
            if (o1Var.size() > 0) {
                com.tencent.mm.plugin.appbrand.task.s0 s0VarB = com.tencent.mm.plugin.appbrand.task.s0.B();
                LuggageServiceType luggageServiceType = LuggageServiceType.f29143f;
                r5 r5Var = r5.f83592p;
                s0VarB.O(luggageServiceType, r5Var);
                com.tencent.mm.plugin.appbrand.task.s0.B().O(LuggageServiceType.f29142e, r5Var);
                AppBrandRuntimeSuspendingMainProcessTriggerCheckEvent.f70529g.a(false);
                com.tencent.mm.plugin.appbrand.app.a2.ya(com.tencent.mm.plugin.appbrand.app.n1.f70851h);
            }
            View view = appBrandLauncherRecentsList.E;
            if (view != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList", "onFirstPageFetched", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList", "onFirstPageFetched", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (appBrandLauncherRecentsList.getActivity() != null && (appBrandLauncherRecentsList.getActivity() instanceof AppBrandLauncherUI) && appBrandLauncherRecentsList.getActivity().getIntent() != null && appBrandLauncherRecentsList.E != null && appBrandLauncherRecentsList.getActivity().getIntent().getBooleanExtra("extra_show_recents_from_task_bar", false)) {
                r rVar = new r(appBrandLauncherRecentsList);
                View view2 = appBrandLauncherRecentsList.E;
                WeakHashMap weakHashMap = g4.o1.f235921a;
                if (g4.a1.c(view2)) {
                    rVar.run();
                } else {
                    appBrandLauncherRecentsList.E.getViewTreeObserver().addOnPreDrawListener(new s(appBrandLauncherRecentsList, rVar));
                }
            }
        }
        if ((z16 || o1Var.isEmpty()) && !z16) {
            z17 = false;
        }
        if (z17) {
            appBrandLauncherRecentsList.f84784w.getViewTreeObserver().addOnPreDrawListener(new f0(appBrandLauncherRecentsList, new e0(appBrandLauncherRecentsList)));
        }
    }

    public static void W(AppBrandLauncherRecentsList appBrandLauncherRecentsList, ArrayList arrayList) {
        View view;
        ArrayList arrayList2;
        o1 o1Var = appBrandLauncherRecentsList.f84788z;
        int size = o1Var.size();
        if (!x8.L0(arrayList)) {
            synchronized (o1Var) {
                arrayList2 = o1Var.f84906e;
            }
            arrayList2.addAll(arrayList);
            appBrandLauncherRecentsList.f84787y.notifyItemRangeInserted(size, arrayList.size());
            if (size > 0) {
                appBrandLauncherRecentsList.f84787y.notifyItemChanged(size - 1);
            }
        } else if (com.tencent.mm.plugin.appbrand.appusage.c1.q0()) {
            f1 f1Var = appBrandLauncherRecentsList.H;
            if (f1Var != null && (view = f1Var.f84846a) != null && view.isShown()) {
                appBrandLauncherRecentsList.P(new y(appBrandLauncherRecentsList));
            }
        } else {
            appBrandLauncherRecentsList.H.a(false);
            View view2 = appBrandLauncherRecentsList.H.f84846a;
            if (view2 != null) {
                view2.post(new x(appBrandLauncherRecentsList));
            }
        }
        appBrandLauncherRecentsList.f84781t.set(false);
    }

    public static boolean X(AppBrandLauncherRecentsList appBrandLauncherRecentsList) {
        if (appBrandLauncherRecentsList.f84787y.w() && ((appBrandLauncherRecentsList.G.c() == null || appBrandLauncherRecentsList.G.c().getVisibility() != 0) && appBrandLauncherRecentsList.getActivity() != null)) {
            ((qc1.a) appBrandLauncherRecentsList.getActivity()).D3(false);
            return false;
        }
        e2 e2Var = appBrandLauncherRecentsList.f84787y;
        if (e2Var != null && appBrandLauncherRecentsList.E != null) {
            if (e2Var.w()) {
                View view = appBrandLauncherRecentsList.E;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList", "whetherShowRecentsTagOrNot", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList", "whetherShowRecentsTagOrNot", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                View view2 = appBrandLauncherRecentsList.E;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList", "whetherShowRecentsTagOrNot", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList", "whetherShowRecentsTagOrNot", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        if (appBrandLauncherRecentsList.f84787y.w()) {
            if (appBrandLauncherRecentsList.F == null) {
                ViewGroup viewGroupU = AppBrandLauncherBlankPage.U(appBrandLauncherRecentsList.getActivity(), appBrandLauncherRecentsList.getString(R.string.nb));
                appBrandLauncherRecentsList.F = viewGroupU;
                ((FrameLayout) appBrandLauncherRecentsList.f84146g).addView(viewGroupU, 0);
                ((ViewGroup.MarginLayoutParams) appBrandLauncherRecentsList.F.getLayoutParams()).topMargin = appBrandLauncherRecentsList.G.c().getMeasuredHeight();
                appBrandLauncherRecentsList.F.requestLayout();
            }
            c cVar = appBrandLauncherRecentsList.G;
            if (cVar instanceof j1) {
                ViewGroup viewGroup = ((j1) cVar).f84872g;
                if (viewGroup.getChildCount() > 0) {
                    View childAt = viewGroup.getChildAt(viewGroup.getChildCount() - 1);
                    if (childAt.getId() == R.id.ya) {
                        ArrayList arrayList3 = new ArrayList();
                        ThreadLocal threadLocal3 = je0.c.f279565a;
                        arrayList3.add(4);
                        Collections.reverse(arrayList3);
                        ie0.a.d(childAt, arrayList3.toArray(), "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsListHeaderController", "hideBottomLine", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        childAt.setVisibility(((Integer) arrayList3.get(0)).intValue());
                        ie0.a.f(childAt, "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsListHeaderController", "hideBottomLine", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                }
            }
            View view3 = appBrandLauncherRecentsList.H.f84846a;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList", "whetherKeepShowListOrNot", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList", "whetherKeepShowListOrNot", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = appBrandLauncherRecentsList.F;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(view4, arrayList5.toArray(), "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList", "whetherKeepShowListOrNot", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList", "whetherKeepShowListOrNot", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view5 = appBrandLauncherRecentsList.F;
            if (view5 != null) {
                ArrayList arrayList6 = new ArrayList();
                ThreadLocal threadLocal5 = je0.c.f279565a;
                arrayList6.add(8);
                Collections.reverse(arrayList6);
                ie0.a.d(view5, arrayList6.toArray(), "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList", "whetherKeepShowListOrNot", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList", "whetherKeepShowListOrNot", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            c cVar2 = appBrandLauncherRecentsList.G;
            if (cVar2 instanceof j1) {
                ViewGroup viewGroup2 = ((j1) cVar2).f84872g;
                if (viewGroup2.getChildCount() > 0) {
                    View childAt2 = viewGroup2.getChildAt(viewGroup2.getChildCount() - 1);
                    if (childAt2.getId() == R.id.ya) {
                        ArrayList arrayList7 = new ArrayList();
                        ThreadLocal threadLocal6 = je0.c.f279565a;
                        arrayList7.add(0);
                        Collections.reverse(arrayList7);
                        ie0.a.d(childAt2, arrayList7.toArray(), "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsListHeaderController", "showBottomLine", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        childAt2.setVisibility(((Integer) arrayList7.get(0)).intValue());
                        ie0.a.f(childAt2, "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsListHeaderController", "showBottomLine", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                }
            }
            View view6 = appBrandLauncherRecentsList.H.f84846a;
            ArrayList arrayList8 = new ArrayList();
            ThreadLocal threadLocal7 = je0.c.f279565a;
            arrayList8.add(0);
            Collections.reverse(arrayList8);
            ie0.a.d(view6, arrayList8.toArray(), "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList", "whetherKeepShowListOrNot", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList", "whetherKeepShowListOrNot", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return true;
    }

    public static void Y(AppBrandLauncherRecentsList appBrandLauncherRecentsList) {
        ArrayList arrayList;
        if (appBrandLauncherRecentsList.M) {
            AtomicBoolean atomicBoolean = appBrandLauncherRecentsList.f84781t;
            if (atomicBoolean.get()) {
                return;
            }
            AtomicLong atomicLong = appBrandLauncherRecentsList.f84780s;
            boolean z16 = x8.f182599a;
            atomicLong.set(System.currentTimeMillis());
            if (com.tencent.mm.plugin.appbrand.appusage.c1.q0()) {
                com.tencent.mm.plugin.appbrand.appusage.c1.G0().s0(atomicLong.get(), false, appBrandLauncherRecentsList.f84778q, appBrandLauncherRecentsList.f84770J, appBrandLauncherRecentsList.K);
                atomicBoolean.set(true);
            } else {
                o1 o1Var = appBrandLauncherRecentsList.f84788z;
                synchronized (o1Var) {
                    arrayList = o1Var.f84906e;
                }
                appBrandLauncherRecentsList.A.postToWorker(new w(appBrandLauncherRecentsList, x8.L0(arrayList) ? Database.DictDefaultMatchValue : ((AppBrandRecentTaskInfo) arrayList.get(arrayList.size() - 1)).C));
            }
        }
    }

    public static void Z(AppBrandLauncherRecentsList appBrandLauncherRecentsList) {
        LoadMoreRecyclerView loadMoreRecyclerView = appBrandLauncherRecentsList.f84784w;
        int iF1 = loadMoreRecyclerView.f1(loadMoreRecyclerView.p0(appBrandLauncherRecentsList.f84785x.w(), false));
        LoadMoreRecyclerView loadMoreRecyclerView2 = appBrandLauncherRecentsList.f84784w;
        int iF12 = loadMoreRecyclerView2.f1(loadMoreRecyclerView2.p0(appBrandLauncherRecentsList.f84785x.y(), false));
        o1 o1Var = appBrandLauncherRecentsList.f84788z;
        o1 o1VarClone = o1Var.clone();
        c2 c2Var = appBrandLauncherRecentsList.C;
        if (c2Var.f84829d != null && c2Var.f84830e.size() < 20 && !o1VarClone.isEmpty()) {
            int iMax = Math.max(iF1, 0);
            int iMin = Math.min(o1VarClone.size() - 1, iF12) + 1;
            c2Var.f84830e.addAll(iMax > iMin ? Collections.emptyList() : o1VarClone.subList(iMax, iMin));
        }
        if (appBrandLauncherRecentsList.getActivity() == null || o1Var.size() <= 0) {
            return;
        }
        com.tencent.mm.plugin.appbrand.report.k0.f82815d.a(appBrandLauncherRecentsList.getActivity()).f82698f.addAll(ph5.n0.O0(new ji5.k(Math.max(iF1, 0), Math.min(o1Var.size() - 1, iF12))));
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.AppBrandLauncherUI.Fragment
    public void N(Intent intent, int i16) {
        c2 c2Var = this.C;
        c2Var.f84827b = intent;
        c2Var.f84826a = true;
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.AppBrandLauncherUI.Fragment
    public void O() {
        LoadMoreRecyclerView loadMoreRecyclerView = this.f84784w;
        if (loadMoreRecyclerView != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(loadMoreRecyclerView, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList", "onTitleDoubleTap", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
            loadMoreRecyclerView.b1(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(loadMoreRecyclerView, "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList", "onTitleDoubleTap", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.AppBrandLauncherUI.Fragment
    public void T(int i16) {
        this.f84144e = i16;
        this.f84778q.putInt("launcher_ui_enter_scene", i16);
    }

    public final void b0() {
        try {
            synchronized (this.R) {
                this.R.wait(500L);
            }
        } catch (InterruptedException e16) {
            m2.n("MicroMsg.AppBrandLauncherRecentsList", e16, "", new Object[0]);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.AppBrandLauncherUI.Fragment
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.AppBrandLauncherUI.Fragment
    public void initView() {
        p pVar = new p(this, getActivity(), 1, false);
        this.f84785x = pVar;
        pVar.setItemPrefetchEnabled(false);
        q qVar = new q(this, getContext());
        this.f84784w = qVar;
        qVar.setVerticalScrollBarEnabled(true);
        ((FrameLayout) this.f84146g).addView(this.f84784w, new ViewGroup.LayoutParams(-1, -1));
        this.f84784w.N(new e1(this, null));
        LoadMoreRecyclerView loadMoreRecyclerView = this.f84784w;
        a2 a2Var = this.I;
        loadMoreRecyclerView.setItemAnimator(a2Var);
        u0 u0Var = this.Y;
        a2Var.I(u0Var);
        a2Var.I(this.T);
        e2 e2Var = new e2(this.f84788z);
        v0 v0Var = new v0(this, null);
        this.D = v0Var;
        e2Var.f84841d.put(AppBrandRecentTaskInfo.class.hashCode(), v0Var);
        this.f84787y = e2Var;
        e2Var.setHasStableIds(true);
        this.f84787y.registerAdapterDataObserver(u0Var);
        this.f84784w.setAdapter(this.f84787y);
        this.f84784w.f(new d1(this, null));
        if (getArguments() == null || getArguments().getBoolean("showHeader", true)) {
            j1 j1Var = new j1(getActivity(), this.f84784w, false, false);
            this.G = j1Var;
            this.f84784w.addHeaderView(j1Var.f84872g);
            View viewC = this.G.c();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewC, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList", "initHeader", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewC.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewC, "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList", "initHeader", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.G.e();
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.gi, (ViewGroup) this.f84784w, false);
            this.f84784w.addHeaderView(viewInflate);
            this.E = viewInflate;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewInflate, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList", "initHeader", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewInflate.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewInflate, "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList", "initHeader", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            this.G = new a(getActivity(), this.f84784w);
        }
        f1 f1Var = new f1(getContext(), this.f84784w);
        this.H = f1Var;
        f1Var.a(true);
        this.f84784w.setLoadingView(this.H.f84846a);
        this.f84784w.k1(false);
        this.H.getClass();
        this.f84784w.setOnLoadingStateChangedListener(new u(this));
        Dialog dialog = this.f84786x0;
        if (dialog != null) {
            dialog.dismiss();
        }
        this.f84786x0 = null;
        FragmentActivity activity = getActivity();
        View viewInflate2 = View.inflate(activity, R.layout.ia, null);
        n5 n5Var = new n5(activity, R.style.s);
        n5Var.setContentView(viewInflate2);
        n5Var.setCancelable(true);
        n5Var.setCanceledOnTouchOutside(false);
        n5Var.setOnCancelListener(new k5(activity, n5Var));
        n5Var.setOnShowListener(new l5(n5Var));
        this.f84786x0 = n5Var;
        n5Var.show();
        a2Var.f84800u = false;
        boolean z16 = x8.f182599a;
        this.f84779r.set(System.currentTimeMillis());
        this.A.post(new a0(this));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (getActivity() != null && getActivity().getIntent() != null) {
            this.f84770J = getActivity().getIntent().getIntExtra("extra_get_usage_reason", this.f84770J);
            this.K = getActivity().getIntent().getIntExtra("extra_get_usage_prescene", this.K);
        }
        FragmentActivity activity = getActivity();
        final c2 c2Var = this.C;
        c2Var.getClass();
        if (activity.getIntent().getBooleanExtra("extra_show_recents_from_task_bar", false)) {
            WAMainFrameEnterHistoryListExposeStruct wAMainFrameEnterHistoryListExposeStruct = new WAMainFrameEnterHistoryListExposeStruct();
            c2Var.f84829d = wAMainFrameEnterHistoryListExposeStruct;
            wAMainFrameEnterHistoryListExposeStruct.f59058o = activity.getIntent().getIntExtra("extra_desktop_open_session", 0);
            c2Var.f84830e = new LinkedHashSet();
            final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
            IListener<StartNearbyFromLauncherRecentsListEvent> iListener = new IListener<StartNearbyFromLauncherRecentsListEvent>(b0Var) { // from class: com.tencent.mm.plugin.appbrand.ui.recents.RecentsReporter$1
                {
                    this.__eventId = 665515391;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    WAMainFrameEnterHistoryListExposeStruct wAMainFrameEnterHistoryListExposeStruct2 = c2Var.f84829d;
                    if (wAMainFrameEnterHistoryListExposeStruct2 == null || wAMainFrameEnterHistoryListExposeStruct2.f59049f > 0) {
                        return false;
                    }
                    wAMainFrameEnterHistoryListExposeStruct2.f59049f = 3L;
                    return false;
                }
            };
            c2Var.f84831f = iListener;
            iListener.alive();
        }
        boolean z16 = x8.f182599a;
        c2Var.f84828c = System.currentTimeMillis();
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.AppBrandLauncherUI)).sd(this, qq1.a.MiniProgramList);
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.AppBrandLauncherUI.Fragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Dialog dialog = this.f84786x0;
        if (dialog != null) {
            dialog.dismiss();
        }
        this.f84786x0 = null;
        this.f84783v.set(true);
        int i16 = r0.f84913b;
        this.B.a();
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        c2 c2Var = this.C;
        FragmentActivity activity = getActivity();
        if (c2Var.f84829d != null) {
            c2Var.a("onDestroy", activity);
        }
        c cVar = this.G;
        if (cVar != null) {
            cVar.f();
        }
        f1 f1Var = this.H;
        if (f1Var != null) {
            f1Var.f84847b = null;
            f1Var.f84849d = null;
        }
        e2 e2Var = this.f84787y;
        if (e2Var != null) {
            e2Var.unregisterAdapterDataObserver(this.Y);
        }
        v0 v0Var = this.D;
        if (v0Var != null) {
            ((HashMap) v0Var.f84933a).clear();
            this.D = null;
        }
        if (rg0.j1.b().f345558p && !rg0.m.s()) {
            h21.q3.f().remove(this.W);
            h9.Na().remove(this.V);
            ((w2) h9.Ma(w2.class)).remove(this.U);
            this.f84776p.remove(this.X);
        }
        this.A.removeCallbacksAndMessages(null);
        this.A.quit();
        this.f84779r.set(-1L);
        this.f84780s.set(-1L);
        this.f84781t.set(false);
        this.f84782u.set(Database.DictDefaultMatchValue);
        this.I.J(this.Y);
        this.I.J(this.T);
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onPause() {
        this.Z = false;
        super.onPause();
        c cVar = this.G;
        if (cVar != null) {
            cVar.g();
        }
        try {
            LoadMoreRecyclerView loadMoreRecyclerView = this.f84784w;
            if (loadMoreRecyclerView != null) {
                loadMoreRecyclerView.setLayoutFrozen(true);
            }
        } catch (IllegalStateException unused) {
            Looper.myQueue().addIdleHandler(new n(this));
        }
        FragmentActivity activity = getActivity();
        c2 c2Var = this.C;
        if (!c2Var.f84826a || c2Var.f84829d == null) {
            return;
        }
        c2Var.a("startActivity", activity);
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        this.Z = true;
        super.onResume();
        LoadMoreRecyclerView loadMoreRecyclerView = this.f84784w;
        if (loadMoreRecyclerView != null) {
            loadMoreRecyclerView.setLayoutFrozen(false);
        }
        int i16 = this.f84777p0 + 1;
        this.f84777p0 = i16;
        if (i16 > 1) {
            c cVar = this.G;
            if (cVar != null) {
                cVar.h();
            }
            P(new q0(this));
        }
        this.P = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
        this.Q = ((l44.a0) bv4.n0.c(l44.a0.class)).Ob();
    }

    @Override // androidx.fragment.app.Fragment
    public void startActivityForResult(Intent intent, int i16, Bundle bundle) {
        super.startActivityForResult(intent, i16, bundle);
        c2 c2Var = this.C;
        c2Var.f84827b = intent;
        c2Var.f84826a = true;
    }

    public AppBrandLauncherRecentsList(boolean z16) {
        this.f84776p = com.tencent.mm.plugin.appbrand.appusage.c1.G0();
        this.f84778q = new Bundle();
        this.f84779r = new AtomicLong(-1L);
        this.f84780s = new AtomicLong(-1L);
        this.f84781t = new AtomicBoolean(false);
        this.f84782u = new AtomicLong(Database.DictDefaultMatchValue);
        this.f84783v = new AtomicBoolean(false);
        this.f84788z = new o1();
        this.A = new q3("AppBrandLauncherUI#RecentsListUI");
        this.B = new r0(this);
        this.C = new c2();
        this.I = new a2();
        this.f84770J = 3;
        this.K = 0;
        this.L = false;
        this.M = false;
        this.P = false;
        this.Q = -1;
        this.R = new Object();
        this.S = new i0(this);
        this.T = new s0(this, null);
        this.U = new j0(this);
        this.V = new l0(this);
        this.W = new m0(this);
        this.X = new p0(this);
        this.Y = new u0(this, null);
        this.Z = false;
        this.f84777p0 = 0;
        this.f84786x0 = null;
        Bundle bundle = new Bundle(1);
        bundle.putBoolean("showHeader", z16);
        setArguments(bundle);
        Integer num = x2.f72236d;
        this.f84772i = true;
        this.f84773m = true;
        this.f84774n = vs4.c.a() && rg0.j1.u().d().o(y2.USERINFO_APP_BRAND_SHOW_HISTORY_COUNT_BOOLEAN, false);
        this.f84771h = x2.h();
        this.f84775o = new m1(false);
    }
}
