package sf2;

import android.os.Message;
import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.vfs.w6;
import com.tencent.rtmp.TXLiveConstants;
import g32.v6;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import wq4.al2;
import wq4.q72;
import wq4.w74;

/* loaded from: classes2.dex */
public final class c3 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public static final c3 f355288d;

    /* renamed from: e, reason: collision with root package name */
    public static final Set f355289e;

    /* renamed from: f, reason: collision with root package name */
    public static LinkedList f355290f;

    /* renamed from: g, reason: collision with root package name */
    public static final oh5.g f355291g;

    /* renamed from: h, reason: collision with root package name */
    public static final com.tencent.mm.sdk.platformtools.q3 f355292h;

    /* renamed from: i, reason: collision with root package name */
    public static final AtomicInteger f355293i;

    /* renamed from: m, reason: collision with root package name */
    public static HashMap f355294m;

    static {
        c3 c3Var = new c3();
        f355288d = c3Var;
        f355289e = ph5.z.y0(new Integer[]{Integer.valueOf(TXLiveConstants.PLAY_EVT_VOD_PLAY_PREPARED), -18});
        f355290f = new LinkedList();
        f355291g = oh5.h.a(a3.f355249d);
        rg0.j1.d().a(3520, c3Var);
        f355292h = new com.tencent.mm.sdk.platformtools.q3("Finder.FinderMarkReadLogic", b3.f355272d);
        f355293i = new AtomicInteger(0);
        f355294m = new HashMap();
    }

    public static final void a(c3 c3Var) {
        c3Var.getClass();
        q72 q72Var = new q72();
        q72Var.set(2, f355290f);
        byte[] byteArray = q72Var.toByteArray();
        StringBuilder sb6 = new StringBuilder();
        String str = j9.f96811l;
        sb6.append(str);
        sb6.append("markread.info");
        String string = sb6.toString();
        if (w6.k(string)) {
            w6.f(string);
        }
        if (!w6.k(str)) {
            w6.v(str);
        }
        w6.S(string, byteArray);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderMarkReadLogic", "saveToFile " + string, null);
    }

    public static final void b(c3 c3Var) {
        c3Var.getClass();
        int i16 = 0;
        while (i16 < f355290f.size()) {
            LinkedList linkedList = new LinkedList();
            int i17 = i16 + 50;
            if (f355290f.size() > i17) {
                linkedList.addAll(f355290f.subList(i16, i17));
            } else {
                LinkedList linkedList2 = f355290f;
                linkedList.addAll(linkedList2.subList(i16, linkedList2.size()));
            }
            StringBuilder sb6 = new StringBuilder("start to send new cgi ");
            sb6.append(linkedList.size());
            sb6.append(' ');
            LinkedList linkedList3 = f355290f;
            ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList3, 10));
            Iterator it = linkedList3.iterator();
            while (it.hasNext()) {
                arrayList.add(ah0.v.t(((w74) it.next()).getLong(0)));
            }
            sb6.append(arrayList);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderMarkReadLogic", sb6.toString(), null);
            v6 v6Var = new v6(linkedList);
            rg0.j1.d().a(3520, c3Var);
            rg0.j1.d().g(v6Var);
            i16 = i17;
        }
    }

    public final void c(List list, al2 contextObj, int i16) {
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((h42.q) it.next()).f258958a);
        }
        LinkedList linkedList = new LinkedList();
        Iterator it5 = list.iterator();
        while (it5.hasNext()) {
            h42.q qVar = (h42.q) it5.next();
            if (qVar.f258958a.getItemId() != 0) {
                j5 j5Var = qVar.f258958a;
                if (!(j5Var instanceof BaseFinderFeed)) {
                    if (f355289e.contains(Integer.valueOf(j5Var.h()))) {
                    }
                }
                w74 w74Var = new w74();
                w74Var.set(6, Integer.valueOf(qVar.f258959b));
                w74Var.set(0, Long.valueOf(j5Var.getItemId()));
                f355288d.f(w74Var, contextObj.getInteger(5), contextObj.getInteger(7));
                w74Var.set(4, ((fk2.f3) bv4.n0.c(fk2.f3.class)).Md(j5Var.getItemId(), contextObj.getInteger(5)));
                linkedList.add(w74Var);
            }
        }
        e(linkedList, arrayList, contextObj, i16);
    }

    public final void d(LinkedList itemList) {
        kotlin.jvm.internal.o.g(itemList, "itemList");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderMarkReadLogic", "addMarkReadItemList " + itemList.size(), null);
        Message messageObtainMessage = f355292h.obtainMessage(0);
        messageObtainMessage.obj = itemList;
        messageObtainMessage.sendToTarget();
    }

    public final void e(LinkedList itemList, List list, al2 contextObj, int i16) {
        kotlin.jvm.internal.o.g(itemList, "itemList");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        d(itemList);
        if (contextObj.getInteger(5) == 17 || contextObj.getInteger(5) == 18 || contextObj.getInteger(5) == 156 || contextObj.getInteger(5) == 155 || contextObj.getInteger(5) == 171 || contextObj.getInteger(5) == 25 || contextObj.getInteger(5) == 1 || contextObj.getInteger(5) == 120) {
            ((to2.w1) d05.u.f207372a.e(dz0.w6.class).a(to2.w1.class)).A3(contextObj.getInteger(5), list);
        } else if (contextObj.getInteger(5) == 51) {
            to2.s1 s1Var = (to2.s1) d05.u.f207372a.e(dz0.w6.class).a(to2.s1.class);
            s1Var.getClass();
            synchronized (s1Var.f366375g) {
                Iterator it = itemList.iterator();
                while (it.hasNext()) {
                    w74 w74Var = (w74) it.next();
                    Iterator it5 = s1Var.f366375g.iterator();
                    int i17 = 0;
                    while (true) {
                        if (!it5.hasNext()) {
                            i17 = -1;
                            break;
                        } else {
                            if (((w74) it5.next()).getLong(0) == w74Var.getLong(0)) {
                                break;
                            } else {
                                i17++;
                            }
                        }
                    }
                    if (i17 < 0 && !s1Var.f366376h.contains(Long.valueOf(w74Var.getLong(0)))) {
                        s1Var.f366375g.add(w74Var);
                        s1Var.f366376h.add(Long.valueOf(w74Var.getLong(0)));
                    }
                }
            }
        }
        to2.w1 w1Var = (to2.w1) d05.u.f207372a.e(dz0.w6.class).a(to2.w1.class);
        w1Var.getClass();
        if (list != null && i16 == 39) {
            w1Var.f366403i.b(list);
        }
    }

    public final void f(w74 markReadStat, int i16, int i17) {
        kotlin.jvm.internal.o.g(markReadStat, "markReadStat");
        markReadStat.set(3, Integer.valueOf(i16));
        if (i16 != 1) {
            if (i16 == 20) {
                markReadStat.set(1, 6);
                markReadStat.set(2, 4);
                return;
            }
            if (i16 != 22) {
                if (i16 != 43) {
                    if (i16 == 76) {
                        markReadStat.set(1, 9);
                        return;
                    }
                    if (i16 == 80) {
                        markReadStat.set(1, 10);
                        return;
                    }
                    if (i16 != 156 && i16 != 171) {
                        switch (i16) {
                            case 4:
                            case 5:
                            case 7:
                                markReadStat.set(1, 2);
                                break;
                            case 6:
                                markReadStat.set(1, 4);
                                break;
                            case 8:
                                break;
                            default:
                                switch (i16) {
                                    case 15:
                                        markReadStat.set(1, 1);
                                        markReadStat.set(2, 3);
                                        break;
                                    case 16:
                                        break;
                                    case 17:
                                        break;
                                    case 18:
                                        markReadStat.set(1, 1);
                                        markReadStat.set(2, 2);
                                        break;
                                    default:
                                        switch (i16) {
                                            case 28:
                                            case 29:
                                            case 30:
                                            case 31:
                                                markReadStat.set(1, 8);
                                                break;
                                        }
                                }
                            case 9:
                                if (i17 != 34) {
                                    markReadStat.set(1, 5);
                                    break;
                                } else {
                                    markReadStat.set(1, 8);
                                    break;
                                }
                        }
                    }
                    markReadStat.set(1, 1);
                    markReadStat.set(2, 1);
                    return;
                }
                markReadStat.set(1, 7);
                markReadStat.set(2, 4);
                return;
            }
            if (i17 == 34) {
                markReadStat.set(1, 8);
                return;
            }
            return;
        }
        markReadStat.set(1, 3);
    }

    public final LinkedList g(int i16) {
        w74 w74Var;
        LinkedList linkedList = new LinkedList();
        a20 a20Var = a20.f118939a;
        if (((Boolean) ((o32.g) ((oh5.n) a20.L5).getValue()).p()).booleanValue()) {
            return linkedList;
        }
        HashMap map = (HashMap) f355294m.get(Integer.valueOf(i16 != 1 ? i16 != 3 ? i16 != 4 ? 0 : 20 : 17 : 18));
        if (map != null) {
            LinkedList linkedList2 = new LinkedList();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (((x5) entry.getValue()).f355654e) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                linkedList2.add(((Map.Entry) it.next()).getValue());
            }
            ph5.g0.s(linkedList2);
            int i17 = 0;
            for (Object obj : linkedList2) {
                int i18 = i17 + 1;
                if (i17 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                x5 x5Var = (x5) obj;
                if (i17 < 20 && x5Var != null && (w74Var = x5Var.f355656g) != null) {
                    linkedList.add(w74Var);
                }
                i17 = i18;
            }
        }
        StringBuilder sb6 = new StringBuilder("getStreamMarkReadList: tabType=");
        sb6.append(i16);
        sb6.append(", size=");
        sb6.append(linkedList.size());
        sb6.append(", ");
        ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
        Iterator it5 = linkedList.iterator();
        while (it5.hasNext()) {
            arrayList.add(ah0.v.t(((w74) it5.next()).getLong(0)));
        }
        sb6.append(arrayList);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderMarkReadLogic", sb6.toString(), null);
        return linkedList;
    }

    public final void h() {
        com.tencent.mm.sdk.platformtools.q3 q3Var = f355292h;
        q3Var.removeMessages(1);
        int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("FinderMarkReadReportIntervalSecond", 60);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderMarkReadLogic", "nextSend size: " + f355290f.size() + " delay second: " + iB, null);
        q3Var.sendEmptyMessageDelayed(1, ((long) iB) * 1000);
    }

    public final void i(int i16, List feedList) {
        int i17;
        int i18;
        kotlin.jvm.internal.o.g(feedList, "feedList");
        if (i16 == 1) {
            i17 = 18;
        } else if (i16 == 3) {
            i17 = 17;
        } else if (i16 != 4) {
            return;
        } else {
            i17 = 20;
        }
        HashMap map = (HashMap) f355294m.get(Integer.valueOf(i17));
        int size = map != null ? map.size() : 0;
        Iterator it = feedList.iterator();
        while (true) {
            oh5.f0 f0Var = null;
            if (!it.hasNext()) {
                break;
            }
            FinderObject finderObject = (FinderObject) it.next();
            HashMap map2 = (HashMap) f355294m.get(Integer.valueOf(i17));
            if (map2 != null) {
                x5 x5Var = (x5) map2.get(Long.valueOf(finderObject.getId()));
                oh5.f0 f0Var2 = oh5.f0.f319900a;
                if (x5Var != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderMarkReadLogic", "already in mark read map isRead:" + x5Var.f355654e, null);
                    f0Var = f0Var2;
                }
                if (f0Var == null) {
                    map2.put(Long.valueOf(finderObject.getId()), new x5(finderObject.getId(), false, 0L, null, 14, null));
                }
                f0Var = f0Var2;
            }
            if (f0Var == null) {
                HashMap map3 = f355294m;
                Integer numValueOf = Integer.valueOf(i17);
                HashMap map4 = new HashMap();
                map4.put(Long.valueOf(finderObject.getId()), new x5(finderObject.getId(), false, 0L, null, 14, null));
                map3.put(numValueOf, map4);
            }
        }
        HashMap map5 = (HashMap) f355294m.get(Integer.valueOf(i17));
        if (map5 == null || map5.size() <= 50) {
            i18 = 0;
        } else {
            LinkedList linkedList = new LinkedList();
            linkedList.addAll(map5.values());
            ph5.g0.s(linkedList);
            HashMap map6 = f355294m;
            Integer numValueOf2 = Integer.valueOf(i17);
            HashMap map7 = new HashMap();
            i18 = 0;
            List<x5> listSubList = linkedList.subList(0, 50);
            kotlin.jvm.internal.o.f(listSubList, "subList(...)");
            for (x5 x5Var2 : listSubList) {
                map7.put(Long.valueOf(x5Var2.f355653d), x5Var2);
            }
            map6.put(numValueOf2, map7);
        }
        HashMap map8 = (HashMap) f355294m.get(Integer.valueOf(i17));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderMarkReadLogic", "onStreamCgiBack beforeSize:" + size + " afterSize:" + (map8 != null ? map8.size() : i18), null);
    }

    public final void j(List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Message messageObtainMessage = f355292h.obtainMessage(2);
        messageObtainMessage.obj = list;
        messageObtainMessage.sendToTarget();
    }

    public final void k() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderMarkReadLogic", "start success " + f355293i.incrementAndGet(), null);
        h();
    }

    public final void l() {
        int iDecrementAndGet = f355293i.decrementAndGet();
        if (iDecrementAndGet != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderMarkReadLogic", "not really stop " + iDecrementAndGet, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderMarkReadLogic", "really stop", null);
            com.tencent.mm.sdk.platformtools.q3 q3Var = f355292h;
            q3Var.removeMessages(1);
            q3Var.sendEmptyMessage(5);
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderMarkReadLogic", "onSceneEnd errType:" + i16 + " errCode:" + i17, null);
        if (n1Var != null && (n1Var instanceof v6) && i16 == 0 && i17 == 0) {
            f355288d.j(((v6) n1Var).f235763g);
        }
    }
}
