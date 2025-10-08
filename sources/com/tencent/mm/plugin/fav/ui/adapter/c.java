package com.tencent.mm.plugin.fav.ui.adapter;

import android.content.Context;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.plugin.fav.ui.fa;
import com.tencent.mm.plugin.fav.ui.ha;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import gl.j3;
import iw1.c0;
import iw1.e0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;
import lt4.d0;
import tw4.e1;
import v55.y;
import vz1.d2;
import vz1.g4;
import vz1.k4;
import vz1.o1;
import vz1.p3;
import vz1.s3;
import w02.g0;
import w02.h;
import w02.i;
import w02.i0;
import w02.k;
import w02.l0;
import w02.m;
import w02.o;
import w02.p0;
import w02.q;
import w02.s;
import w02.s0;
import w02.t0;
import w02.u;
import w02.v0;
import w02.w;
import w02.x0;
import w02.z;
import w02.z0;
import wq4.bm0;
import wq4.tl0;
import wq4.vl0;
import x74.l;
import zz1.a0;
import zz1.v;

/* loaded from: classes13.dex */
public class c extends b {
    public static final boolean I = ((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_fav_click_xml_null_batch_get, true);

    /* renamed from: J */
    public static final boolean f94913J;
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public String E;
    public ListView F;
    public final FavoriteNormalAdapter$MusicPlayerListener G;
    public i H;

    /* renamed from: i */
    public boolean f94914i = false;

    /* renamed from: m */
    public List f94915m = new ArrayList();

    /* renamed from: n */
    public List f94916n = new ArrayList();

    /* renamed from: o */
    public final List f94917o = new LinkedList();

    /* renamed from: p */
    public List f94918p = new ArrayList();

    /* renamed from: q */
    public boolean f94919q = false;

    /* renamed from: r */
    public final Map f94920r;

    /* renamed from: s */
    public final List f94921s;

    /* renamed from: t */
    public final List f94922t;

    /* renamed from: u */
    public final List f94923u;

    /* renamed from: v */
    public final SparseArray f94924v;

    /* renamed from: w */
    public boolean f94925w;

    /* renamed from: x */
    public boolean f94926x;

    /* renamed from: y */
    public h f94927y;

    /* renamed from: z */
    public boolean f94928z;

    static {
        f94913J = ((oy1.e) ((e0) n0.c(e0.class))).sa(c0.clicfg_finder_collection_fav_switch, 1) == 1;
    }

    public c(Context context, fa faVar, boolean z16) {
        TreeMap treeMap = new TreeMap();
        this.f94920r = treeMap;
        this.f94921s = new ArrayList();
        this.f94922t = new LinkedList();
        this.f94923u = new LinkedList();
        SparseArray sparseArray = new SparseArray();
        this.f94924v = sparseArray;
        this.f94925w = false;
        this.f94926x = false;
        this.f94928z = false;
        this.A = false;
        this.B = false;
        this.E = "";
        FavoriteNormalAdapter$MusicPlayerListener favoriteNormalAdapter$MusicPlayerListener = new IListener<MusicPlayerEvent>(new WeakReference(this)) { // from class: com.tencent.mm.plugin.fav.ui.adapter.FavoriteNormalAdapter$MusicPlayerListener

            /* renamed from: p */
            public final WeakReference f94907p;

            public FavoriteNormalAdapter$MusicPlayerListener(WeakReference<c> weakReference) {
                super(b0.f50648d);
                this.f94907p = weakReference;
                this.__eventId = -1155728636;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                MusicPlayerEvent musicPlayerEvent = (MusicPlayerEvent) iEvent;
                c cVar = (c) this.f94907p.get();
                if (cVar == null || musicPlayerEvent == null) {
                    return false;
                }
                int i16 = musicPlayerEvent.f51857g.f213155a;
                if (i16 != 0 && i16 != 1 && i16 != 2 && i16 != 3) {
                    if (i16 == 4) {
                        m2.j("MicroMsg.FavoriteAdapter", "musicPlayerListener error", null);
                        if (cVar.f94925w) {
                            cVar.f94926x = true;
                            return false;
                        }
                        l lVar = l.f421331a;
                        cVar.notifyDataSetChanged();
                        return false;
                    }
                    if (i16 != 7) {
                        return false;
                    }
                }
                if (cVar.f94925w) {
                    cVar.f94926x = true;
                    return false;
                }
                cVar.notifyDataSetChanged();
                return false;
            }
        };
        this.G = favoriteNormalAdapter$MusicPlayerListener;
        this.H = null;
        this.f94909e = -1;
        sparseArray.put(1, new p0(faVar));
        sparseArray.put(2, new s(faVar));
        sparseArray.put(3, new z0(faVar));
        sparseArray.put(4, new x0(faVar));
        sparseArray.put(5, new v0(faVar));
        sparseArray.put(6, new u(faVar));
        sparseArray.put(7, new z(faVar));
        sparseArray.put(21, new w02.c0(faVar));
        sparseArray.put(8, new m(faVar));
        sparseArray.put(10, new g0(faVar));
        sparseArray.put(12, new w02.n0(faVar));
        sparseArray.put(15, new w02.n0(faVar));
        sparseArray.put(11, new w(faVar));
        sparseArray.put(14, new i0(faVar));
        sparseArray.put(16, new l0(faVar));
        sparseArray.put(17, new k(faVar));
        sparseArray.put(18, new w02.e0(faVar));
        sparseArray.put(20, new q(faVar));
        sparseArray.put(19, new w02.b(faVar));
        sparseArray.put(-2, new t0(faVar));
        sparseArray.put(33, new v0(faVar));
        sparseArray.put(32, new s0(faVar));
        sparseArray.put(24, new v0(faVar));
        if (f94913J) {
            sparseArray.put(34, new o(faVar));
        }
        if (z16 != this.f94928z) {
            this.f94928z = z16;
            if (z16) {
                treeMap.clear();
            }
        }
        if (!this.f94928z) {
            a();
        }
        c();
        notifyDataSetChanged();
        favoriteNormalAdapter$MusicPlayerListener.alive();
    }

    public static List g(List list, int i16, List list2) {
        ArrayList arrayList = new ArrayList();
        if (list2 == null) {
            return arrayList;
        }
        int i17 = 0;
        if (list != null && list.size() > 0) {
            arrayList.addAll(list);
            Long lValueOf = Long.valueOf(((d2) list.get(list.size() - 1)).field_localId);
            int i18 = 0;
            while (true) {
                if (i18 >= list2.size()) {
                    break;
                }
                if (lValueOf.equals(list2.get(i18))) {
                    i17 = i18 + 1;
                    break;
                }
                i18++;
            }
        }
        for (int i19 = i17; i19 < i17 + i16 && i19 < list2.size(); i19++) {
            d2 d2VarV = ((com.tencent.mm.plugin.fav.o) ((g4) n0.c(g4.class))).Ta().v(((Long) list2.get(i19)).longValue());
            if (d2VarV != null) {
                arrayList.add(d2VarV);
            }
        }
        return arrayList;
    }

    @Override // com.tencent.mm.plugin.fav.ui.adapter.b
    public void a() {
        if (m2.k()) {
            boolean z16 = x8.f182599a;
            c4.b(true);
        }
        if (n()) {
            m2.j("MicroMsg.FavoriteAdapter", "searching, do not load more data", null);
            return;
        }
        r4 r4Var = o1.f387406a;
        AtomicInteger atomicInteger = k4.f387368m;
        if (atomicInteger.get() > 0) {
            m2.s("MicroMsg.FavoriteAdapter", "want to load more data, but now doing batchget:%s", Integer.valueOf(atomicInteger.get()));
            return;
        }
        if (this.f94928z) {
            r(g(this.f94915m, 20, this.f94918p));
            this.f94914i = true;
            return;
        }
        try {
            m2.k();
            this.f94908d = o1.F0(this.f94908d, this.f94909e, 20);
        } catch (Exception e16) {
            m2.n("MicroMsg.FavoriteAdapter", e16, "", new Object[0]);
        }
    }

    @Override // com.tencent.mm.plugin.fav.ui.adapter.b
    public void c() {
        List listQ0;
        long j16;
        if (m2.k()) {
            boolean z16 = x8.f182599a;
            c4.b(true);
            n();
        }
        this.f94914i = false;
        List list = this.f94916n;
        List list2 = this.f94917o;
        if (list != null) {
            list.size();
            ((LinkedList) list2).size();
            list.clear();
        }
        if (n()) {
            List list3 = this.f94923u;
            List list4 = this.f94922t;
            List list5 = this.f94921s;
            m2.j("MicroMsg.FavoriteAdapter", "on reset data list, do search, searchStr:%s, tagStr:%s, searchTypes:%s", list4, list3, list5);
            if (list4 != null && ((LinkedList) list4).contains("::fail")) {
                ((com.tencent.mm.plugin.fav.o) ((g4) n0.c(g4.class))).getClass();
                if (i02.e.d()) {
                    try {
                        listQ0 = f02.f.q0(i02.e.f265980a.b().getAllObjects(da5.f.a(), "FavItemInfo", da5.f.f209626j.in(ph5.c0.i(3, 6, 11, 14, 16, 18))));
                        kotlin.jvm.internal.o.f(listQ0, "convert(...)");
                    } catch (Exception e16) {
                        m2.e("MicroMsg.FavItemInfoStorageKt", "Operation failed: " + e16.getMessage(), null);
                        listQ0 = ph5.p0.f327427d;
                    }
                } else {
                    d0 d0VarI = j3.E.i();
                    d0VarI.f300465d = j3.F.k(ph5.c0.i(3, 6, 11, 14, 16, 18));
                    listQ0 = d0VarI.a().k(i02.e.f265980a.a(), d2.class);
                }
                r(listQ0);
            } else if (list4 != null && ((LinkedList) list4).contains("::del")) {
                if (!this.B) {
                    ((com.tencent.mm.plugin.fav.o) ((g4) n0.c(g4.class))).Pa().b();
                }
                this.F.getContext();
                this.B = true;
            } else if (list5 == null || ((ArrayList) list5).size() == 1) {
                ArrayList arrayListO = o1.O(list4, list3, (list5 != null ? (Integer) ((ArrayList) list5).get(0) : null).intValue(), list2, this.f94910f, this.f94911g);
                ArrayList arrayList = new ArrayList();
                Iterator it = arrayListO.iterator();
                while (it.hasNext()) {
                    arrayList.add((d2) ((j3) it.next()));
                }
                r(arrayList);
            } else {
                r(o1.P(list4, list3, list5, list2, this.f94910f, this.f94911g));
            }
            List list6 = this.f94916n;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10649, Integer.valueOf(list6 != null ? list6.size() : 0));
        } else {
            m2.j("MicroMsg.FavoriteAdapter", "on reset data list, last update time is %d, type is %d", Long.valueOf(this.f94908d), Integer.valueOf(this.f94909e));
            if (this.f94928z) {
                q(0);
                List listY2 = ((com.tencent.mm.plugin.fav.o) ((g4) n0.c(g4.class))).Ta().Y2();
                this.f94918p = listY2;
                r(g(null, 20, listY2));
            } else {
                o();
                if (this.f94908d == 0 || this.f94916n.size() >= 20) {
                    j16 = 0;
                } else {
                    j16 = 0;
                    boolean zZ0 = ((com.tencent.mm.plugin.fav.o) ((g4) n0.c(g4.class))).Ta().Z0(this.f94908d, this.f94909e, list2, this.f94910f, this.f94911g);
                    m2.j("MicroMsg.FavoriteAdapter", "resetDataList() after setTempFavItem size:%s, hasShowAllValidItem:%s", Integer.valueOf(this.f94916n.size()), Boolean.valueOf(zZ0));
                    if (!zZ0) {
                        this.f94908d = 0L;
                        o();
                    }
                }
                List list7 = this.f94916n;
                if (list7 != null && this.f94908d == j16 && list7.size() > 0) {
                    List list8 = this.f94916n;
                    this.f94908d = ((d2) list8.get(list8.size() - 1)).field_updateTime;
                }
            }
        }
        if (this.f94916n == null) {
            m2.s("MicroMsg.FavoriteAdapter", "reset data list fail, get null list, new empty one", null);
            r(new ArrayList());
        }
        if (!this.f94928z) {
            if (n() || this.f94916n.size() >= 20) {
                this.f94916n.size();
            } else if (!((com.tencent.mm.plugin.fav.o) ((g4) n0.c(g4.class))).Ta().l1(this.f94908d, this.f94909e)) {
                a();
            }
        }
        this.f94914i = true;
        this.f94916n.size();
    }

