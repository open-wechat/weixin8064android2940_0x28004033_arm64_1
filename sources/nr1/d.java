package nr1;

import android.app.Activity;
import android.util.Pair;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.autogen.events.FixVasLogicEvent;
import com.tencent.mm.autogen.events.FragmentLifecycleEvent;
import com.tencent.mm.autogen.events.OnFragmentDestroyEvent;
import com.tencent.mm.autogen.events.OnFragmentPauseEvent;
import com.tencent.mm.autogen.events.OnFragmentResumeEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.ui.vas.VASCommonFragment;
import com.tencent.mm.ui.vas.launcher.VASLauncher;
import dl.de;
import dl.tm;
import dl.ud;
import dl.um;
import dl.vm;
import j45.t;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.o;
import ph5.p0;

/* loaded from: classes9.dex */
public final class d extends e implements ur1.b {

    /* renamed from: d, reason: collision with root package name */
    public static final d f313412d = new d();

    /* renamed from: e, reason: collision with root package name */
    public static final CopyOnWriteArrayList f313413e = new CopyOnWriteArrayList();

    /* renamed from: f, reason: collision with root package name */
    public static final List f313414f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public static final ConcurrentHashMap f313415g = new ConcurrentHashMap();

    /* renamed from: h, reason: collision with root package name */
    public static final ConcurrentHashMap f313416h = new ConcurrentHashMap();

    /* renamed from: i, reason: collision with root package name */
    public static final CopyOnWriteArrayList f313417i = new CopyOnWriteArrayList();

    /* renamed from: m, reason: collision with root package name */
    public static final Map f313418m;

    /* renamed from: n, reason: collision with root package name */
    public static final String f313419n;

    /* renamed from: o, reason: collision with root package name */
    public static final String f313420o;

    /* renamed from: p, reason: collision with root package name */
    public static boolean f313421p;

    /* renamed from: q, reason: collision with root package name */
    public static Boolean f313422q;

    /* renamed from: r, reason: collision with root package name */
    public static boolean f313423r;

    /* renamed from: s, reason: collision with root package name */
    public static Boolean f313424s;

