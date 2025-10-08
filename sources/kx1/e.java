package kx1;

import android.app.Activity;
import android.util.Pair;
import com.tencent.mm.autogen.events.OnActivityResumeEvent;
import com.tencent.mm.autogen.events.OnActivityStopEvent;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.AppBrandRuntimeContainer;
import com.tencent.mm.plugin.appbrand.AppBrandRuntimeWCAccessible;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.j0;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import jy1.q;
import kotlin.jvm.internal.o;
import ox1.l;
import tx1.f0;
import tx1.i0;
import tx1.k;
import tx1.l0;
import tx1.n;
import tx1.o0;
import tx1.w;
import tx1.z;
import ux1.g0;
import ux1.y;
import wq4.q96;

/* loaded from: classes14.dex */
public class e implements he0.c {

    /* renamed from: a */
    public final /* synthetic */ h f294460a;

    public e(h hVar) {
        this.f294460a = hVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x034c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 1070
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kx1.e.a(java.lang.Object):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:290:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x04e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(java.lang.Object r45) {
        /*
            Method dump skipped, instructions count: 1350
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kx1.e.b(java.lang.Object):void");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void c(Object obj) {
        boolean zBooleanValue;
        m2.j("HABBYGE-MALI.HellActivityStub", "mOnActivityListener, onResume: %s, %d", obj.getClass().getName(), Integer.valueOf(obj.hashCode()));
        h hVar = this.f294460a;
        if (hVar.f294463a != null) {
            Activity activity = (Activity) obj;
            if (dv4.b.a(activity)) {
                b bVar = (b) hVar.f294463a;
                if (bVar.f294457d) {
                    bVar.f294456c.getClass();
                    fx1.a aVarA = fx1.a.a();
                    aVarA.getClass();
                    m2.s("HABBYGE-MALI.HellhoundMonitor", "HellhoundMonitor-setPageObj: %s", activity.getClass().getSimpleName());
                    aVarA.f233981c = new WeakReference(activity);
                    if (fx1.b.k(activity.getClass().getSimpleName())) {
                        try {
                            boolean z16 = AppBrandUI.X;
                            Field declaredField = AppBrandUI.class.getDeclaredField("mRuntimeContainer");
                            declaredField.setAccessible(true);
                            Object obj2 = declaredField.get(activity);
                            obj2.getClass();
                            Method declaredMethod = AppBrandRuntimeContainer.class.getDeclaredMethod("getActiveRuntime", new Class[0]);
                            declaredMethod.setAccessible(true);
                            Object objInvoke = declaredMethod.invoke(obj2, new Object[0]);
                            objInvoke.getClass();
                            Method declaredMethod2 = AppBrandRuntimeWCAccessible.class.getDeclaredMethod("isGame", AppBrandRuntime.class);
                            declaredMethod2.setAccessible(true);
                            zBooleanValue = ((Boolean) declaredMethod2.invoke(null, objInvoke)).booleanValue();
                        } catch (Exception e16) {
                            m2.n("HABBYGE-MALI.LazySessionId", e16, "isAppBrandGame, crash: %s", e16.getMessage());
                            zBooleanValue = false;
                        }
                        if (zBooleanValue) {
                            hx1.e.a().e(222, "144");
                        }
                    }
                    y.h(activity, null, System.currentTimeMillis(), 5);
                    q96 q96Var = new q96();
                    q96Var.f408147d = activity.getClass().getCanonicalName();
                    q96Var.f408148e = activity.hashCode();
                    q96Var.f408149f = System.currentTimeMillis();
                    hx1.e.a().e(202, q96Var);
                    String pageName = q96Var.f408147d;
                    o.g(pageName, "pageName");
                    switch (pageName.hashCode()) {
                        case -2031553009:
                            if (pageName.equals("com.tencent.mm.plugin.finder.feed.ui.FinderTopicTimelineUI")) {
                                if (tx1.e.f367919d == null) {
                                    tx1.e.f367919d = new o0();
                                }
                                o0 o0Var = tx1.e.f367919d;
                                if (o0Var != null) {
                                    o0Var.e(0, pageName, activity);
                                    break;
                                }
                            }
                            break;
                        case -1615773847:
                            if (pageName.equals("com.tencent.mm.plugin.finder.feed.ui.FinderProfileTimeLineUI")) {
                                if (tx1.e.f367921f == null) {
                                    tx1.e.f367921f = new f0();
                                }
                                f0 f0Var = tx1.e.f367921f;
                                if (f0Var != null) {
                                    f0Var.e(0, pageName, activity);
                                    break;
                                }
                            }
                            break;
                        case -1605333887:
                            if (pageName.equals("com.tencent.mm.plugin.finder.search.FinderFeedSearchUI")) {
                                if (tx1.e.f367922g == null) {
                                    tx1.e.f367922g = new i0();
                                }
                                i0 i0Var = tx1.e.f367922g;
                                if (i0Var != null) {
                                    i0Var.e(0, pageName, activity);
                                    break;
                                }
                            }
                            break;
                        case -1490149623:
                            if (pageName.equals("com.tencent.mm.plugin.finder.ui.FinderMsgFeedDetailUI")) {
                                if (tx1.e.f367918c == null) {
                                    tx1.e.f367918c = new tx1.h();
                                }
                                tx1.h hVar2 = tx1.e.f367918c;
                                if (hVar2 != null) {
                                    hVar2.e(0, pageName, activity);
                                    break;
                                }
                            }
                            break;
                        case -936307702:
                            if (pageName.equals("com.tencent.mm.plugin.finder.feed.ui.FinderLiveAnchorUI")) {
                                if (tx1.e.f367925j == null) {
                                    tx1.e.f367925j = new w();
                                }
                                w wVar = tx1.e.f367925j;
                                if (wVar != null) {
                                    wVar.e(0, pageName, activity);
                                    break;
                                }
                            }
                            break;
                        case 1670085563:
                            if (pageName.equals("com.tencent.mm.plugin.finder.feed.ui.FinderFavTimelineUI")) {
                                if (tx1.e.f367924i == null) {
                                    tx1.e.f367924i = new k();
                                }
                                k kVar = tx1.e.f367924i;
                                if (kVar != null) {
                                    kVar.e(0, pageName, activity);
                                    break;
                                }
                            }
                            break;
                        case 1670607163:
                            if (pageName.equals("com.tencent.mm.plugin.finder.feed.ui.FinderFeedRelTimelineUI")) {
                                if (tx1.e.f367923h == null) {
                                    tx1.e.f367923h = new n();
                                }
                                n nVar = tx1.e.f367923h;
                                if (nVar != null) {
                                    nVar.e(0, pageName, activity);
                                    break;
                                }
                            }
                            break;
                        case 1878606788:
                            if (pageName.equals("com.tencent.mm.plugin.finder.ui.FinderLikedFeedUI")) {
                                if (tx1.e.f367920e == null) {
                                    tx1.e.f367920e = new z();
                                }
                                z zVar = tx1.e.f367920e;
                                if (zVar != null) {
                                    zVar.e(0, pageName, activity);
                                    break;
                                }
                            }
                            break;
                        case 1966129866:
                            if (pageName.equals("com.tencent.mm.plugin.finder.feed.ui.FinderTimelineUI")) {
                                if (tx1.e.f367917b == null) {
                                    tx1.e.f367917b = new l0();
                                }
                                l0 l0Var = tx1.e.f367917b;
                                if (l0Var != null) {
                                    l0Var.e(0, pageName, activity);
                                    break;
                                }
                            }
                            break;
                        case 2029821223:
                            if (pageName.equals("com.tencent.mm.plugin.finder.ui.FinderShareFeedDetailUI")) {
                                if (tx1.e.f367918c == null) {
                                    tx1.e.f367918c = new tx1.h();
                                }
                                tx1.h hVar3 = tx1.e.f367918c;
                                if (hVar3 != null) {
                                    hVar3.e(0, pageName, activity);
                                    break;
                                }
                            }
                            break;
                    }
                    q.a().d(0, q96Var.f408147d, activity);
                    Map map = l.f323031a;
                    ox1.e eVar = (ox1.e) ((oh5.n) l.f323034d).getValue();
                    eVar.f323011a = l.f323035e;
                    eVar.f323012b = -1;
                    ArrayList arrayList = new ArrayList();
                    Pair pairCreate = Pair.create("onPageChange", "(IZ)V");
                    o.f(pairCreate, "create(...)");
                    arrayList.add(pairCreate);
                    Map map2 = eVar.f323013c;
                    map2.put("com/tencent/mm/view/RecyclerHorizontalViewPager", arrayList);
                    he0.a.h().l(map2, eVar.f323014d);
                    String simpleName = activity.getClass().getSimpleName();
                    boolean zB = o.b(simpleName, "SnsTimeLineUI");
                    g0 g0Var = y.f376808l;
                    if (zB || o.b(simpleName, "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI")) {
                        g0Var.getClass();
                        he0.a.h().n(g0Var.f376728a, g0Var.f376729b);
                    }
                } else {
                    String canonicalName = activity.getClass().getCanonicalName();
                    int iHashCode = activity.hashCode();
                    lx1.e.d(canonicalName, null, 105);
                    jx1.c.d().a(canonicalName, iHashCode);
                    jx1.c.d().h(canonicalName, iHashCode, jx1.a.RESUME);
                }
                Iterator it = ((CopyOnWriteArrayList) bVar.f294454a).iterator();
                while (it.hasNext()) {
                    ((j0) it.next()).T(activity);
                }
            }
        }
        if (obj instanceof Activity) {
            Activity activity2 = (Activity) obj;
            if (dv4.b.a(activity2)) {
                OnActivityResumeEvent onActivityResumeEvent = new OnActivityResumeEvent();
                onActivityResumeEvent.f51911g.f213425a = activity2;
                System.currentTimeMillis();
                onActivityResumeEvent.e();
            }
        }
    }

    public void d(Object obj) {
        m2.j("HABBYGE-MALI.HellActivityStub", "mOnActivityListener, onStop: %s, %d", obj.getClass().getName(), Integer.valueOf(obj.hashCode()));
        h hVar = this.f294460a;
        if (hVar.f294463a != null) {
            Activity activity = (Activity) obj;
            if (dv4.b.a(activity)) {
                b bVar = (b) hVar.f294463a;
                if (bVar.f294457d) {
                    bVar.f294456c.getClass();
                    q96 q96Var = new q96();
                    q96Var.f408148e = activity.hashCode();
                    q96Var.f408147d = activity.getClass().getCanonicalName();
                    q96Var.f408149f = System.currentTimeMillis();
                    hx1.e.a().e(206, q96Var);
                } else {
                    String canonicalName = activity.getClass().getCanonicalName();
                    int iHashCode = activity.hashCode();
                    if (!"com.tencent.mm.plugin.appbrand.launching.AppBrandLaunchProxyUI".equals(canonicalName)) {
                        lx1.e.d(canonicalName, null, 107);
                        jx1.c.d().h(canonicalName, iHashCode, jx1.a.STOP);
                    }
                }
                Iterator it = ((CopyOnWriteArrayList) bVar.f294454a).iterator();
                while (it.hasNext()) {
                    ((j0) it.next()).K(activity);
                }
            }
        }
        if (obj instanceof Activity) {
            Activity activity2 = (Activity) obj;
            if (dv4.b.a(activity2)) {
                OnActivityStopEvent onActivityStopEvent = new OnActivityStopEvent();
                onActivityStopEvent.f51912g.f213524a = activity2;
                onActivityStopEvent.e();
            }
        }
    }
}