    public void d(List list, List list2, List list3) {
        q(0);
        List list4 = this.f94921s;
        ((ArrayList) list4).clear();
        if (list != null) {
            ((ArrayList) list4).addAll(list);
            if (!list.isEmpty()) {
                q(2);
            }
        }
        List list5 = this.f94922t;
        ((LinkedList) list5).clear();
        if (list2 != null) {
            ((LinkedList) list5).addAll(list2);
            if (!list2.isEmpty()) {
                q(3);
            }
        }
        List list6 = this.f94923u;
        ((LinkedList) list6).clear();
        if (list3 != null) {
            ((LinkedList) list6).addAll(list3);
            if (!list3.isEmpty()) {
                q(1);
            }
        }
        c();
    }

    public void f(boolean z16, d2 d2Var) {
        d2 d2VarV;
        if (z16 == this.f94919q) {
            return;
        }
        this.f94919q = z16;
        if (z16) {
            Map map = this.f94920r;
            ((TreeMap) map).clear();
            if (d2Var != null && (d2VarV = ((com.tencent.mm.plugin.fav.o) ((g4) n0.c(g4.class))).Ta().v(d2Var.field_localId)) != null) {
                if (d2Var.f387299u1) {
                    ((TreeMap) map).put(d2Var.f387301w1, d2Var);
                } else {
                    ((TreeMap) map).put(x8.f1(Long.valueOf(d2VarV.field_localId)), d2VarV);
                }
            }
        }
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return n() ? this.f94915m.size() + 1 : this.f94915m.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0029 A[FALL_THROUGH, RETURN] */
    @Override // android.widget.BaseAdapter, android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int getItemViewType(int r4) {
        /*
            r3 = this;
            vz1.d2 r4 = r3.getItem(r4)
            int r4 = r4.field_type
            switch(r4) {
                case 1: goto L29;
                case 2: goto L29;
                case 3: goto L29;
                case 4: goto L29;
                case 5: goto L29;
                case 6: goto L29;
                case 7: goto L29;
                case 8: goto L29;
                default: goto L9;
            }
        L9:
            switch(r4) {
                case 10: goto L29;
                case 11: goto L29;
                case 12: goto L29;
                default: goto Lc;
            }
        Lc:
            switch(r4) {
                case 14: goto L29;
                case 15: goto L29;
                case 16: goto L29;
                case 17: goto L29;
                case 18: goto L29;
                case 19: goto L29;
                case 20: goto L29;
                case 21: goto L29;
                default: goto Lf;
            }
        Lf:
            r0 = -2
            switch(r4) {
                case 32: goto L29;
                case 33: goto L29;
                case 34: goto L23;
                default: goto L13;
            }
        L13:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r1 = "MicroMsg.FavoriteAdapter"
            java.lang.String r2 = "get item view type unknown, %d"
            com.tencent.mm.sdk.platformtools.m2.s(r1, r2, r4)
            return r0
        L23:
            boolean r1 = com.tencent.mm.plugin.fav.ui.adapter.c.f94913J
            if (r1 == 0) goto L28
            return r4
        L28:
            return r0
        L29:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.fav.ui.adapter.c.getItemViewType(int):int");
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        bm0 bm0Var;
        if (i16 == getCount() - 1 && n()) {
            return LayoutInflater.from(a3.f181960a).inflate(R.layout.ab4, (ViewGroup) null);
        }
        d2 item = getItem(i16);
        if (7 == item.field_type) {
            tl0 tl0Var = item.field_favProto;
            if (kotlin.jvm.internal.o.b("wx5aa333606550dfd5", (tl0Var == null || (bm0Var = tl0Var.f410836d) == null) ? "" : bm0Var.f395719w)) {
                item.field_type = 21;
            } else {
                if (((oy1.e) ((e0) n0.c(e0.class))).ya(iw1.d0.clicfg_new_music_type_flag, y.RepairerConfig_Mv_CardDownLevel_Int, 0) == 1) {
                    item.field_type = 5;
                } else {
                    item.field_type = 7;
                }
            }
        }
        SparseArray sparseArray = this.f94924v;
        w02.c cVar = (w02.c) sparseArray.get(item.field_type);
        if (cVar != null) {
            cVar.f388130e = this.H;
        }
        if (cVar == null) {
            m2.s("MicroMsg.FavoriteAdapter", "unknown type %d, use unknown item creator", Integer.valueOf(item.field_type));
            w02.c cVar2 = (w02.c) sparseArray.get(-2);
            a aVar = this.f94912h;
            if (aVar != null) {
                ((ha) aVar).f95502a.f94739s.a(true);
            }
            return cVar2.d(view, viewGroup, item);
        }
        cVar.f388129d.f388157b = n();
        long j16 = this.f94908d;
        w02.f fVar = cVar.f388129d;
        fVar.f388156a = j16;
        fVar.f388158c = this.f94919q;
        fVar.f388159d = this.f94920r;
        fVar.f388160e = this.f94927y;
        fVar.f388161f = this.f94928z;
        m2.k();
        return cVar.d(view, viewGroup, item);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 36;
    }

    @Override // android.widget.Adapter
    /* renamed from: h */
    public d2 getItem(int i16) {
        if (i16 >= 0 && i16 < this.f94915m.size()) {
            return (d2) this.f94915m.get(i16);
        }
        m2.e("MicroMsg.FavoriteAdapter", "get item, but position error", null);
        return new d2();
    }

    @Override // com.tencent.mm.plugin.fav.ui.adapter.b, android.widget.BaseAdapter, android.widget.Adapter
    public boolean isEmpty() {
        return this.f94915m.isEmpty();
    }

    public List j(boolean z16) {
        LinkedList linkedList = new LinkedList();
        Map map = this.f94920r;
        for (d2 d2Var : ((TreeMap) map).values()) {
            if (d2Var != null) {
                linkedList.add(d2Var);
            }
        }
        if (z16) {
            ((TreeMap) map).clear();
        }
        return linkedList;
    }

    public int k() {
        return ((TreeMap) this.f94920r).size();
    }

    public long l() {
        long j16 = 0;
        for (d2 d2Var : ((TreeMap) this.f94920r).values()) {
            if (d2Var != null) {
                j16 += d2Var.field_datatotalsize;
            }
        }
        return j16;
    }

    public void m(View view, int i16, d2 d2Var) {
        if (d2Var == null) {
            m2.s("MicroMsg.FavoriteAdapter", "goFavDetail() favItemInfo is null", null);
            return;
        }
        if (!d2Var.f387299u1 || d2Var.f387300v1 == null) {
            m2.s("MicroMsg.FavoriteAdapter", "goFavDetail() originInfo not exist", null);
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        d2 d2Var2 = d2Var.f387300v1;
        String str = d2Var2.field_id + "_" + (System.currentTimeMillis() / 1000);
        LinkedList linkedList = d2Var2.field_tagProto.f402530e;
        if (!x8.L0(linkedList)) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                sb6.append((String) it.next());
                sb6.append(";");
            }
        }
        vl0 vl0Var = new vl0();
        vl0Var.f412605d = this.C;
        vl0Var.f412606e = this.D;
        vl0Var.f412609h = this.E;
        vl0Var.f412608g = str;
        vl0Var.f412610i = sb6.toString();
        Context context = view != null ? view.getContext() : a3.f181960a;
        d2Var.f387300v1.f387302x1 = d2Var.f387302x1;
        ((b12.i) ((s3) n0.c(s3.class))).aa(context, d2Var.f387300v1, vl0Var);
        int i17 = d2Var.f387300v1.field_type;
    }