    /* renamed from: t, reason: collision with root package name */
    public static final c f313425t;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        f313418m = linkedHashMap;
        f313419n = "doResume";
        f313420o = "doPause";
        f313423r = true;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair("doResume", "()V"));
        arrayList.add(new Pair("doPause", "()V"));
        linkedHashMap.put("com/tencent/mm/ui/chatting/ChattingUIFragment", arrayList);
        f313425t = new c();
    }

    @Override // ur1.b
    public void a(Fragment fragment) {
        if (fragment == null || n(fragment)) {
            return;
        }
        s(fragment, false);
    }

    @Override // ur1.b
    public void b(Fragment fragment, boolean z16) {
        if (fragment == null || n(fragment)) {
            return;
        }
        w(fragment, z16);
        if (!fragment.isResumed() || n(fragment)) {
            return;
        }
        if (z16) {
            f(fragment);
            s(fragment, false);
        } else {
            v(fragment);
            j(fragment);
        }
    }

    @Override // ur1.b
    public void c(Fragment fragment) {
        VASActivity vASActivity;
        if (fragment == null || n(fragment)) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = f313415g;
        Object bVar = concurrentHashMap.get(Integer.valueOf(fragment.hashCode()));
        if (bVar == null) {
            bVar = new b(new WeakReference(fragment), true);
            concurrentHashMap.put(Integer.valueOf(fragment.hashCode()), bVar);
        }
        if (!(fragment instanceof VASCommonFragment) || (vASActivity = ((VASCommonFragment) fragment).f197740p) == null) {
            return;
        }
        ConcurrentHashMap concurrentHashMap2 = f313416h;
        if (!concurrentHashMap2.containsKey(Integer.valueOf(vASActivity.hashCode()))) {
            concurrentHashMap2.put(Integer.valueOf(vASActivity.hashCode()), Integer.valueOf(fragment.hashCode()));
        }
        ((b) bVar).f313407h = !t.b(vASActivity);
    }

    @Override // ur1.b
    public void d(Fragment fragment) {
        if (fragment != null) {
            r(fragment, a.f313397f, true);
        }
    }

    @Override // nr1.e
    public void e(Activity activity) {
        b bVar;
        o.g(activity, "activity");
        ConcurrentHashMap concurrentHashMap = f313416h;
        if (!concurrentHashMap.containsKey(Integer.valueOf(activity.hashCode())) || (bVar = (b) f313415g.get(concurrentHashMap.get(Integer.valueOf(activity.hashCode())))) == null) {
            return;
        }
        bVar.f313408i = true;
        Fragment fragment = (Fragment) bVar.f313400a.get();
        if (fragment != null) {
            d dVar = f313412d;
            if (dVar.p(fragment)) {
                dVar.v(fragment);
            }
        }
    }

    public final void f(Fragment fragment) {
        for (Fragment fragment2 : m(fragment)) {
            d dVar = f313412d;
            if (!dVar.p(fragment2)) {
                dVar.s(fragment2, false);
            }
        }
    }

    @Override // ur1.b
    public void g(Fragment fragment, boolean z16) {
        if (fragment != null) {
            ConcurrentHashMap concurrentHashMap = f313415g;
            if (concurrentHashMap.containsKey(Integer.valueOf(fragment.hashCode()))) {
                b bVar = (b) concurrentHashMap.get(Integer.valueOf(fragment.hashCode()));
                if (bVar != null) {
                    bVar.f313401b = z16;
                }
            } else {
                concurrentHashMap.put(Integer.valueOf(fragment.hashCode()), new b(new WeakReference(fragment), z16));
            }
            if (!fragment.isResumed() || n(fragment)) {
                return;
            }
            if (z16) {
                v(fragment);
                j(fragment);
            } else {
                f(fragment);
                s(fragment, false);
            }
        }
    }

    @Override // ur1.b
    public void h(Fragment fragment) {
        if (fragment != null) {
            String simpleName = fragment.getClass().getSimpleName();
            if (fragment instanceof VASCommonFragment) {
                VASActivity vASActivity = ((VASCommonFragment) fragment).f197740p;
                simpleName = String.valueOf(vASActivity != null ? vASActivity.getClass().getSimpleName() : null);
            }
            m2.j("Amoeba.FragmentEventMonitor", "[onFragmentDestroy] " + simpleName + ' ' + fragment.hashCode(), null);
            int iHashCode = fragment.hashCode();
            f313415g.remove(Integer.valueOf(iHashCode));
            ((ArrayList) f313414f).remove(Integer.valueOf(iHashCode));
            r(fragment, a.f313398g, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0040  */
    @Override // ur1.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i(androidx.fragment.app.Fragment r5) {
        /*
            r4 = this;
            if (r5 == 0) goto L46
            boolean r0 = r4.n(r5)
            if (r0 != 0) goto L46
            boolean r0 = r4.p(r5)
            if (r0 == 0) goto L46
            boolean r0 = r5 instanceof com.tencent.mm.ui.vas.VASCommonFragment
            r1 = 1
            if (r0 == 0) goto L41
            java.util.concurrent.ConcurrentHashMap r0 = nr1.d.f313416h
            int r2 = r5.hashCode()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            boolean r0 = r0.containsKey(r2)
            r2 = 0
            if (r0 != 0) goto L40
            java.util.concurrent.ConcurrentHashMap r0 = nr1.d.f313415g
            int r3 = r5.hashCode()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r0 = r0.get(r3)
            nr1.b r0 = (nr1.b) r0
            if (r0 == 0) goto L3c
            boolean r0 = r0.f313408i
            if (r0 != r1) goto L3c
            r0 = r1
            goto L3d
        L3c:
            r0 = r2
        L3d:
            if (r0 == 0) goto L40
            goto L41
        L40:
            r1 = r2
        L41:
            if (r1 == 0) goto L46
            r4.v(r5)
        L46:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: nr1.d.i(androidx.fragment.app.Fragment):void");
    }

    public final void j(Fragment fragment) {
        for (Fragment fragment2 : m(fragment)) {
            d dVar = f313412d;
            if (dVar.p(fragment2)) {
                dVar.v(fragment2);
            }
        }
    }

    public final void k(Fragment fragment, boolean z16) {
        VASActivity vASActivity;
        FragmentLifecycleEvent fragmentLifecycleEvent = new FragmentLifecycleEvent();
        de deVar = fragmentLifecycleEvent.f51696g;
        deVar.f212598a = fragment;
        deVar.f212599b = z16;
        fragmentLifecycleEvent.e();
        if (!z16) {
            OnFragmentPauseEvent onFragmentPauseEvent = new OnFragmentPauseEvent();
            um umVar = onFragmentPauseEvent.f51921g;
            umVar.f214262a = fragment;
            umVar.f214263b = System.currentTimeMillis();
            onFragmentPauseEvent.e();
            return;
        }
        OnFragmentResumeEvent onFragmentResumeEvent = new OnFragmentResumeEvent();
        vm vmVar = onFragmentResumeEvent.f51922g;
        vmVar.f214382a = fragment;
        if ((fragment instanceof VASCommonFragment) && (vASActivity = ((VASCommonFragment) fragment).f197740p) != null) {
            vmVar.f214383b = vASActivity.getClass().getName();
            vmVar.f214384c = vASActivity.getClass().getSimpleName();
            vmVar.f214385d = !t.b(vASActivity);
        }
        vmVar.f214386e = System.currentTimeMillis();
        onFragmentResumeEvent.e();
    }

    public final boolean l(Fragment fragment) {
        b bVar = (b) f313415g.get(Integer.valueOf(fragment.hashCode()));
        return bVar != null && bVar.f313401b && !bVar.f313402c && bVar.f313411l;
    }

    public final List m(Fragment fragment) {
        p0 p0Var = p0.f327427d;
        try {
            if (!fragment.isAdded()) {
                return p0Var;
            }
            List<Fragment> fragments = fragment.getChildFragmentManager().getFragments();
            o.f(fragments, "getFragments(...)");
            return fragments;
        } catch (Exception e16) {
            m2.e("Amoeba.FragmentEventMonitor", "getChildFragmentErr " + e16, null);
            return p0Var;
        }
    }

    public final boolean n(Fragment fragment) {
        return o.b("ChattingUIFragment", fragment.getClass().getSimpleName());
    }

    public final boolean o(Fragment fragment) {
        FragmentActivity activity = fragment.getActivity();
        if (!((activity != null && (activity instanceof VASLauncher)) ? ((VASLauncher) activity).f197766f : false) || (fragment instanceof VASCommonFragment)) {
            return false;
        }
        m2.j("Amoeba.FragmentEventMonitor", "isFilterFragment fragment {" + fragment + '}', null);
        return true;
    }

    public final boolean p(Fragment fragment) {
        Fragment parentFragment = fragment.getParentFragment();
        return parentFragment != null ? l(parentFragment) && !parentFragment.isHidden() && parentFragment.isResumed() && l(fragment) && !fragment.isHidden() && fragment.isResumed() : l(fragment) && !fragment.isHidden() && fragment.isResumed();
    }

    public final void q(Fragment fragment, boolean z16) {
        Fragment fragment2;
        ArrayList arrayList = (ArrayList) f313414f;
        Iterator it = arrayList.iterator();
        ArrayList arrayList2 = new ArrayList();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (iIntValue != fragment.hashCode()) {
                ConcurrentHashMap concurrentHashMap = f313415g;
                b bVar = (b) concurrentHashMap.get(Integer.valueOf(iIntValue));
                if (bVar != null && bVar.f313403d && (fragment2 = (Fragment) bVar.f313400a.get()) != null) {
                    d dVar = f313412d;
                    if (dVar.p(fragment2)) {
                        ArrayList arrayList3 = (ArrayList) bVar.f313409j;
                        if (arrayList3.contains(Integer.valueOf(fragment.hashCode())) && z16) {
                            arrayList3.remove(Integer.valueOf(fragment.hashCode()));
                            if (arrayList3.isEmpty()) {
                                b bVar2 = (b) concurrentHashMap.get(Integer.valueOf(fragment.hashCode()));
                                if (bVar2 != null && bVar2.f313406g) {
                                    FixVasLogicEvent fixVasLogicEvent = new FixVasLogicEvent();
                                    ud udVar = fixVasLogicEvent.f51687g;
                                    udVar.f214237a = fragment;
                                    udVar.f214238b = true;
                                    fixVasLogicEvent.e();
                                }
                                bVar.f313403d = false;
                                arrayList2.add(Integer.valueOf(iIntValue));
                                dVar.u(fragment2, true);
                            }
                        }
                    }
                }
            }
        }
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            arrayList.remove(Integer.valueOf(((Number) it5.next()).intValue()));
        }
    }

    public final void r(Fragment fragment, a aVar, boolean z16) {
        int iOrdinal = aVar.ordinal();
        CopyOnWriteArrayList copyOnWriteArrayList = f313413e;
        if (iOrdinal == 0) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((oq1.c) it.next()).d1(fragment);
            }
            k(fragment, true);
            return;
        }
        if (iOrdinal == 1) {
            Iterator it5 = copyOnWriteArrayList.iterator();
            while (it5.hasNext()) {
                ((oq1.c) it5.next()).t4(fragment);
            }
            k(fragment, false);
            return;
        }
        if (iOrdinal != 2) {
            if (iOrdinal != 3) {
                return;
            }
            Iterator it6 = copyOnWriteArrayList.iterator();
            while (it6.hasNext()) {
            }
            return;
        }
        Iterator it7 = copyOnWriteArrayList.iterator();
        while (it7.hasNext()) {
        }
        OnFragmentDestroyEvent onFragmentDestroyEvent = new OnFragmentDestroyEvent();
        tm tmVar = onFragmentDestroyEvent.f51920g;
        tmVar.f214166a = fragment;
        tmVar.f214167b = System.currentTimeMillis();
        onFragmentDestroyEvent.e();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void s(androidx.fragment.app.Fragment r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nr1.d.s(androidx.fragment.app.Fragment, boolean):void");
    }

    public final void t(Fragment fragment, boolean z16) {
        o.g(fragment, "fragment");
        if (f313421p) {
            ConcurrentHashMap concurrentHashMap = f313415g;
            b bVar = (b) concurrentHashMap.get(Integer.valueOf(fragment.hashCode()));
            if (bVar == null) {
                bVar = new b(new WeakReference(fragment), true);
                concurrentHashMap.put(Integer.valueOf(fragment.hashCode()), bVar);
            }
            bVar.f313411l = false;
            w(fragment, true);
            f(fragment);
            s(fragment, z16);
        }
    }

    public final void u(Fragment fragment, boolean z16) {
        Integer num;
        b bVar;
        WeakReference weakReference;
        Fragment fragment2;
        ConcurrentHashMap concurrentHashMap = f313415g;
        b bVar2 = (b) concurrentHashMap.get(Integer.valueOf(fragment.hashCode()));
        if (bVar2 != null) {
            List list = f313414f;
            CopyOnWriteArrayList copyOnWriteArrayList = f313417i;
            d dVar = f313412d;
            if (z16 && bVar2.f313407h && !copyOnWriteArrayList.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (Fragment parentFragment = fragment.getParentFragment(); parentFragment != null; parentFragment = parentFragment.getParentFragment()) {
                    arrayList.add(parentFragment);
                }
                List listM = dVar.m(fragment);
                ArrayList arrayList2 = new ArrayList();
                Iterator it = copyOnWriteArrayList.iterator();
                o.f(it, "iterator(...)");
                while (it.hasNext()) {
                    Integer num2 = (Integer) it.next();
                    b bVar3 = (b) concurrentHashMap.get(num2);
                    if (bVar3 != null && (weakReference = bVar3.f313400a) != null && (fragment2 = (Fragment) weakReference.get()) != null && (bVar3.f313404e || bVar3.f313405f)) {
                        int iHashCode = fragment.hashCode();
                        if (num2 == null || num2.intValue() != iHashCode) {
                            if (!listM.contains(fragment2) && dVar.p(fragment2) && (!arrayList.contains(fragment2) || ((fragment instanceof VASCommonFragment) && (fragment2 instanceof VASCommonFragment)))) {
                                bVar3.f313403d = true;
                                ArrayList arrayList3 = (ArrayList) bVar3.f313409j;
                                if (!arrayList3.contains(Integer.valueOf(fragment.hashCode()))) {
                                    arrayList3.add(Integer.valueOf(fragment.hashCode()));
                                }
                                ArrayList arrayList4 = (ArrayList) list;
                                if (!arrayList4.contains(Integer.valueOf(fragment2.hashCode()))) {
                                    arrayList4.add(Integer.valueOf(fragment2.hashCode()));
                                }
                                if (!bVar3.f313405f || bVar3.f313404e) {
                                    arrayList2.add(fragment2);
                                } else {
                                    bVar3.f313405f = false;
                                    it.remove();
                                }
                            }
                        }
                    }
                }
                Iterator it5 = arrayList2.iterator();
                while (it5.hasNext()) {
                    dVar.s((Fragment) it5.next(), false);
                }
                arrayList2.clear();
            }
            if (bVar2.f313403d && ((ArrayList) bVar2.f313409j).isEmpty()) {
                bVar2.f313403d = false;
                ((ArrayList) list).remove(Integer.valueOf(fragment.hashCode()));
            }
            if (bVar2.f313404e || bVar2.f313403d) {
                return;
            }
            String simpleName = fragment.getClass().getSimpleName();
            if (fragment instanceof VASCommonFragment) {
                VASActivity vASActivity = ((VASCommonFragment) fragment).f197740p;
                simpleName = vASActivity != null ? vASActivity.getClass().getSimpleName() : null;
            }
            if (!dVar.o(fragment)) {
                m2.j("Amoeba.FragmentEventMonitor", "[onResume] " + simpleName, null);
                dVar.r(fragment, a.f313395d, bVar2.f313407h);
                bVar2.f313404e = true;
                bVar2.f313411l = true;
            }
            if (copyOnWriteArrayList.contains(Integer.valueOf(fragment.hashCode())) || copyOnWriteArrayList.size() < 0) {
                return;
            }
            if ((!copyOnWriteArrayList.isEmpty()) && (num = (Integer) copyOnWriteArrayList.get(0)) != null && (bVar = (b) concurrentHashMap.get(Integer.valueOf(num.intValue()))) != null) {
                bVar.f313410k = Integer.valueOf(fragment.hashCode());
            }
            copyOnWriteArrayList.add(0, Integer.valueOf(fragment.hashCode()));
        }
    }

    public final void v(Fragment fragment) {
        u(fragment, false);
    }

    public final void w(Fragment fragment, boolean z16) {
        ConcurrentHashMap concurrentHashMap = f313415g;
        b bVar = (b) concurrentHashMap.get(Integer.valueOf(fragment.hashCode()));
        if (bVar != null) {
            bVar.f313402c = z16;
        }
        Iterator it = m(fragment).iterator();
        while (it.hasNext()) {
            b bVar2 = (b) concurrentHashMap.get(Integer.valueOf(((Fragment) it.next()).hashCode()));
            if (bVar2 != null) {
                bVar2.f313402c = z16;
            }
        }
    }
}
