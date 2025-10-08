package qb2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import wq4.bg1;
import wq4.j47;
import wq4.lg1;
import wq4.sf1;
import wq4.su1;
import x52.nl;

/* loaded from: classes3.dex */
public final class p {

    /* renamed from: n */
    public static final n f334749n = new n(null);

    /* renamed from: a */
    public final int f334750a;

    /* renamed from: b */
    public final int f334751b;

    /* renamed from: c */
    public List f334752c;

    /* renamed from: d */
    public int f334753d;

    /* renamed from: e */
    public List f334754e;

    /* renamed from: f */
    public final ArrayList f334755f;

    /* renamed from: g */
    public final ArrayList f334756g;

    /* renamed from: h */
    public String f334757h;

    /* renamed from: i */
    public com.tencent.mm.protobuf.g f334758i;

    /* renamed from: j */
    public int f334759j;

    /* renamed from: k */
    public final Map f334760k;

    /* renamed from: l */
    public final Map f334761l;

    /* renamed from: m */
    public final Map f334762m;

    public p() {
        nl nlVar = nl.f420402a;
        this.f334750a = ((Number) ((o32.g) ((oh5.n) nl.f420603z0).getValue()).p()).intValue();
        this.f334751b = 50;
        this.f334752c = ph5.p0.f327427d;
        this.f334753d = -1;
        this.f334754e = new ArrayList();
        this.f334755f = new ArrayList();
        this.f334756g = new ArrayList();
        this.f334757h = "";
        j47 j47Var = j47.emFinderLiveGetMusicTabListType_FinderMusic;
        oh5.l lVar = new oh5.l(j47Var, 0);
        j47 j47Var2 = j47.emFinderLiveGetMusicTabListType_Recommend;
        oh5.l lVar2 = new oh5.l(j47Var2, 0);
        j47 j47Var3 = j47.emFinderLiveGetMusicTabListType_Like;
        this.f334760k = ph5.c1.k(lVar, lVar2, new oh5.l(j47Var3, 0));
        this.f334761l = ph5.c1.k(new oh5.l(j47Var, null), new oh5.l(j47Var2, null), new oh5.l(j47Var3, null));
        this.f334762m = ph5.c1.j(new oh5.l(j47Var, new ArrayList()), new oh5.l(j47Var2, new ArrayList()), new oh5.l(j47Var3, new ArrayList()));
    }

    public final void a(be item, boolean z16) {
        kotlin.jvm.internal.o.g(item, "item");
        ArrayList arrayList = this.f334755f;
        su1 su1Var = item.f334206a;
        if (z16) {
            arrayList.add(0, item);
            List list = this.f334754e;
            lg1 lg1Var = new lg1();
            lg1Var.set(0, Integer.valueOf(su1Var.getInteger(0)));
            lg1Var.set(1, su1Var.getString(9));
            lg1Var.set(2, Integer.valueOf(su1Var.getInteger(10)));
            list.add(0, lg1Var);
        } else {
            arrayList.add(item);
            List list2 = this.f334754e;
            lg1 lg1Var2 = new lg1();
            lg1Var2.set(0, Integer.valueOf(su1Var.getInteger(0)));
            lg1Var2.set(1, su1Var.getString(9));
            lg1Var2.set(2, Integer.valueOf(su1Var.getInteger(10)));
            list2.add(lg1Var2);
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorMusicData", "addMusicItem " + item + ", songId size:" + this.f334754e.size() + ", musicList id size:" + arrayList.size() + ", curPlayPos:" + this.f334753d, null);
    }

    public final oh5.l b(String id6) {
        kotlin.jvm.internal.o.g(id6, "id");
        int i16 = 0;
        for (Object obj : this.f334755f) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            be beVar = (be) obj;
            if ((id6.length() > 0) && kotlin.jvm.internal.o.b(q.e(beVar.f334206a), id6)) {
                return new oh5.l(beVar, Integer.valueOf(i16));
            }
            i16 = i17;
        }
        return new oh5.l(null, -1);
    }

    public final oh5.l c(be musicItem, int i16) {
        kotlin.jvm.internal.o.g(musicItem, "musicItem");
        k(musicItem, i16);
        ArrayList arrayList = this.f334755f;
        if (arrayList == null || arrayList.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveAnchorMusicData", "musicList is empty!", null);
            return new oh5.l(null, -1);
        }
        int i17 = i16 + 1;
        int i18 = i17 < arrayList.size() ? i17 : 0;
        Object obj = arrayList.get(i18);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        be beVar = (be) obj;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorMusicData", "songId size:" + this.f334754e.size() + ", musicList id size:" + arrayList.size() + ", findNextMusicItem pos:" + i16 + ", nextPos:" + i18 + ", curPlayPos:" + this.f334753d + ",nextMusicItem:" + beVar, null);
        return new oh5.l(beVar, Integer.valueOf(i18));
    }

    public final be d() {
        int i16 = this.f334753d;
        if (i16 < 0) {
            return null;
        }
        ArrayList arrayList = this.f334755f;
        if (i16 < arrayList.size()) {
            return (be) arrayList.get(this.f334753d);
        }
        return null;
    }

    public final String e() {
        int i16 = this.f334753d;
        if (i16 < 0 || i16 >= this.f334754e.size()) {
            return "0";
        }
        lg1 lg1Var = (lg1) this.f334754e.get(this.f334753d);
        kotlin.jvm.internal.o.g(lg1Var, "<this>");
        boolean z16 = true;
        String string = lg1Var.getString(1);
        if (string != null && string.length() != 0) {
            z16 = false;
        }
        if (z16) {
            string = String.valueOf(lg1Var.getInteger(0));
        }
        return string == null ? "" : string;
    }

