package i32;

import ah0.b0;
import ah0.v;
import b32.s1;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import g32.s2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import oh5.n;
import ph5.c0;
import ph5.d0;
import ph5.h0;
import ph5.p0;
import sf2.g4;
import sf2.j5;
import wq4.go2;
import wq4.io2;
import wq4.km;
import wq4.lo2;

/* loaded from: classes2.dex */
public final class i implements k {
    @Override // i32.k
    public boolean a(com.tencent.mm.plugin.finder.feed.model.e loadedInfo, int i16) {
        o.g(loadedInfo, "loadedInfo");
        return false;
    }

    @Override // i32.k
    public boolean b(com.tencent.mm.plugin.finder.feed.model.e loadedInfo, int i16) {
        int i17;
        boolean z16;
        String str;
        Iterator it;
        int i18;
        LinkedList linkedList;
        ArrayList arrayList;
        Object next;
        Iterator it5;
        char c16;
        Object next2;
        Object next3;
        o.g(loadedInfo, "loadedInfo");
        lo2 lo2Var = loadedInfo.f101937o;
        int i19 = loadedInfo.f101926d;
        int i26 = 7;
        if (lo2Var == null) {
            i17 = -1;
        } else {
            List list = lo2Var.getList(0);
            if (list == null) {
                list = p0.f327427d;
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                io2 io2Var = (io2) obj;
                LinkedList<go2> list2 = lo2Var.getList(1);
                if (list2 != null) {
                    for (go2 go2Var : list2) {
                        if (go2Var.getInteger(i26) == 1) {
                            m2.j("Finder.HandleLayoutInfoInterceptor", "containLiveList " + b0.g(go2Var), null);
                            z16 = true;
                            break;
                        }
                    }
                    z16 = false;
                } else {
                    z16 = false;
                }
                if (z16 || io2Var.getInteger(2) == 9 || io2Var.getInteger(2) == 8 || io2Var.getInteger(2) == 10 || io2Var.getInteger(2) == 11 || io2Var.getInteger(2) == 14) {
                    arrayList2.add(obj);
                }
                i26 = 7;
            }
            if (arrayList2.size() != list.size()) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : list) {
                    if (!arrayList2.contains((io2) obj2)) {
                        arrayList3.add(obj2);
                    }
                }
                StringBuilder sb6 = new StringBuilder("[checkValid] tabType=");
                sb6.append(i19);
                sb6.append(" inValidList=");
                ArrayList arrayList4 = new ArrayList(d0.q(arrayList3, 10));
                Iterator it6 = arrayList3.iterator();
                while (it6.hasNext()) {
                    arrayList4.add(Integer.valueOf(((io2) it6.next()).getInteger(2)));
                }
                sb6.append(arrayList4);
                m2.e("Finder.HandleLayoutInfoInterceptor", sb6.toString(), null);
                LinkedList list3 = lo2Var.getList(0);
                if (list3 != null) {
                    list3.clear();
                }
                LinkedList list4 = lo2Var.getList(0);
                if (list4 != null) {
                    list4.addAll(arrayList2);
                }
                LinkedList list5 = lo2Var.getList(2);
                if (list5 != null) {
                    h0.A(list5, new f(arrayList3));
                }
            }
            i17 = 0;
        }
        if (i17 < 0) {
            m2.s("Finder.HandleLayoutInfoInterceptor", "[handle] ret=" + i17, null);
            return false;
        }
        lo2 lo2Var2 = loadedInfo.f101937o;
        o.d(lo2Var2);
        LinkedList linkedList2 = loadedInfo.f101927e;
        Iterator it7 = linkedList2.iterator();
        int i27 = 0;
        while (true) {
            if (!it7.hasNext()) {
                i27 = -1;
                break;
            }
            if (((j5) it7.next()).getItemId() == loadedInfo.f101933k) {
                break;
            }
            i27++;
        }
        LinkedList linkedList3 = loadedInfo.f101934l > 0 ? new LinkedList(linkedList2.subList(0, loadedInfo.f101934l)) : new LinkedList();
        LinkedList linkedList4 = loadedInfo.f101934l <= 0 ? new LinkedList(linkedList2) : i27 >= 0 ? new LinkedList(linkedList2.subList(i27 + 1, linkedList2.size())) : new LinkedList();
        LinkedList linkedList5 = new LinkedList(linkedList2);
        LinkedList list6 = lo2Var2.getList(1);
        o.f(list6, "getCard(...)");
        ArrayList arrayList5 = new ArrayList();
        for (Object obj3 : list6) {
            go2 go2Var2 = (go2) obj3;
            if (go2Var2.getInteger(7) == 2 || go2Var2.getInteger(7) == 0 || go2Var2.getInteger(7) == 1) {
                arrayList5.add(obj3);
            }
        }
        LinkedList<io2> list7 = lo2Var2.getList(0);
        StringBuilder sb7 = new StringBuilder("[handle] dividerObjects=");
        o.d(list7);
        ArrayList arrayList6 = new ArrayList(d0.q(list7, 10));
        for (io2 io2Var2 : list7) {
            o.d(io2Var2);
            StringBuilder sb8 = new StringBuilder();
            lo2 lo2Var3 = lo2Var2;
            sb8.append(io2Var2.getLong(3));
            sb8.append('_');
            sb8.append(io2Var2.getInteger(2));
            sb8.append('_');
            sb8.append(io2Var2.getString(1));
            sb8.append('_');
            km kmVar = (km) io2Var2.getCustom(8);
            sb8.append(kmVar != null ? kmVar.getString(0) : null);
            arrayList6.add(sb8.toString());
            lo2Var2 = lo2Var3;
        }
        lo2 lo2Var4 = lo2Var2;
        sb7.append(arrayList6);
        sb7.append(" cardObjects=");
        ArrayList arrayList7 = new ArrayList(d0.q(arrayList5, 10));
        Iterator it8 = arrayList5.iterator();
        while (it8.hasNext()) {
            go2 go2Var3 = (go2) it8.next();
            o.d(go2Var3);
            arrayList7.add(j.a(go2Var3));
        }
        sb7.append(arrayList7);
        m2.j("Finder.HandleLayoutInfoInterceptor", sb7.toString(), null);
        Iterator it9 = list7.iterator();
        int i28 = 0;
        while (true) {
            if (!it9.hasNext()) {
                i28 = -1;
                break;
            }
            io2 io2Var3 = (io2) it9.next();
            if (io2Var3.getInteger(2) == 2 || io2Var3.getInteger(2) == 1) {
                break;
            }
            i28++;
        }
        if ((i28 >= 0) && linkedList4.isEmpty()) {
            h0.A(list7, g.f266596d);
            m2.e("Finder.HandleLayoutInfoInterceptor", "[handle] fallback remove history divider", null);
        }
        linkedList2.clear();
        LinkedList list8 = lo2Var4.getList(2);
        String str2 = "getLayoutIds(...)";
        o.f(list8, "getLayoutIds(...)");
        Iterator it10 = list8.iterator();
        int i29 = 0;
        while (it10.hasNext()) {
            Long l16 = (Long) it10.next();
            Iterator it11 = linkedList3.iterator();
            while (true) {
                if (!it11.hasNext()) {
                    next = null;
                    break;
                }
                next = it11.next();
                if (l16 != null && ((j5) next).getItemId() == l16.longValue()) {
                    break;
                }
            }
            j5 j5VarC = (j5) next;
            if (j5VarC == null) {
                Iterator it12 = arrayList5.iterator();
                while (true) {
                    if (!it12.hasNext()) {
                        it5 = it10;
                        next3 = null;
                        break;
                    }
                    next3 = it12.next();
                    it5 = it10;
                    if (l16 != null && ((go2) next3).getLong(0) == l16.longValue()) {
                        break;
                    }
                    it10 = it5;
                }
                go2 go2Var4 = (go2) next3;
                j5VarC = go2Var4 != null ? j.b(go2Var4, loadedInfo.f101926d) : null;
            } else {
                it5 = it10;
                i29++;
            }
            if (j5VarC == null) {
                Iterator it13 = list7.iterator();
                while (true) {
                    if (!it13.hasNext()) {
                        c16 = 3;
                        next2 = null;
                        break;
                    }
                    next2 = it13.next();
                    c16 = 3;
                    if (l16 != null && ((io2) next2).getLong(3) == l16.longValue()) {
                        break;
                    }
                }
                io2 io2Var4 = (io2) next2;
                j5VarC = io2Var4 != null ? j.c(io2Var4) : null;
            } else {
                c16 = 3;
            }
            if (j5VarC == null) {
                m2.e("Finder.HandleLayoutInfoInterceptor", "[handle] this id[" + l16 + "] not match any.", null);
            } else {
                linkedList2.add(j5VarC);
            }
            it10 = it5;
        }
        Iterator it14 = linkedList2.iterator();
        int i36 = 0;
        while (it14.hasNext()) {
            Object next4 = it14.next();
            int i37 = i36 + 1;
            if (i36 < 0) {
                c0.p();
                throw null;
            }
            j5 j5Var = (j5) next4;
            if (j5Var instanceof g4) {
                g4 g4Var = (g4) j5Var;
                it = it14;
                int integer = g4Var.f355372d.getInteger(2);
                io2 io2Var5 = g4Var.f355372d;
                i18 = i27;
                arrayList = arrayList5;
                linkedList = list7;
                str = str2;
                if (integer == 10) {
                    int i38 = i36 - 1;
                    if (i38 >= 0) {
                        Object obj4 = linkedList2.get(i38);
                        o.f(obj4, "get(...)");
                        j5 j5Var2 = (j5) obj4;
                        if (j5Var2 instanceof BaseFinderFeed) {
                            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var2;
                            baseFinderFeed.G1(io2Var5);
                            StringBuilder sb9 = new StringBuilder("[handle] has divider ");
                            sb9.append(io2Var5.getInteger(2));
                            sb9.append(" wording=");
                            sb9.append(io2Var5.getString(1));
                            sb9.append(" nickname=");
                            s1 contact = baseFinderFeed.getContact();
                            sb9.append(contact != null ? contact.G0() : null);
                            m2.j("Finder.HandleLayoutInfoInterceptor", sb9.toString(), null);
                        }
                    }
                    it14 = it;
                    i36 = i37;
                    i27 = i18;
                    arrayList5 = arrayList;
                    list7 = linkedList;
                    str2 = str;
                } else if (i37 < linkedList2.size()) {
                    Object obj5 = linkedList2.get(i37);
                    o.f(obj5, "get(...)");
                    j5 j5Var3 = (j5) obj5;
                    if (j5Var3 instanceof BaseFinderFeed) {
                        BaseFinderFeed baseFinderFeed2 = (BaseFinderFeed) j5Var3;
                        baseFinderFeed2.G1(io2Var5);
                        StringBuilder sb10 = new StringBuilder("[handle] has divider ");
                        sb10.append(io2Var5.getInteger(2));
                        sb10.append(" wording=");
                        sb10.append(io2Var5.getString(1));
                        sb10.append(" nickname=");
                        s1 contact2 = baseFinderFeed2.getContact();
                        sb10.append(contact2 != null ? contact2.G0() : null);
                        m2.j("Finder.HandleLayoutInfoInterceptor", sb10.toString(), null);
                        it14 = it;
                        i36 = i37;
                        i27 = i18;
                        arrayList5 = arrayList;
                        list7 = linkedList;
                        str2 = str;
                    }
                }
            } else {
                str = str2;
                it = it14;
                i18 = i27;
                linkedList = list7;
                arrayList = arrayList5;
            }
            it14 = it;
            i36 = i37;
            i27 = i18;
            arrayList5 = arrayList;
            list7 = linkedList;
            str2 = str;
        }
        String str3 = str2;
        int i39 = i27;
        LinkedList linkedList6 = list7;
        ArrayList arrayList8 = arrayList5;
        h0.A(linkedList2, h.f266597d);
        if (i29 != linkedList3.size()) {
            StringBuilder sb11 = new StringBuilder("[handle] checkCount[");
            sb11.append(i29);
            sb11.append("] != streamList.size[");
            sb11.append(linkedList3.size());
            sb11.append("] rawObjects.size[");
            sb11.append(linkedList5.size());
            sb11.append("] historyList.size[");
            sb11.append(linkedList4.size());
            sb11.append(']');
            LinkedList<Long> list9 = lo2Var4.getList(2);
            o.f(list9, str3);
            ArrayList arrayList9 = new ArrayList(d0.q(list9, 10));
            for (Long l17 : list9) {
                o.d(l17);
                arrayList9.add(v.t(l17.longValue()));
            }
            sb11.append(arrayList9);
            sb11.append(' ');
            ArrayList arrayList10 = new ArrayList(d0.q(linkedList3, 10));
            Iterator it15 = linkedList3.iterator();
            while (it15.hasNext()) {
                arrayList10.add(v.t(((j5) it15.next()).getItemId()));
            }
            sb11.append(arrayList10);
            sb11.append('}');
            ArrayList arrayList11 = new ArrayList();
            for (Object obj6 : linkedList3) {
                j5 j5Var4 = (j5) obj6;
                Iterator it16 = linkedList2.iterator();
                int i46 = 0;
                while (true) {
                    if (!it16.hasNext()) {
                        i46 = -1;
                        break;
                    }
                    if (((j5) it16.next()).getItemId() == j5Var4.getItemId()) {
                        break;
                    }
                    i46++;
                }
                if (i46 < 0) {
                    arrayList11.add(obj6);
                }
            }
            ArrayList arrayList12 = new ArrayList(d0.q(arrayList11, 10));
            Iterator it17 = arrayList11.iterator();
            while (it17.hasNext()) {
                arrayList12.add(v.t(((j5) it17.next()).getItemId()));
            }
            sb11.append(arrayList12);
            m2.e("Finder.HandleLayoutInfoInterceptor", sb11.toString(), null);
            linkedList2.clear();
            linkedList2.addAll(linkedList5);
        } else {
            linkedList2.addAll(linkedList4);
        }
        m2.j("Finder.HandleLayoutInfoInterceptor", "[handle] checkCount[" + i29 + "] dividerCount[" + linkedList6.size() + "] cardCount[" + arrayList8.size() + "] streamCount=" + linkedList3.size() + " historyCount=" + linkedList4.size() + " result=" + linkedList2.size() + " historyIndex=" + i39, null);
        return false;
    }

    @Override // i32.k
    public boolean c(s2 resp, int i16, int i17) {
        o.g(resp, "resp");
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((n) a20.f119105l1).getValue()).p()).intValue() > 0 && resp.d().getInteger(11) == 1 && resp.f235699e >= 1) {
            lo2 lo2Var = new lo2();
            go2 go2Var = new go2();
            go2Var.set(0, 111L);
            go2Var.set(10, Boolean.FALSE);
            go2Var.set(2, "\u70ed\u95e8\u6709\u66f4\u591a\u63a8\u8350");
            go2Var.set(1, "\u70ed\u95e8\u63a8\u8350");
            go2Var.set(7, 0);
            go2Var.getList(4).addAll(resp.getList(1).subList(0, Math.min(resp.getList(1).size(), resp.f235699e)));
            lo2Var.getList(1).add(go2Var);
            LinkedList list = lo2Var.getList(2);
            List listSubList = resp.getList(1).subList(0, resp.f235699e);
            o.f(listSubList, "subList(...)");
            ArrayList arrayList = new ArrayList(d0.q(listSubList, 10));
            Iterator it = listSubList.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((FinderObject) it.next()).getId()));
            }
            list.addAll(arrayList);
            lo2Var.getList(2).add(1, 111L);
            resp.set(18, lo2Var);
        }
        return false;
    }
}