    public boolean n() {
        return (this.f94922t.isEmpty() && this.f94923u.isEmpty() && this.f94921s.isEmpty()) ? false : true;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        List list;
        if (m2.k()) {
            boolean z16 = x8.f182599a;
            c4.b(true);
        }
        if (this.f94914i) {
            if (this.f94928z && (list = this.f94916n) != null && this.f94915m != null && list.size() == this.f94915m.size()) {
                this.A = true;
            }
            List list2 = this.f94915m;
            this.f94915m = this.f94916n;
            this.f94916n = list2;
            this.f94914i = false;
        }
        List list3 = this.f94915m;
        if (list3 != null) {
            list3.size();
        }
        super.notifyDataSetChanged();
    }

    public final void o() {
        List listN4;
        long j16 = this.f94908d;
        int i16 = this.f94909e;
        List list = this.f94917o;
        Set set = this.f94910f;
        p3 p3Var = this.f94911g;
        r4 r4Var = o1.f387406a;
        if (m2.k()) {
            Objects.toString(list);
            Objects.toString(set);
            Objects.toString(p3Var);
        }
        if (((com.tencent.mm.plugin.fav.o) ((g4) n0.c(g4.class))).Ta() == null) {
            listN4 = null;
            m2.e("MicroMsg.Fav.FavApiLogic", "getItemList error, getFavItemInfoStorage null.", null);
        } else {
            listN4 = j16 == 0 ? ((com.tencent.mm.plugin.fav.o) ((g4) n0.c(g4.class))).Ta().N4(i16, 20, list, set, p3Var) : ((com.tencent.mm.plugin.fav.o) ((g4) n0.c(g4.class))).Ta().l5(j16, i16, list, set, p3Var);
        }
        r(listN4);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        String str;
        w02.g gVar = (w02.g) view.getTag();
        if (gVar == null) {
            m2.s("MicroMsg.FavoriteAdapter", "on item click, holder is null", null);
            return;
        }
        d2 d2Var = gVar.f388165a;
        if (d2Var == null) {
            m2.s("MicroMsg.FavoriteAdapter", "on item click, info is null", null);
            return;
        }
        if (this.f94919q || this.f94928z) {
            if (gVar.f388170f.isChecked() || ((TreeMap) this.f94920r).size() < 30) {
                gVar.f388170f.setChecked(!r10.isChecked());
                return;
            } else {
                m2.s("MicroMsg.FavoriteAdapter", "call select item, match max select count %d", 30);
                Context context = a3.f181960a;
                e1.S(context, context.getResources().getString(R.string.cbh, 30));
                return;
            }
        }
        w02.c cVar = (w02.c) this.f94924v.get(d2Var.field_type);
        if (cVar != null) {
            StringBuilder sb6 = new StringBuilder();
            d2 d2Var2 = gVar.f388165a;
            String str2 = d2Var2.field_id + "_" + (System.currentTimeMillis() / 1000);
            LinkedList linkedList = d2Var2.field_tagProto.f402530e;
            if (!x8.L0(linkedList)) {
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    sb6.append((String) it.next());
                    sb6.append(";");
                }
            }
            vl0 vl0Var = new vl0();
            vl0Var.f412605d = this.C;
            vl0Var.f412606e = this.D;
            ListView listView = this.F;
            if (listView != null) {
                vl0Var.f412607f = i16 - listView.getHeaderViewsCount();
            } else {
                vl0Var.f412607f = i16;
            }
            vl0Var.f412609h = this.E;
            vl0Var.f412608g = str2;
            vl0Var.f412610i = sb6.toString();
            cVar.e(view, vl0Var);
            m2.j("MicroMsg.FavoriteAdapter", "[onItemClick] info id = " + d2Var2.field_id + ", info type = " + d2Var2.field_type, null);
            if (I && ((str = d2Var2.field_xml) == null || x8.K0(str))) {
                m2.j("MicroMsg.FavoriteAdapter", "do click retry fav xml", null);
                LinkedList linkedList2 = new LinkedList();
                linkedList2.add(Integer.valueOf(d2Var2.field_id));
                a0 a0Var = (a0) ((com.tencent.mm.plugin.fav.o) ((g4) n0.c(g4.class))).ob();
                us4.i.d(a0Var.L3(), null, new v(a0Var, linkedList2, new c$$a(), null), 1, null);
            }
            int i17 = gVar.f388165a.field_type;
        }
    }

    public int p(long j16, String str) {
        boolean z16;
        d2 d2VarV = ((com.tencent.mm.plugin.fav.o) ((g4) n0.c(g4.class))).Ta().v(j16);
        if (d2VarV == null) {
            return -1;
        }
        Map map = this.f94920r;
        if (((TreeMap) map).size() >= 30) {
            m2.s("MicroMsg.FavoriteAdapter", "call select item, match max select count %d", 30);
            Context context = a3.f181960a;
            e1.S(context, context.getResources().getString(R.string.cbh, 30));
            return -1;
        }
        int i16 = 0;
        if (x8.K0(str)) {
            d2Var = d2VarV;
            z16 = false;
        } else {
            for (d2 d2Var : this.f94915m) {
                if (x8.D0(d2Var.f387301w1, str)) {
                    d2Var.f387300v1 = d2VarV;
                    z16 = true;
                    break;
                }
            }
            d2Var = d2VarV;
            z16 = false;
        }
        if (z16) {
            ((TreeMap) map).put(str, d2Var);
        } else {
            ((TreeMap) map).put(x8.f1(Long.valueOf(j16)), d2Var);
        }
        long j17 = d2Var.field_updateTime;
        if (j17 < this.f94908d) {
            this.f94908d = j17;
            c();
            for (d2 d2Var2 : this.f94916n) {
                if (x8.K0(str)) {
                    if (d2Var2.field_localId == j16) {
                        notifyDataSetChanged();
                        return i16;
                    }
                } else if (d2Var2.field_localId == j16 && x8.D0(str, d2Var2.f387301w1)) {
                    notifyDataSetChanged();
                    return i16;
                }
                i16++;
            }
            notifyDataSetChanged();
        } else {
            for (d2 d2Var3 : this.f94915m) {
                if (x8.K0(str)) {
                    if (d2Var3.field_localId == j16) {
                        notifyDataSetChanged();
                        return i16;
                    }
                } else if (d2Var3.field_localId == j16 && x8.D0(str, d2Var3.f387301w1)) {
                    notifyDataSetChanged();
                    return i16;
                }
                i16++;
            }
        }
        return -1;
    }

    public void q(int i16) {
        int i17 = this.D;
        if (i16 == 0) {
            this.D = 0;
        } else if (i17 == 0) {
            this.D = i16;
        } else if (i17 != i16) {
            this.D = 4;
        }
    }

    public final void r(List list) {
        if (m2.k()) {
            boolean z16 = x8.f182599a;
            c4.b(true);
            list.size();
        }
        if (!f94913J) {
            try {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((d2) it.next()).field_type == 34) {
                        it.remove();
                    }
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.FavoriteAdapter", e16.getMessage(), null);
            }
        }
        this.f94916n = list;
    }
}