    public final sf1 f() {
        sf1 sf1Var = new sf1();
        sf1Var.set(1, new LinkedList(this.f334754e));
        return sf1Var;
    }

    public final LinkedList g(boolean z16) {
        int i16;
        int size = this.f334754e.size();
        int size2 = this.f334755f.size();
        int i17 = size - size2;
        if (i17 <= 0) {
            return new LinkedList();
        }
        if (!z16 && (i16 = this.f334751b) <= i17) {
            i17 = i16;
        }
        return new LinkedList(this.f334754e.subList(size2, i17 + size2));
    }

    public final boolean h(su1 su1Var) {
        Object next;
        Iterator it = this.f334754e.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (q.c(su1Var, (lg1) next)) {
                break;
            }
        }
        return next != null;
    }

    public final void i(be item, int i16) {
        kotlin.jvm.internal.o.g(item, "item");
        if (item.f334207b == 1) {
            item.f334207b = 2;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorMusicData", "pauseMusicItem " + item + " songId size:" + this.f334754e.size() + ", musicList id size:" + this.f334755f.size() + ", pos:" + i16 + ", curPlayPos:" + this.f334753d, null);
    }

    public final void j(be item, int i16) {
        kotlin.jvm.internal.o.g(item, "item");
        try {
            be beVarD = d();
            ArrayList arrayList = this.f334755f;
            Object obj = arrayList.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            be beVar = (be) obj;
            if (q.d(beVar.f334206a, item.f334206a)) {
                if (beVarD != null) {
                    beVarD.f334207b = 0;
                }
                beVar.f334207b = 1;
                this.f334753d = i16;
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorMusicData", "playMusicItem item:" + item + " songId size:" + this.f334754e.size() + ", musicList id size:" + arrayList.size() + ", pos:" + i16 + " oriMusicItem:" + beVarD + " newMusicItem:" + beVar + ", curPlayPos:" + this.f334753d, null);
        } catch (Exception e16) {
            j42.c.a(e16, "FinderLiveAnchorMusicData playMusicItem");
        }
    }

    public final void k(be beVar, int i16) {
        if (beVar != null) {
            beVar.f334207b = 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorMusicData", "resetMusicItem " + beVar + " songId size:" + this.f334754e.size() + ", musicList id size:" + this.f334755f.size() + ", pos:" + i16 + ", curPlayPos:" + this.f334753d, null);
    }

    public final void l(List list) {
        StringBuilder sb6 = new StringBuilder("savePrepareSongIdList size:");
        sb6.append(list != null ? Integer.valueOf(list.size()) : null);
        sb6.append(", curPlayPos:");
        sb6.append(this.f334753d);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorMusicData", sb6.toString(), null);
        if (list == null) {
            return;
        }
        this.f334752c = list;
    }

    public final void m(bg1 resp) {
        ArrayList arrayList;
        boolean z16;
        be beVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        try {
            LinkedList<su1> list = resp.getList(1);
            if (list != null) {
                arrayList = new ArrayList(ph5.d0.q(list, 10));
                for (su1 su1Var : list) {
                    kotlin.jvm.internal.o.d(su1Var);
                    arrayList.add(new be(su1Var, 0, 0, 0, false, 24, null));
                }
            } else {
                arrayList = null;
            }
            su1 su1Var2 = (arrayList == null || (beVar = (be) ph5.n0.X(arrayList)) == null) ? null : beVar.f334206a;
            String strE = e();
            ArrayList arrayList2 = this.f334755f;
            Iterator it = arrayList2.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (q.d(((be) it.next()).f334206a, su1Var2)) {
                        z16 = true;
                        break;
                    }
                } else {
                    z16 = false;
                    break;
                }
            }
            if (!z16 && arrayList != null) {
                arrayList2.addAll(arrayList);
                ArrayList<be> arrayList3 = new ArrayList();
                for (Object obj : arrayList2) {
                    if (q.f(((be) obj).f334206a)) {
                        arrayList3.add(obj);
                    }
                }
                for (be beVar2 : arrayList3) {
                    vj.k9 k9Var = (vj.k9) bv4.n0.c(vj.k9.class);
                    String string = beVar2.f334206a.getString(9);
                    if (string == null) {
                        string = "";
                    }
                    ((pa0.m4) k9Var).aa(string, true, false, new o(beVar2));
                }
            }
            StringBuilder sb6 = new StringBuilder();
            sb6.append("updateMusicInfo respMusicInfo.first songId:");
            sb6.append(su1Var2);
            sb6.append(", cur songId:");
            sb6.append(strE);
            sb6.append(", songIdExist:");
            sb6.append(z16);
            sb6.append(", curPlayPos:");
            sb6.append(this.f334753d);
            sb6.append(", size:");
            List list2 = this.f334754e;
            sb6.append(list2 != null ? Integer.valueOf(list2.size()) : null);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorMusicData", sb6.toString(), null);
            f334749n.a(arrayList2, "updateMusicInfo", false);
        } catch (Exception e16) {
            ah0.z.a(np2.b.f313277b, "updateMusicInfo", false, null, null, false, false, null, 124, null);
            j42.c.a(e16, "FinderLiveAnchorMusicData updateMusicInfo");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void n(java.lang.String r18, wq4.f12 r19) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.p.n(java.lang.String, wq4.f12):void");
    }
}
