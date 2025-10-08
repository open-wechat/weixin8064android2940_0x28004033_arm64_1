package he0;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Pair;
import androidx.fragment.app.Fragment;
import com.tencent.mm.autogen.events.OnActivityCreateEvent;
import com.tencent.mm.autogen.events.OnActivityDestroyEvent;
import com.tencent.mm.autogen.events.OnActivityFinishEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.hm;
import iw1.j0;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import jy1.q;
import kotlin.jvm.internal.o;
import kx1.e;
import kx1.i;
import px1.g;
import tx1.c0;
import tx1.f0;
import tx1.h;
import tx1.i0;
import tx1.k;
import tx1.l0;
import tx1.n;
import tx1.o0;
import tx1.p0;
import tx1.t;
import tx1.w;
import tx1.z;
import ux1.y;
import wq4.an4;
import wq4.q96;

/* loaded from: classes14.dex */
public final class a {

    /* renamed from: c */
    public static a f260743c;

    /* renamed from: a */
    public d f260744a = null;

    /* renamed from: b */
    public c f260745b = null;

    public static a h() {
        if (f260743c == null) {
            synchronized (a.class) {
                if (f260743c == null) {
                    f260743c = new a();
                }
            }
        }
        return f260743c;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void a(Object obj, int i16) {
        o0 o0Var;
        f0 f0Var;
        i0 i0Var;
        h hVar;
        w wVar;
        k kVar;
        n nVar;
        z zVar;
        l0 l0Var;
        h hVar2;
        if ((obj instanceof Context) && (obj instanceof Activity)) {
            if (i16 == 0) {
                c cVar = this.f260745b;
                if (cVar != null) {
                    m2.j("HABBYGE-MALI.HellActivityStub", "mOnActivityListener, onCreate: %s, %d", obj.getClass().getName(), Integer.valueOf(obj.hashCode()));
                    kx1.h hVar3 = ((e) cVar).f294460a;
                    if (hVar3.f294463a != null) {
                        Activity activity = (Activity) obj;
                        if (dv4.b.a(activity)) {
                            Intent intent = activity.getIntent();
                            kx1.b bVar = (kx1.b) hVar3.f294463a;
                            if (bVar.f294457d) {
                                an4 an4VarA = bVar.f294456c.a(intent, activity);
                                q96 q96Var = an4VarA.f394922d;
                                long j16 = q96Var.f408149f;
                                y yVar = y.f376797a;
                                y.g(q96Var.f408147d);
                                hx1.e.a().e(200, an4VarA);
                                q.a().d(6, an4VarA.f394922d.f408147d, activity);
                            } else {
                                String canonicalName = activity.getClass().getCanonicalName();
                                int iHashCode = activity.hashCode();
                                lx1.e.d(canonicalName, null, 104);
                                kx1.b.c(null, intent, null, canonicalName, iHashCode);
                                jx1.c.d().h(canonicalName, iHashCode, jx1.a.CREATE);
                            }
                            Iterator it = ((CopyOnWriteArrayList) bVar.f294454a).iterator();
                            while (it.hasNext()) {
                                ((j0) it.next()).L(intent, activity);
                            }
                        }
                    }
                    if (obj instanceof Activity) {
                        Activity activity2 = (Activity) obj;
                        if (dv4.b.a(activity2)) {
                            OnActivityCreateEvent onActivityCreateEvent = new OnActivityCreateEvent();
                            onActivityCreateEvent.f51906g.f212817a = activity2;
                            System.currentTimeMillis();
                            onActivityCreateEvent.e();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            switch (i16) {
                case 2:
                    c cVar2 = this.f260745b;
                    if (cVar2 != null) {
                        ((e) cVar2).c(obj);
                        break;
                    }
                    break;
                case 3:
                    c cVar3 = this.f260745b;
                    if (cVar3 != null) {
                        ((e) cVar3).a(obj);
                        break;
                    }
                    break;
                case 4:
                    c cVar4 = this.f260745b;
                    if (cVar4 != null) {
                        ((e) cVar4).d(obj);
                        break;
                    }
                    break;
                case 5:
                    c cVar5 = this.f260745b;
                    if (cVar5 != null) {
                        m2.j("HABBYGE-MALI.HellActivityStub", "mOnActivityListener, onDestroy: %s, %d", obj.getClass().getName(), Integer.valueOf(obj.hashCode()));
                        kx1.h hVar4 = ((e) cVar5).f294460a;
                        if (hVar4.f294463a != null) {
                            Activity activity3 = (Activity) obj;
                            if (dv4.b.a(activity3)) {
                                kx1.b bVar2 = (kx1.b) hVar4.f294463a;
                                if (bVar2.f294457d) {
                                    bVar2.f294456c.getClass();
                                    q96 q96Var2 = new q96();
                                    q96Var2.f408147d = activity3.getClass().getCanonicalName();
                                    q96Var2.f408148e = activity3.hashCode();
                                    q96Var2.f408149f = System.currentTimeMillis();
                                    hx1.e.a().e(207, q96Var2);
                                    String pageName = q96Var2.f408147d;
                                    o.g(pageName, "pageName");
                                    switch (pageName.hashCode()) {
                                        case -2031553009:
                                            if (pageName.equals("com.tencent.mm.plugin.finder.feed.ui.FinderTopicTimelineUI") && (o0Var = tx1.e.f367919d) != null) {
                                                o0Var.e(2, "com.tencent.mm.plugin.finder.feed.ui.FinderTopicTimelineUI", activity3);
                                                break;
                                            }
                                            break;
                                        case -1615773847:
                                            if (pageName.equals("com.tencent.mm.plugin.finder.feed.ui.FinderProfileTimeLineUI") && (f0Var = tx1.e.f367921f) != null) {
                                                f0Var.e(2, "com.tencent.mm.plugin.finder.feed.ui.FinderProfileTimeLineUI", activity3);
                                                break;
                                            }
                                            break;
                                        case -1605333887:
                                            if (pageName.equals("com.tencent.mm.plugin.finder.search.FinderFeedSearchUI") && (i0Var = tx1.e.f367922g) != null) {
                                                i0Var.e(2, "com.tencent.mm.plugin.finder.search.FinderFeedSearchUI", activity3);
                                                break;
                                            }
                                            break;
                                        case -1490149623:
                                            if (pageName.equals("com.tencent.mm.plugin.finder.ui.FinderMsgFeedDetailUI") && (hVar = tx1.e.f367918c) != null) {
                                                hVar.e(2, "com.tencent.mm.plugin.finder.ui.FinderMsgFeedDetailUI", activity3);
                                                break;
                                            }
                                            break;
                                        case -936307702:
                                            if (pageName.equals("com.tencent.mm.plugin.finder.feed.ui.FinderLiveAnchorUI") && (wVar = tx1.e.f367925j) != null) {
                                                wVar.e(2, "com.tencent.mm.plugin.finder.feed.ui.FinderLiveAnchorUI", activity3);
                                                break;
                                            }
                                            break;
                                        case 1670085563:
                                            if (pageName.equals("com.tencent.mm.plugin.finder.feed.ui.FinderFavTimelineUI") && (kVar = tx1.e.f367924i) != null) {
                                                kVar.e(2, "com.tencent.mm.plugin.finder.feed.ui.FinderFavTimelineUI", activity3);
                                                break;
                                            }
                                            break;
                                        case 1670607163:
                                            if (pageName.equals("com.tencent.mm.plugin.finder.feed.ui.FinderFeedRelTimelineUI") && (nVar = tx1.e.f367923h) != null) {
                                                nVar.e(2, "com.tencent.mm.plugin.finder.feed.ui.FinderFeedRelTimelineUI", activity3);
                                                break;
                                            }
                                            break;
                                        case 1878606788:
                                            if (pageName.equals("com.tencent.mm.plugin.finder.ui.FinderLikedFeedUI") && (zVar = tx1.e.f367920e) != null) {
                                                zVar.e(2, "com.tencent.mm.plugin.finder.ui.FinderLikedFeedUI", activity3);
                                                break;
                                            }
                                            break;
                                        case 1966129866:
                                            if (pageName.equals("com.tencent.mm.plugin.finder.feed.ui.FinderTimelineUI") && (l0Var = tx1.e.f367917b) != null) {
                                                l0Var.e(2, pageName, activity3);
                                                break;
                                            }
                                            break;
                                        case 2029821223:
                                            if (pageName.equals("com.tencent.mm.plugin.finder.ui.FinderShareFeedDetailUI") && (hVar2 = tx1.e.f367918c) != null) {
                                                hVar2.e(2, "com.tencent.mm.plugin.finder.ui.FinderShareFeedDetailUI", activity3);
                                                break;
                                            }
                                            break;
                                    }
                                    q.a().d(2, q96Var2.f408147d, activity3);
                                    String str = q96Var2.f408147d;
                                    y yVar2 = y.f376797a;
                                    if (o.b("com.tencent.mm.plugin.finder.ui.FinderHomeUI", str) || o.b("com.tencent.mm.plugin.finder.ui.FinderHomeAffinityUI", str) || o.b("com.tencent.mm.plugin.finder.ui.FinderConversationUI", str)) {
                                        g gVar = y.f376805i;
                                        gVar.getClass();
                                        m2.j("HABBYGE-MALI.FragmentFeedStatistics", "stop: free...", null);
                                        p0 p0Var = gVar.f331670a;
                                        if (p0Var != null) {
                                            ((tx1.q) p0Var).b();
                                        }
                                        gVar.f331670a = null;
                                        p0 p0Var2 = gVar.f331671b;
                                        if (p0Var2 != null) {
                                            ((t) p0Var2).b();
                                        }
                                        gVar.f331671b = null;
                                        p0 p0Var3 = gVar.f331672c;
                                        if (p0Var3 != null) {
                                            ((c0) p0Var3).b();
                                        }
                                        gVar.f331672c = null;
                                    }
                                } else {
                                    String canonicalName2 = activity3.getClass().getCanonicalName();
                                    int iHashCode2 = activity3.hashCode();
                                    lx1.e.d(canonicalName2, null, 108);
                                    jx1.c.d().h(canonicalName2, iHashCode2, jx1.a.DESTROY);
                                }
                                Iterator it5 = ((CopyOnWriteArrayList) bVar2.f294454a).iterator();
                                while (it5.hasNext()) {
                                    ((j0) it5.next()).z(activity3);
                                }
                            }
                        }
                        if (obj instanceof Activity) {
                            Activity activity4 = (Activity) obj;
                            if (dv4.b.a(activity4)) {
                                OnActivityDestroyEvent onActivityDestroyEvent = new OnActivityDestroyEvent();
                                onActivityDestroyEvent.f51907g.f212941a = activity4;
                                System.currentTimeMillis();
                                onActivityDestroyEvent.e();
                                break;
                            }
                        }
                    }
                    break;
                case 6:
                    c cVar6 = this.f260745b;
                    if (cVar6 != null) {
                        ((e) cVar6).b(obj);
                        break;
                    }
                    break;
                case 7:
                    c cVar7 = this.f260745b;
                    if (cVar7 != null) {
                        m2.j("HABBYGE-MALI.HellActivityStub", "mOnActivityListener, onUserLeaveHint: %s, %d", obj.getClass().getName(), Integer.valueOf(obj.hashCode()));
                        kx1.h hVar5 = ((e) cVar7).f294460a;
                        if (hVar5.f294463a != null) {
                            Activity activity5 = (Activity) obj;
                            if (dv4.b.a(activity5)) {
                                Iterator it6 = ((CopyOnWriteArrayList) ((kx1.b) hVar5.f294463a).f294454a).iterator();
                                while (it6.hasNext()) {
                                    ((j0) it6.next()).M(activity5);
                                }
                                break;
                            }
                        }
                    }
                    break;
            }
        }
    }

    public void b(Object obj) {
        c cVar;
        if (!(obj instanceof Activity) || (cVar = this.f260745b) == null) {
            return;
        }
        Activity activity = (Activity) obj;
        e eVar = (e) cVar;
        eVar.getClass();
        m2.j("HABBYGE-MALI.HellActivityStub", "mOnActivityListener, finish: %s, %d", activity.getClass().getName(), Integer.valueOf(activity.hashCode()));
        kx1.h hVar = eVar.f294460a;
        if (hVar.f294463a != null && dv4.b.a(activity)) {
            kx1.b bVar = (kx1.b) hVar.f294463a;
            if (bVar.f294457d) {
                bVar.f294456c.getClass();
                q96 q96Var = new q96();
                q96Var.f408147d = activity.getClass().getCanonicalName();
                q96Var.f408148e = activity.hashCode();
                long jCurrentTimeMillis = System.currentTimeMillis();
                q96Var.f408149f = jCurrentTimeMillis;
                y.b(activity, jCurrentTimeMillis);
                ux1.o.F = q96Var.f408147d;
                hx1.e.a().e(101, q96Var);
                ay1.c.g().a(activity, 2);
                sx1.e.a(activity.getClass().getCanonicalName(), Integer.valueOf(activity.hashCode()), 1);
            } else {
                h65.b bVarB = kx1.b.b(activity);
                if (bVarB != null) {
                    String str = (String) bVarB.a(0);
                    ((Integer) bVarB.a(1)).intValue();
                    if (!TextUtils.isEmpty(str)) {
                        lx1.e.d(str, null, 102);
                        bVar.d(str, true);
                    }
                }
            }
            Iterator it = ((CopyOnWriteArrayList) bVar.f294454a).iterator();
            while (it.hasNext()) {
                ((j0) it.next()).Z(activity);
            }
        }
        if (dv4.b.a(activity)) {
            OnActivityFinishEvent onActivityFinishEvent = new OnActivityFinishEvent();
            hm hmVar = onActivityFinishEvent.f51908g;
            hmVar.f213045a = activity;
            hmVar.f213046b = System.currentTimeMillis();
            onActivityFinishEvent.e();
        }
    }

    public void c(Object obj, int i16) {
        d dVar;
        if (obj instanceof Fragment) {
            if (i16 == 7) {
                d dVar2 = this.f260744a;
                if (dVar2 != null) {
                    ((ur1.a) dVar2).getClass();
                    if (obj != null && (obj instanceof Fragment) && ur1.a.f375245b) {
                        Iterator it = ((CopyOnWriteArrayList) ur1.a.f375244a).iterator();
                        while (it.hasNext()) {
                            try {
                                ((ur1.b) it.next()).c((Fragment) obj);
                            } catch (Exception e16) {
                                m2.e("Amoeba.FragmentLifecycleTracker", e16.getMessage(), null);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (i16 == 8) {
                d dVar3 = this.f260744a;
                if (dVar3 != null) {
                    ((ur1.a) dVar3).getClass();
                    if (obj != null && (obj instanceof Fragment) && ur1.a.f375245b) {
                        Iterator it5 = ((CopyOnWriteArrayList) ur1.a.f375244a).iterator();
                        while (it5.hasNext()) {
                            try {
                                ((ur1.b) it5.next()).i((Fragment) obj);
                            } catch (Exception e17) {
                                m2.e("Amoeba.FragmentLifecycleTracker", e17.getMessage(), null);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (i16 == 9) {
                d dVar4 = this.f260744a;
                if (dVar4 != null) {
                    ((ur1.a) dVar4).getClass();
                    if (obj != null && (obj instanceof Fragment) && ur1.a.f375245b) {
                        Iterator it6 = ((CopyOnWriteArrayList) ur1.a.f375244a).iterator();
                        while (it6.hasNext()) {
                            try {
                                ((ur1.b) it6.next()).a((Fragment) obj);
                            } catch (Exception e18) {
                                m2.e("Amoeba.FragmentLifecycleTracker", e18.getMessage(), null);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (i16 != 12) {
                if (i16 == 13 && (dVar = this.f260744a) != null) {
                    ((ur1.a) dVar).getClass();
                    if (obj != null && (obj instanceof Fragment) && ur1.a.f375245b) {
                        Iterator it7 = ((CopyOnWriteArrayList) ur1.a.f375244a).iterator();
                        while (it7.hasNext()) {
                            try {
                                ((ur1.b) it7.next()).h((Fragment) obj);
                            } catch (Exception e19) {
                                m2.e("Amoeba.FragmentLifecycleTracker", e19.getMessage(), null);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            d dVar5 = this.f260744a;
            if (dVar5 != null) {
                ((ur1.a) dVar5).getClass();
                if (obj != null && (obj instanceof Fragment) && ur1.a.f375245b) {
                    Iterator it8 = ((CopyOnWriteArrayList) ur1.a.f375244a).iterator();
                    while (it8.hasNext()) {
                        try {
                            ((ur1.b) it8.next()).d((Fragment) obj);
                        } catch (Exception e26) {
                            m2.e("Amoeba.FragmentLifecycleTracker", e26.getMessage(), null);
                        }
                    }
                }
            }
        }
    }

    public Object d(String str, String str2, String str3, String str4, String str5, String str6, Object obj, Object[] objArr) {
        ie0.c cVar;
        Map map = ie0.a.f269455a;
        ie0.e eVar = (ie0.e) ((ConcurrentHashMap) ie0.a.f269455a).get(str4 + "__HOOK__|" + str5 + "|" + str6);
        if (eVar == null || (cVar = eVar.f269458c) == null) {
            return null;
        }
        return cVar.a(str, str2, str3, str5, str6, obj, objArr);
    }

    public void e(String str, String str2, String str3, String str4, String str5, String str6, Object obj, Object[] objArr) {
        List list;
        List list2;
        if (str2 == null && str3 == null) {
            Map map = ie0.a.f269455a;
            ie0.e eVar = (ie0.e) ((ConcurrentHashMap) ie0.a.f269455a).get(str4 + "|" + str5 + "|" + str6);
            if (eVar == null || (list2 = eVar.f269456a) == null) {
                return;
            }
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) list2;
            if (copyOnWriteArrayList.isEmpty()) {
                return;
            }
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ie0.d dVar = (ie0.d) it.next();
                if (dVar != null) {
                    dVar.b(str, str5, str6, obj, objArr);
                }
            }
            return;
        }
        Map map2 = ie0.a.f269455a;
        ie0.e eVar2 = (ie0.e) ((ConcurrentHashMap) ie0.a.f269455a).get(str4 + "|" + str5 + "|" + str6);
        if (eVar2 == null || (list = eVar2.f269457b) == null) {
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList2 = (CopyOnWriteArrayList) list;
        if (copyOnWriteArrayList2.isEmpty()) {
            return;
        }
        Iterator it5 = copyOnWriteArrayList2.iterator();
        while (it5.hasNext()) {
            ie0.b bVar = (ie0.b) it5.next();
            if (bVar != null) {
                bVar.b(str, str2, str3, str5, str6, obj, objArr);
            }
        }
    }

    public void f(String str, String str2, String str3, String str4, String str5, String str6, Object obj, Object obj2) {
        List list;
        List list2;
        if (str2 == null && str3 == null) {
            Map map = ie0.a.f269455a;
            ie0.e eVar = (ie0.e) ((ConcurrentHashMap) ie0.a.f269455a).get(str4 + "|" + str5 + "|" + str6);
            if (eVar == null || (list2 = eVar.f269456a) == null) {
                return;
            }
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) list2;
            if (copyOnWriteArrayList.isEmpty()) {
                return;
            }
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ie0.d dVar = (ie0.d) it.next();
                if (dVar != null) {
                    dVar.a(str, str5, str6, obj, obj2);
                }
            }
            return;
        }
        Map map2 = ie0.a.f269455a;
        ie0.e eVar2 = (ie0.e) ((ConcurrentHashMap) ie0.a.f269455a).get(str4 + "|" + str5 + "|" + str6);
        if (eVar2 == null || (list = eVar2.f269457b) == null) {
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList2 = (CopyOnWriteArrayList) list;
        if (copyOnWriteArrayList2.isEmpty()) {
            return;
        }
        Iterator it5 = copyOnWriteArrayList2.iterator();
        while (it5.hasNext()) {
            ie0.b bVar = (ie0.b) it5.next();
            if (bVar != null) {
                bVar.a(str, str2, str3, str5, str6, obj, obj2);
            }
        }
    }

    public void g(Object obj, Intent intent) {
        c cVar;
        if (b.a(obj) && (cVar = this.f260745b) != null) {
            e eVar = (e) cVar;
            eVar.getClass();
            m2.j("HABBYGE-MALI.HellActivityStub", "mOnActivityListener, startActivity: %s, %d", obj.getClass().getName(), Integer.valueOf(obj.hashCode()));
            kx1.h hVar = eVar.f294460a;
            i iVar = hVar.f294463a;
            if (iVar != null) {
                if (obj instanceof Activity) {
                    Activity activity = (Activity) obj;
                    if (dv4.b.a(activity)) {
                        ((kx1.b) hVar.f294463a).a(activity, intent);
                    }
                } else {
                    ((kx1.b) iVar).a(null, intent);
                }
            }
            kx1.h.a(hVar, obj, intent);
        }
    }

    public void i(List list, ie0.b bVar) {
        Map map = ie0.a.f269455a;
        if (list == null || list.isEmpty() || bVar == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            String str = "Undefined|" + ((String) pair.first) + "|" + ((String) pair.second);
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ie0.a.f269455a;
            if (concurrentHashMap.containsKey(str)) {
                ie0.e eVar = (ie0.e) concurrentHashMap.get(str);
                if (eVar == null) {
                    eVar = new ie0.e();
                }
                if (!((CopyOnWriteArrayList) eVar.f269457b).contains(bVar)) {
                    ((CopyOnWriteArrayList) eVar.f269457b).add(bVar);
                    concurrentHashMap.put(str, eVar);
                }
            } else {
                ie0.e eVar2 = new ie0.e();
                ((CopyOnWriteArrayList) eVar2.f269457b).add(bVar);
                concurrentHashMap.put(str, eVar2);
            }
        }
    }

    public void j(Map map, ie0.b bVar) {
        Map map2 = ie0.a.f269455a;
        if (map == null || map.isEmpty() || bVar == null) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            List<Pair> list = (List) entry.getValue();
            if (list != null) {
                for (Pair pair : list) {
                    String str2 = str + "_EXEC_|" + ((String) pair.first) + "|" + ((String) pair.second);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ie0.a.f269455a;
                    if (concurrentHashMap.containsKey(str2)) {
                        ie0.e eVar = (ie0.e) concurrentHashMap.get(str2);
                        if (eVar == null) {
                            eVar = new ie0.e();
                        }
                        if (!((CopyOnWriteArrayList) eVar.f269457b).contains(bVar)) {
                            ((CopyOnWriteArrayList) eVar.f269457b).add(bVar);
                            concurrentHashMap.put(str2, eVar);
                        }
                    } else {
                        ie0.e eVar2 = new ie0.e();
                        ((CopyOnWriteArrayList) eVar2.f269457b).add(bVar);
                        concurrentHashMap.put(str2, eVar2);
                    }
                }
            }
        }
    }

    public void k(Map map, ie0.c cVar) {
        Map map2 = ie0.a.f269455a;
        if (map == null || map.isEmpty() || cVar == null) {
            throw new NullPointerException("HABBYGE-MALI.hellhound, registerHookCallback, exception:register arguments mayby is null !");
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            List<Pair> list = (List) entry.getValue();
            if (list != null) {
                for (Pair pair : list) {
                    String str2 = str + "__HOOK__|" + ((String) pair.first) + "|" + ((String) pair.second);
                    ie0.e eVar = new ie0.e();
                    eVar.f269458c = cVar;
                    ((ConcurrentHashMap) ie0.a.f269455a).put(str2, eVar);
                }
            }
        }
    }

    public void l(Map map, ie0.d dVar) {
        Map map2 = ie0.a.f269455a;
        if (map == null || map.isEmpty() || dVar == null) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            List<Pair> list = (List) entry.getValue();
            if (list != null) {
                for (Pair pair : list) {
                    String str2 = str + "|" + ((String) pair.first) + "|" + ((String) pair.second);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ie0.a.f269455a;
                    if (concurrentHashMap.containsKey(str2)) {
                        ie0.e eVar = (ie0.e) concurrentHashMap.get(str2);
                        if (eVar == null) {
                            eVar = new ie0.e();
                        }
                        if (!((CopyOnWriteArrayList) eVar.f269456a).contains(dVar)) {
                            ((CopyOnWriteArrayList) eVar.f269456a).add(dVar);
                            concurrentHashMap.put(str2, eVar);
                        }
                    } else {
                        ie0.e eVar2 = new ie0.e();
                        ((CopyOnWriteArrayList) eVar2.f269456a).add(dVar);
                        concurrentHashMap.put(str2, eVar2);
                    }
                }
            }
        }
    }

    public void m(Map map, ie0.d dVar) {
        Map map2 = ie0.a.f269455a;
        if (map == null || map.isEmpty() || dVar == null) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Pair pair = (Pair) entry.getValue();
            if (pair != null) {
                for (Pair pair2 : (List) pair.second) {
                    String str2 = str + ((String) pair.first) + "|" + ((String) pair2.first) + "|" + ((String) pair2.second);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ie0.a.f269455a;
                    if (concurrentHashMap.containsKey(str2)) {
                        ie0.e eVar = (ie0.e) concurrentHashMap.get(str2);
                        if (eVar == null) {
                            eVar = new ie0.e();
                        }
                        if (!((CopyOnWriteArrayList) eVar.f269456a).contains(dVar)) {
                            ((CopyOnWriteArrayList) eVar.f269456a).add(dVar);
                            concurrentHashMap.put(str2, eVar);
                        }
                    } else {
                        ie0.e eVar2 = new ie0.e();
                        ((CopyOnWriteArrayList) eVar2.f269456a).add(dVar);
                        concurrentHashMap.put(str2, eVar2);
                    }
                }
            }
        }
    }

    public void n(Map map, ie0.d dVar) {
        Map map2 = ie0.a.f269455a;
        if (map == null || map.isEmpty() || dVar == null) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Map map3 = (Map) entry.getValue();
            if (map3 != null) {
                for (Map.Entry entry2 : map3.entrySet()) {
                    String str2 = (String) entry2.getKey();
                    for (Pair pair : (List) entry2.getValue()) {
                        String str3 = str + str2 + "|" + ((String) pair.first) + "|" + ((String) pair.second);
                        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ie0.a.f269455a;
                        if (concurrentHashMap.containsKey(str3)) {
                            ie0.e eVar = (ie0.e) concurrentHashMap.get(str3);
                            if (eVar == null) {
                                eVar = new ie0.e();
                            }
                            if (!((CopyOnWriteArrayList) eVar.f269456a).contains(dVar)) {
                                ((CopyOnWriteArrayList) eVar.f269456a).add(dVar);
                                concurrentHashMap.put(str3, eVar);
                            }
                        } else {
                            ie0.e eVar2 = new ie0.e();
                            ((CopyOnWriteArrayList) eVar2.f269456a).add(dVar);
                            concurrentHashMap.put(str3, eVar2);
                        }
                    }
                }
            }
        }
    }

    public void o(List list, ie0.b bVar) {
        List list2;
        Map map = ie0.a.f269455a;
        if (list == null || list.isEmpty() || bVar == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            String str = "Undefined|" + ((String) pair.first) + "|" + ((String) pair.second);
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ie0.a.f269455a;
            ie0.e eVar = (ie0.e) concurrentHashMap.get(str);
            if (eVar != null && (list2 = eVar.f269457b) != null) {
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) list2;
                if (!copyOnWriteArrayList.isEmpty() && copyOnWriteArrayList.contains(bVar)) {
                    copyOnWriteArrayList.remove(bVar);
                    if (copyOnWriteArrayList.isEmpty() && ((CopyOnWriteArrayList) eVar.f269456a).isEmpty()) {
                        concurrentHashMap.remove(str);
                    }
                }
            }
        }
    }

    public void p(Map map, ie0.d dVar) {
        List list;
        Map map2 = ie0.a.f269455a;
        if (map == null || dVar == null) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            List<Pair> list2 = (List) entry.getValue();
            if (list2 != null) {
                for (Pair pair : list2) {
                    String str2 = str + "|" + ((String) pair.first) + "|" + ((String) pair.second);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ie0.a.f269455a;
                    ie0.e eVar = (ie0.e) concurrentHashMap.get(str2);
                    if (eVar != null && (list = eVar.f269456a) != null) {
                        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) list;
                        if (!copyOnWriteArrayList.isEmpty() && copyOnWriteArrayList.contains(dVar)) {
                            copyOnWriteArrayList.remove(dVar);
                            if (copyOnWriteArrayList.isEmpty() && ((CopyOnWriteArrayList) eVar.f269457b).isEmpty()) {
                                concurrentHashMap.remove(str2);
                            }
                        }
                    }
                }
            }
        }
    }

    public void q(Map map, ie0.d dVar) {
        List list;
        Map map2 = ie0.a.f269455a;
        if (map == null) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Pair pair = (Pair) entry.getValue();
            if (pair != null) {
                for (Pair pair2 : (List) pair.second) {
                    String str2 = str + ((String) pair.first) + "|" + ((String) pair2.first) + "|" + ((String) pair2.second);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ie0.a.f269455a;
                    ie0.e eVar = (ie0.e) concurrentHashMap.get(str2);
                    if (eVar != null && (list = eVar.f269456a) != null) {
                        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) list;
                        if (!copyOnWriteArrayList.isEmpty() && copyOnWriteArrayList.contains(dVar)) {
                            copyOnWriteArrayList.remove(dVar);
                            if (copyOnWriteArrayList.isEmpty() && ((CopyOnWriteArrayList) eVar.f269457b).isEmpty()) {
                                concurrentHashMap.remove(str2);
                            }
                        }
                    }
                }
            }
        }
    }

    public void r(Map map, ie0.d dVar) {
        List list;
        Map map2 = ie0.a.f269455a;
        if (map == null) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Map map3 = (Map) entry.getValue();
            if (map3 != null) {
                for (Map.Entry entry2 : map3.entrySet()) {
                    String str2 = (String) entry2.getKey();
                    for (Pair pair : (List) entry2.getValue()) {
                        String str3 = str + str2 + "|" + ((String) pair.first) + "|" + ((String) pair.second);
                        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ie0.a.f269455a;
                        ie0.e eVar = (ie0.e) concurrentHashMap.get(str3);
                        if (eVar != null && (list = eVar.f269456a) != null) {
                            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) list;
                            if (!copyOnWriteArrayList.isEmpty() && copyOnWriteArrayList.contains(dVar)) {
                                copyOnWriteArrayList.remove(dVar);
                                if (copyOnWriteArrayList.isEmpty() && ((CopyOnWriteArrayList) eVar.f269457b).isEmpty()) {
                                    concurrentHashMap.remove(str3);
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
