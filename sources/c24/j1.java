package c24;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import nt0.kc;

/* loaded from: classes4.dex */
public class j1 extends l implements com.tencent.mm.modelbase.u0 {

    /* renamed from: e, reason: collision with root package name */
    public final String f19171e;

    /* renamed from: f, reason: collision with root package name */
    public final h f19172f;

    /* renamed from: g, reason: collision with root package name */
    public final Map f19173g;

    /* renamed from: h, reason: collision with root package name */
    public final String f19174h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f19175i;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f19176m;

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f19177n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f19178o;

    /* renamed from: p, reason: collision with root package name */
    public int f19179p;

    /* renamed from: q, reason: collision with root package name */
    public int f19180q;

    /* renamed from: r, reason: collision with root package name */
    public int f19181r;

    /* renamed from: s, reason: collision with root package name */
    public int f19182s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f19183t;

    /* renamed from: u, reason: collision with root package name */
    public final ArrayList f19184u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f19185v;

    /* renamed from: w, reason: collision with root package name */
    public final di5.r f19186w;

    public j1(String username, List dates, h galleryUserCallback, Map storyFilterList, int i16) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(dates, "dates");
        kotlin.jvm.internal.o.g(galleryUserCallback, "galleryUserCallback");
        kotlin.jvm.internal.o.g(storyFilterList, "storyFilterList");
        this.f19171e = username;
        this.f19172f = galleryUserCallback;
        this.f19173g = storyFilterList;
        this.f19174h = "MicroMsg.SelfHistoryGalleryPresenter";
        this.f19175i = new ArrayList();
        this.f19176m = new ArrayList();
        this.f19177n = new LinkedList();
        this.f19179p = -1;
        this.f19180q = -1;
        this.f19181r = -1;
        this.f19182s = -1;
        this.f19183t = ah0.v.y(i16, 4);
        ArrayList arrayList = new ArrayList();
        this.f19184u = arrayList;
        this.f19186w = new i1(this);
        arrayList.addAll(dates);
        ((j24.a1) galleryUserCallback).i(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            m2.j(this.f19174h, "LogStory: " + str, null);
            this.f19175i.add(new ArrayList());
            this.f19176m.add(new i(str));
        }
        x14.l.f419421d.a(this.f19186w);
        rg0.j1.n().f345592b.a(764, this);
        rg0.j1.n().f345592b.a(u51.z.CTRL_INDEX, this);
        this.f19185v = s14.f.f351463b.f();
    }

    @Override // c24.l
    public void a(int i16, int i17) {
        this.f19179p = -1;
        this.f19180q = -1;
        rg0.j1.n().f345592b.c(764);
    }

    @Override // c24.l
    public void b(int i16) {
        v14.w.f377876t.l().post(new r0(this, i16));
    }

    @Override // c24.l
    public void c(int i16, int i17) {
        m2.j(this.f19174h, "LogStory: deleteItem " + i16, null);
        if (i16 < 0 || i16 >= this.f19184u.size() || i17 < 0 || i17 >= ((ArrayList) this.f19175i.get(i16)).size()) {
            return;
        }
        v14.w.f377876t.l().post(new t0(this, i16, i17));
    }

    @Override // c24.l
    public void d() {
        x14.l.f419421d.j(this.f19186w);
        rg0.j1.n().f345592b.s(u51.z.CTRL_INDEX, this);
        rg0.j1.n().f345592b.s(764, this);
    }

    @Override // c24.l
    public void e(int i16) {
    }

    @Override // c24.l
    public void f() throws Throwable {
        Throwable th6;
        boolean z16;
        ArrayList arrayList = this.f19184u;
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            ArrayList arrayList2 = this.f19176m;
            Throwable th7 = null;
            if (zHasNext) {
                Object next = it.next();
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                ((i) arrayList2.get(i16)).f19165a = 1;
                i16 = i17;
            } else {
                Iterator it5 = arrayList.iterator();
                int i18 = 0;
                while (true) {
                    boolean zHasNext2 = it5.hasNext();
                    ArrayList arrayList3 = this.f19175i;
                    if (!zHasNext2) {
                        if (arrayList.size() > 0) {
                            this.f19177n.add(ph5.n0.V(arrayList));
                            n();
                        }
                        int i19 = 0;
                        for (Object obj : arrayList) {
                            int i26 = i19 + 1;
                            if (i19 < 0) {
                                ph5.c0.p();
                                throw null;
                            }
                            Object obj2 = arrayList.get(i19);
                            kotlin.jvm.internal.o.f(obj2, "get(...)");
                            Object obj3 = arrayList3.get(i19);
                            kotlin.jvm.internal.o.f(obj3, "get(...)");
                            o((String) obj2, (List) obj3);
                            i19 = i26;
                        }
                        return;
                    }
                    Object next2 = it5.next();
                    int i27 = i18 + 1;
                    if (i18 < 0) {
                        Throwable th8 = th7;
                        ph5.c0.p();
                        throw th8;
                    }
                    Object obj4 = arrayList.get(i18);
                    kotlin.jvm.internal.o.f(obj4, "get(...)");
                    String str = (String) obj4;
                    Object obj5 = arrayList3.get(i18);
                    kotlin.jvm.internal.o.f(obj5, "get(...)");
                    ArrayList arrayList4 = (ArrayList) obj5;
                    Object obj6 = arrayList2.get(i18);
                    kotlin.jvm.internal.o.f(obj6, "get(...)");
                    i iVar = (i) obj6;
                    k kVar = l.f19189d;
                    boolean z17 = this.f19183t;
                    String str2 = this.f19171e;
                    String str3 = this.f19174h;
                    if (z17) {
                        ArrayList arrayListB = kVar.b(str2, str);
                        ArrayList arrayList5 = new ArrayList();
                        Iterator it6 = arrayListB.iterator();
                        while (it6.hasNext()) {
                            Object next3 = it6.next();
                            z14.f fVar = (z14.f) next3;
                            ArrayList arrayList6 = (ArrayList) this.f19173g.get(str);
                            ArrayList arrayList7 = arrayList4;
                            if (arrayList6 != null ? arrayList6.contains(Long.valueOf(fVar.f441068d)) : true) {
                                arrayList5.add(next3);
                            }
                            arrayList4 = arrayList7;
                        }
                        ArrayList arrayList8 = arrayList4;
                        if (!arrayList5.isEmpty()) {
                            arrayList8.addAll(arrayList5);
                            iVar.f19165a = 2;
                            m2.j(str3, "LogStory: preload Db with filter data " + arrayList5.size(), null);
                            th6 = null;
                        } else {
                            th6 = null;
                        }
                        z16 = true;
                    } else {
                        e24.h hVarX0 = v14.w.f377876t.h().x0(str);
                        int i28 = hVarX0 != null ? hVarX0.field_count : 0;
                        m2.j(str3, "LogStory: preloadForDate " + str + " historyCount " + i28, null);
                        ArrayList arrayListB2 = kVar.b(str2, str);
                        if (arrayListB2.size() > 0) {
                            arrayList4.addAll(arrayListB2);
                            if (arrayListB2.size() == i28) {
                                iVar.f19165a = 2;
                                z16 = true;
                            } else {
                                z16 = true;
                                iVar.f19165a = 1;
                            }
                            th6 = null;
                            m2.j(str3, "LogStory: preload Db data " + arrayListB2.size(), null);
                        } else {
                            th6 = null;
                            z16 = true;
                            if (i28 != 0) {
                                iVar.f19165a = 1;
                                m2.j(str3, "LogStory: initLoad Sync data", null);
                            }
                        }
                    }
                    i18 = i27;
                    th7 = th6;
                }
            }
        }
    }

    @Override // c24.l
    public void g(int i16) {
    }

    @Override // c24.l
    public void h(int i16, int i17, boolean z16) {
        if (i16 == 3) {
            if (!z16) {
                v14.w.f377876t.l().post(new b1(this));
            } else if (i17 == 0) {
                v14.w.f377876t.l().post(new g1(this));
            } else {
                if (i17 != 1) {
                    return;
                }
                v14.w.f377876t.l().post(new b1(this));
            }
        }
    }

    @Override // c24.l
    public void i(int i16, int i17) {
        this.f19181r = i16;
        this.f19182s = i17;
        v14.w.f377876t.l().post(new x0(this, i16));
    }

    @Override // c24.l
    public void j() {
    }

    @Override // c24.l
    public void k() {
    }

    @Override // c24.l
    public void l(int i16, int i17, boolean z16, e24.j jVar) {
        String str = this.f19174h;
        m2.j(str, "LogStory: setFavorite " + i17, null);
        if (i16 < 0 || i16 >= this.f19184u.size() || i17 < 0) {
            return;
        }
        ArrayList arrayList = this.f19175i;
        if (i17 < ((ArrayList) arrayList.get(i16)).size()) {
            boolean z17 = !z16;
            Object obj = ((ArrayList) arrayList.get(i16)).get(i17);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            z14.f fVar = (z14.f) obj;
            m2.j(str, "LogStory: setFavorite storyinfo " + fVar + " localid " + fVar.f441069e.f441075a + " targetFavorite:" + z17, null);
            e24.j jVarR0 = v14.w.f377876t.i().R0((int) fVar.f441065a.systemRowid);
            if (jVarR0 != null) {
                if (z17) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1045L, 0L, 1L);
                } else {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1045L, 1L, 1L);
                }
                d24.d.f(d24.d.f207627a, z17 ? 1L : 2L, String.valueOf(jVarR0.field_storyID), 2L, 0L, 0L, 16, null);
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                arrayList2.add(Long.valueOf(jVarR0.field_storyID));
                arrayList3.add(Integer.valueOf((int) jVarR0.systemRowid));
                v14.e0.f377849a.d(arrayList2, arrayList3, z17);
            }
        }
    }

    @Override // c24.l
    public void m(int i16, int i17, boolean z16) {
        String str = this.f19174h;
        m2.j(str, "LogStory: setPrivacy row:" + i16 + " column:" + i17, null);
        if (i16 < 0 || i16 >= this.f19184u.size() || i17 < 0) {
            return;
        }
        ArrayList arrayList = this.f19175i;
        if (i17 < ((ArrayList) arrayList.get(i16)).size()) {
            boolean z17 = !z16;
            Object obj = ((ArrayList) arrayList.get(i16)).get(i17);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            z14.f fVar = (z14.f) obj;
            m2.j(str, "LogStory: setPrivacy storyinfo " + fVar + " targetPrivacy:" + z17, null);
            e24.j jVarR0 = v14.w.f377876t.i().R0((int) fVar.f441065a.systemRowid);
            if (jVarR0 != null) {
                if (z17) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1045L, 2L, 1L);
                } else {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1045L, 3L, 1L);
                }
                d24.d.f(d24.d.f207627a, z17 ? 3L : 4L, String.valueOf(jVarR0.field_storyID), 2L, 0L, 0L, 16, null);
                long j16 = jVarR0.field_storyID;
                int i18 = (int) jVarR0.systemRowid;
                boolean zI0 = jVarR0.I0();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(Integer.valueOf(i18));
                arrayList2.add(new w14.q(j16, 4, z17 ? 1 : 0, zI0));
                rg0.j1.n().f345592b.g(new w14.e(arrayList2, arrayList3));
            }
        }
    }

    public final void n() {
        if (this.f19178o) {
            return;
        }
        LinkedList linkedList = this.f19177n;
        if (linkedList.size() <= 0) {
            return;
        }
        Object obj = linkedList.get(0);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        String str = (String) obj;
        int iIndexOf = this.f19184u.indexOf(str);
        ArrayList arrayList = this.f19176m;
        if (iIndexOf >= 0 && iIndexOf < arrayList.size()) {
            m2.j(this.f19174h, "LogStory: loadRemoteForDate ".concat(str), null);
            if (((i) arrayList.get(iIndexOf)).f19165a != 2) {
                rg0.j1.n().f345592b.g(new w14.c(this.f19171e, 0L, str));
                this.f19178o = true;
            } else {
                linkedList.remove(0);
                n();
            }
        }
    }

    public final void o(String str, List list) {
        int iIndexOf = this.f19184u.indexOf(str);
        if (list.isEmpty()) {
            ah0.v.V(new u0(this, iIndexOf));
        } else {
            ah0.v.V(new v0(this, iIndexOf, list));
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 scene) {
        w14.e eVar;
        w14.a aVarK;
        kotlin.jvm.internal.o.g(scene, "scene");
        String str2 = this.f19174h;
        m2.j(str2, "LogStory: " + i16 + ' ' + i17 + ' ' + str, null);
        if (scene instanceof w14.c) {
            String str3 = ((w14.c) scene).f388410d;
            String str4 = this.f19171e;
            if (x8.D0(str3, str4)) {
                String str5 = (String) this.f19177n.poll();
                ArrayList arrayList = this.f19184u;
                int iIndexOf = arrayList.indexOf(str5);
                ArrayList arrayList2 = this.f19176m;
                if (iIndexOf >= 0 && iIndexOf < arrayList2.size()) {
                    this.f19178o = false;
                    ((i) arrayList2.get(iIndexOf)).f19165a = 2;
                    m2.j(str2, "LogStory: updateUserGalleryItemsFromDb " + iIndexOf, null);
                    Object obj = arrayList.get(iIndexOf);
                    kotlin.jvm.internal.o.f(obj, "get(...)");
                    String str6 = (String) obj;
                    Object obj2 = this.f19175i.get(iIndexOf);
                    kotlin.jvm.internal.o.f(obj2, "get(...)");
                    ArrayList arrayList3 = (ArrayList) obj2;
                    ArrayList arrayListB = l.f19189d.b(str4, str6);
                    arrayList3.clear();
                    arrayList3.addAll(arrayListB);
                    m2.j(str2, "LogStory: db data " + str6 + ' ' + arrayList3.size(), null);
                    o(str6, arrayList3);
                    n();
                    return;
                }
                return;
            }
        }
        if (!(scene instanceof w14.e) || (aVarK = (eVar = (w14.e) scene).K()) == null) {
            return;
        }
        boolean z16 = aVarK instanceof w14.p;
        List list = eVar.f388426e;
        if (z16) {
            if (i17 == 0) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    v14.e0.f377849a.a(((Number) it.next()).intValue());
                }
            }
            ah0.v.V(new w0(i17 == 0, this));
            return;
        }
        if (aVarK instanceof w14.q) {
            m2.j(str2, "onSceneEnd MMSTORY_OBJ_OP_VISIBILITY_TYPE errType:" + i16 + ", errcode:" + i17, null);
            if (i17 == 0) {
                Iterator it5 = list.iterator();
                while (it5.hasNext()) {
                    int iIntValue = ((Number) it5.next()).intValue();
                    w14.q qVar = (w14.q) aVarK;
                    e24.l lVarI = v14.w.f377876t.i();
                    e24.j jVarR0 = lVarI.R0(iIntValue);
                    if (jVarR0 != null) {
                        if (qVar.f388455c == 1) {
                            jVarR0.y0(4);
                        } else {
                            jVarR0.J0(4);
                        }
                        lVarI.replace(jVarR0);
                    }
                }
                w14.q qVar2 = (w14.q) aVarK;
                if (qVar2.f388455c == 1 && !qVar2.f388456d) {
                    z = true;
                }
                ah0.v.V(new z0(this, z));
                return;
            }
            return;
        }
        if (aVarK instanceof w14.o) {
            if (i17 != 0) {
                if (i17 == 324) {
                    ah0.v.V(new y0(this, ((w14.o) aVarK).f388454c == 1, false));
                    return;
                }
                return;
            }
            Iterator it6 = list.iterator();
            while (it6.hasNext()) {
                int iIntValue2 = ((Number) it6.next()).intValue();
                StringBuilder sb6 = new StringBuilder("onSceneEnd update story favorite: errType ");
                sb6.append(i16);
                sb6.append(", errcode ");
                sb6.append(i17);
                sb6.append(", localId ");
                sb6.append(iIntValue2);
                sb6.append(", favorite:");
                int i18 = ((w14.o) aVarK).f388454c;
                sb6.append(i18);
                m2.j(str2, sb6.toString(), null);
                e24.l lVarI2 = v14.w.f377876t.i();
                e24.j jVarR02 = lVarI2.R0(iIntValue2);
                if (jVarR02 != null) {
                    if (i18 == 1) {
                        jVarR02.y0(8);
                        jVarR02.field_favoriteTime = kc.e();
                    } else {
                        jVarR02.J0(8);
                        jVarR02.field_favoriteTime = 0;
                    }
                    lVarI2.replace(jVarR02);
                }
            }
            ah0.v.V(new y0(this, ((w14.o) aVarK).f388454c == 1, true));
        }
    }
}
