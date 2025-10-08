package com.tencent.mm.plugin.finder.extension.reddot;

import android.content.Context;
import android.database.Cursor;
import android.os.SystemClock;
import android.util.SparseArray;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.fa0;
import com.tencent.mm.plugin.finder.storage.g20;
import com.tencent.mm.plugin.finder.storage.ma0;
import com.tencent.mm.plugin.finder.storage.oc0;
import com.tencent.mm.ui.base.preference.Preference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import nt0.kc;
import org.json.JSONObject;
import wq4.a14;
import wq4.bn3;
import wq4.cn3;
import wq4.d47;
import wq4.dl2;
import wq4.el2;
import wq4.kr2;
import wq4.lk2;
import wq4.ol;
import wq4.pk2;
import wq4.s14;
import wq4.u50;
import wq4.v14;

/* loaded from: classes9.dex */
public final class r4 implements da, fa {
    public static final m3 H;
    public static final oh5.g I;

    /* renamed from: J */
    public static final Map f100023J;
    public static final oh5.g K;
    public static final Set L;
    public float A;
    public final oh5.g B;
    public final oh5.g C;
    public final oh5.g D;
    public final oh5.g E;
    public final oh5.g F;
    public final oh5.g G;

    /* renamed from: a */
    public final pp2.z8 f100024a;

    /* renamed from: b */
    public final z4 f100025b;

    /* renamed from: c */
    public final boolean f100026c;

    /* renamed from: d */
    public final oh5.g f100027d;

    /* renamed from: e */
    public final oh5.g f100028e;

    /* renamed from: f */
    public final oh5.g f100029f;

    /* renamed from: g */
    public volatile boolean f100030g;

    /* renamed from: h */
    public boolean f100031h;

    /* renamed from: i */
    public boolean f100032i;

    /* renamed from: j */
    public HashMap f100033j;

    /* renamed from: k */
    public p3 f100034k;

    /* renamed from: l */
    public boolean f100035l;

    /* renamed from: m */
    public final boolean f100036m;

    /* renamed from: n */
    public pk2 f100037n;

    /* renamed from: o */
    public final oh5.g f100038o;

    /* renamed from: p */
    public boolean f100039p;

    /* renamed from: q */
    public boolean f100040q;

    /* renamed from: r */
    public final oh5.g f100041r;

    /* renamed from: s */
    public final oh5.g f100042s;

    /* renamed from: t */
    public final oh5.g f100043t;

    /* renamed from: u */
    public final oh5.g f100044u;

    /* renamed from: v */
    public final oh5.g f100045v;

    /* renamed from: w */
    public r5 f100046w;

    /* renamed from: x */
    public final oh5.g f100047x;

    /* renamed from: y */
    public List f100048y;

    /* renamed from: z */
    public List f100049z;

    static {
        m3 m3Var = new m3(null);
        H = m3Var;
        I = oh5.h.a(k3.f99819d);
        f100023J = ph5.c1.j(new oh5.l("FinderEntrance", new oh5.l("FinderEntrance", 1)), new oh5.l("FinderLiveEntrance", new oh5.l("FinderLiveEntrance", 2)), new oh5.l("Listen.Entrance_10", new oh5.l("Listen.Entrance", 10)), new oh5.l("Listen.Entrance_14", new oh5.l("Listen.Entrance", 14)), new oh5.l("NewLife.Entrance_4", new oh5.l("NewLife.Entrance", 4)), new oh5.l("NewLife.Entrance_6", new oh5.l("NewLife.Entrance", 6)), new oh5.l("NewLife.Entrance_8", new oh5.l("NewLife.Entrance", 8)), new oh5.l("Search.Entrance", new oh5.l("Search.Entrance", 9)), new oh5.l("Game.Entrance", new oh5.l("Game.Entrance", 13)));
        oh5.h.a(l3.f99907d);
        K = oh5.h.a(j3.f99809d);
        Set setKeySet = m3Var.d().keySet();
        kotlin.jvm.internal.o.f(setKeySet, "<get-keys>(...)");
        L = setKeySet;
    }

    public r4(pp2.z8 redDotManager, z4 storage) {
        boolean z16;
        boolean z17;
        boolean zBooleanValue;
        kotlin.jvm.internal.o.g(redDotManager, "redDotManager");
        kotlin.jvm.internal.o.g(storage, "storage");
        this.f100024a = redDotManager;
        this.f100025b = storage;
        boolean z18 = false;
        if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (z16 || vs4.c.a()) {
            z17 = true;
        } else {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            z17 = false;
        }
        this.f100026c = z17;
        this.f100027d = oh5.h.a(d4.f99649d);
        this.f100028e = oh5.h.a(r3.f100022d);
        this.f100029f = oh5.h.a(e4.f99669d);
        if (oc0.f120146a.D()) {
            g20 g20Var = g20.f119691a;
            a20 a20Var = a20.f118939a;
            iw1.c0 c0Var = iw1.c0.clicfg_finder_reddot_freq_ctrl_conf_update_when_enter_find;
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            zBooleanValue = ((Boolean) g20.f(g20Var, a20Var, "\u7ea2\u70b9nm\u9891\u63a7\u540e\u53f0\u4e0b\u53d1\u914d\u7f6e\u5728\u8fdb\u5165\u53d1\u73b0\u9875\u524d\u66f4\u65b0", c0Var, Boolean.valueOf(vs4.c.a()), false, fa0.f119655d, 8, null)).booleanValue();
        } else {
            zBooleanValue = ((Boolean) ((o32.g) ((oh5.n) oc0.f120153d0).getValue()).p()).booleanValue();
        }
        this.f100036m = zBooleanValue;
        this.f100038o = oh5.h.a(new a4(this));
        this.f100039p = w() >= 0;
        if (w() == 1 && z9.d(v(), 0, null, 3, null).size() > 0) {
            z18 = true;
        }
        this.f100040q = z18;
        this.f100041r = oh5.h.a(new v3(this));
        this.f100042s = oh5.h.a(new z3(this));
        this.f100043t = oh5.h.a(new u3(this));
        this.f100044u = oh5.h.a(new j4(this));
        this.f100045v = oh5.h.a(q4.f99998d);
        this.f100047x = oh5.h.a(c4.f99627d);
        this.B = oh5.h.a(new q3(this));
        this.C = oh5.h.a(y3.f100230d);
        this.D = oh5.h.a(i4.f99795d);
        this.E = oh5.h.a(m4.f99925d);
        this.F = oh5.h.a(n4.f99941d);
        this.G = oh5.h.a(o4.f99964d);
    }

    public static HashMap f(r4 r4Var, StringBuilder sb6, boolean z16, boolean z17, int i16, Object obj) {
        ArrayList arrayList;
        int i17;
        boolean z18;
        HashMap map;
        ArrayList arrayList2;
        boolean z19 = (i16 & 2) != 0 ? true : z16;
        int i18 = 0;
        boolean z26 = (i16 & 4) != 0 ? false : z17;
        r4Var.getClass();
        boolean zBooleanValue = ((Boolean) ((oh5.n) ((to2.g1) d05.u.f207372a.e(dz0.w6.class).a(to2.g1.class)).f366232f).getValue()).booleanValue();
        m3 m3Var = H;
        pp2.z8 z8Var = r4Var.f100024a;
        if (zBooleanValue) {
            HashMap mapV = pp2.f9.v(z8Var, k12.b.f285577e.m0(), null, 2, null);
            if (mapV != null) {
                ArrayList arrayList3 = new ArrayList(mapV.size());
                map = null;
                for (Map.Entry entry : mapV.entrySet()) {
                    String str = (String) entry.getKey();
                    ra raVar = (ra) entry.getValue();
                    String strC = m3Var.c(str, raVar);
                    if (map == null) {
                        map = new HashMap();
                    }
                    Integer numK = r4Var.k(strC);
                    int iIntValue = numK != null ? numK.intValue() : 0;
                    s14 s14Var = (s14) r4Var.y().get(strC);
                    arrayList3.add((o3) map.put(str, new o3(raVar, strC, iIntValue, s14Var != null && s14Var.getBoolean(0))));
                }
            } else {
                map = null;
            }
            if (sb6 == null) {
                return map;
            }
            StringBuilder sb7 = new StringBuilder("collectFromManager:");
            if (map != null) {
                arrayList2 = new ArrayList(map.size());
                for (Map.Entry entry2 : map.entrySet()) {
                    arrayList2.add(((o3) entry2.getValue()).f99959b + ",exposeCnt=" + ((o3) entry2.getValue()).f99960c + ",time=" + ((o3) entry2.getValue()).f99958a.field_time);
                }
            } else {
                arrayList2 = null;
            }
            sb7.append(arrayList2);
            sb7.append('\t');
            sb6.append(sb7.toString());
            return map;
        }
        HashMap map2 = null;
        for (String str2 : m3Var.e()) {
            ra raVarI = z8Var.i(str2, k12.b.f285577e.m0(), z19, z26);
            if (raVarI != null) {
                if (map2 == null) {
                    map2 = new HashMap();
                }
                String strC2 = m3Var.c(str2, raVarI);
                Integer numK2 = r4Var.k(strC2);
                int iIntValue2 = numK2 != null ? numK2.intValue() : i18;
                s14 s14Var2 = (s14) r4Var.y().get(strC2);
                if (s14Var2 != null) {
                    boolean z27 = s14Var2.getBoolean(i18);
                    z18 = true;
                    if (z27) {
                        i17 = iIntValue2;
                    }
                }
                i17 = iIntValue2;
                z18 = false;
            }
            i18 = 0;
        }
        if (sb6 != null) {
            StringBuilder sb8 = new StringBuilder("collectExistRedDot:");
            if (map2 != null) {
                arrayList = new ArrayList(map2.size());
                for (Map.Entry entry3 : map2.entrySet()) {
                    arrayList.add(((o3) entry3.getValue()).f99959b + ",exposeCnt=" + ((o3) entry3.getValue()).f99960c + ",time=" + ((o3) entry3.getValue()).f99958a.field_time);
                }
            } else {
                arrayList = null;
            }
            sb8.append(arrayList);
            sb8.append('\t');
            sb6.append(sb8.toString());
        }
        return map2;
    }

    public final f5 A() {
        return (f5) ((oh5.n) this.f100044u).getValue();
    }

    public final a6 B() {
        return (a6) ((oh5.n) this.f100045v).getValue();
    }

    public boolean C(String str, ra raVar) {
        kr2 kr2VarP0;
        m3 m3Var = H;
        boolean zF0 = false;
        if (!ph5.n0.M(m3Var.e(), str) || !this.f100040q) {
            return false;
        }
        Integer numValueOf = raVar != null ? Integer.valueOf(raVar.W0(str)) : null;
        if (raVar != null) {
            kr2VarP0 = raVar.P0(str == null ? "" : str);
        } else {
            kr2VarP0 = null;
        }
        if (kr2VarP0 != null && kr2VarP0.f403384s == 1) {
            return false;
        }
        String strC = m3Var.c(str != null ? str : "", raVar);
        if (strC.length() == 0) {
            StringBuilder sb6 = new StringBuilder("[isBan]check ");
            sb6.append(str);
            sb6.append(" businessType:");
            sb6.append(numValueOf);
            sb6.append(" and ");
            sb6.append(raVar != null ? raVar.field_tips_uuid : null);
            sb6.append(", but dicPath=");
            sb6.append(strC);
            sb6.append('!');
            com.tencent.mm.sdk.platformtools.m2.e("FreqControllerBan", sb6.toString(), null);
            return false;
        }
        StringBuilder sb7 = new StringBuilder("[isBan]check ");
        sb7.append(str);
        sb7.append(" businessType:");
        sb7.append(numValueOf);
        sb7.append(" time=");
        sb7.append(raVar != null ? Long.valueOf(raVar.field_time) : null);
        sb7.append(' ');
        StringBuilder sb8 = new StringBuilder(sb7.toString());
        if (!y().isEmpty()) {
            s14 s14Var = (s14) y().get(strC);
            if (s14Var != null) {
                zF0 = s14Var.getBoolean(0);
            }
        } else {
            xa xaVar = (xa) x().get(strC);
            if (xaVar != null) {
                zF0 = xaVar.F0(v());
            }
        }
        sb8.append("is ban=" + zF0 + '!');
        if (this.f100026c) {
            if (!y().isEmpty()) {
                sb8.append("penalized logic,");
            } else {
                sb8.append("nm logic,");
            }
            sb8.append("\t");
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            sb8.append(com.tencent.mm.sdk.platformtools.c4.b(true));
        }
        if (zF0) {
            com.tencent.mm.sdk.platformtools.m2.j("FreqControllerBan", sb8.toString(), null);
        }
        return zF0;
    }

    /* JADX WARN: Removed duplicated region for block: B:174:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0278  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean D(int r18, java.lang.String r19, java.lang.String r20, int r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 686
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.r4.D(int, java.lang.String, java.lang.String, int, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:177:0x0223  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean E(java.lang.String r20, java.lang.String r21, com.tencent.mm.plugin.finder.extension.reddot.ra r22, java.util.HashMap r23) {
        /*
            Method dump skipped, instructions count: 625
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.r4.E(java.lang.String, java.lang.String, com.tencent.mm.plugin.finder.extension.reddot.ra, java.util.HashMap):boolean");
    }

    public final int F(List list) {
        int iNextIndex;
        if (h()) {
            ListIterator listIterator = list.listIterator(list.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    iNextIndex = -1;
                    break;
                }
                if (((o3) ((Map.Entry) listIterator.previous()).getValue()).f99962e == a5.f99575n) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
            if (iNextIndex >= 0) {
                return iNextIndex;
            }
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void G(com.tencent.mm.ui.base.preference.r screen, Preference pref, com.tencent.mm.ui.base.preference.n0 source) {
        int iA;
        ArrayList arrayList;
        kotlin.jvm.internal.o.g(screen, "screen");
        kotlin.jvm.internal.o.g(pref, "pref");
        kotlin.jvm.internal.o.g(source, "source");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotFreqControlHandler", "onPreferenceTreeClick source:" + source, null);
        if (source == com.tencent.mm.ui.base.preference.n0.OnClick) {
            u4 u4VarQ = q();
            String str = pref.f186190q;
            kotlin.jvm.internal.o.f(str, "getKey(...)");
            u4VarQ.getClass();
            s4 s4Var = u4VarQ.f100156g;
            if (s4Var != null) {
                ((com.tencent.mm.sdk.platformtools.q3) ((oh5.n) u4VarQ.f100158i).getValue()).removeCallbacks(s4Var);
            }
            u4VarQ.f100156g = null;
            String str2 = (String) y4.f100231o.get(str);
            boolean z16 = str2 == null || str2.length() == 0;
            String strU = "";
            String str3 = u4VarQ.f100153d;
            if (z16) {
                StringBuilder sb6 = new StringBuilder("click ");
                sb6.append(str);
                sb6.append(",but isn't care redDot path,watchTask:");
                s4 s4Var2 = u4VarQ.f100156g;
                sb6.append(s4Var2 != null ? s4Var2.f100120e : null);
                sb6.append(',');
                com.tencent.mm.sdk.platformtools.m2.j(str3, sb6.toString(), null);
                u4VarQ.f100155f = "";
                u4VarQ.f100157h = null;
            } else {
                u4VarQ.f100155f = str2;
                ra raVarI0 = u4VarQ.f100150a.I0(str2);
                u4VarQ.f100157h = raVarI0;
                if (raVarI0 == null) {
                    StringBuilder sb7 = new StringBuilder("click ");
                    sb7.append(str);
                    sb7.append(",but entry hasn't a redDot,watchTask:");
                    s4 s4Var3 = u4VarQ.f100156g;
                    sb7.append(s4Var3 != null ? s4Var3.f100120e : null);
                    sb7.append('!');
                    com.tencent.mm.sdk.platformtools.m2.j(str3, sb7.toString(), null);
                    u4VarQ.f100155f = "";
                } else {
                    kr2 kr2VarP0 = raVarI0.P0(u4VarQ.f100155f);
                    if (kr2VarP0 != null && kr2VarP0.f403384s == 1) {
                        StringBuilder sb8 = new StringBuilder("click ");
                        sb8.append(str);
                        sb8.append(",but ");
                        sb8.append(u4VarQ.f100155f);
                        sb8.append("'s redDot ignore freq limit,watchTask:");
                        s4 s4Var4 = u4VarQ.f100156g;
                        sb8.append(s4Var4 != null ? s4Var4.f100120e : null);
                        sb8.append('!');
                        com.tencent.mm.sdk.platformtools.m2.j(str3, sb8.toString(), null);
                        u4VarQ.f100155f = "";
                    } else {
                        u4VarQ.f100154e = str;
                        StringBuilder sb9 = new StringBuilder("click ");
                        sb9.append(str);
                        sb9.append(",keyPath=");
                        sb9.append(u4VarQ.f100155f);
                        sb9.append(',');
                        ra raVar = u4VarQ.f100157h;
                        sb9.append(j42.n0.e(raVar != null ? raVar.field_ctrInfo : null));
                        sb9.append("; watchTask:");
                        s4 s4Var5 = u4VarQ.f100156g;
                        sb9.append(s4Var5 != null ? s4Var5.f100120e : null);
                        com.tencent.mm.sdk.platformtools.m2.j(str3, sb9.toString(), null);
                    }
                }
            }
            u4 u4VarQ2 = q();
            u4VarQ2.getClass();
            String redDotDicPath = H.c(u4VarQ2.f100155f, u4VarQ2.f100157h);
            f5 f5VarA = A();
            String str4 = pref.f186190q;
            kotlin.jvm.internal.o.f(str4, "getKey(...)");
            ra raVar2 = q().f100157h;
            String str5 = raVar2 != null ? raVar2.field_tips_uuid : null;
            List listG = t().g();
            List listE = t().e();
            xa xaVar = (xa) x().get(redDotDicPath);
            xa xaVarD0 = xaVar != null ? xaVar.D0() : null;
            f5VarA.getClass();
            kotlin.jvm.internal.o.g(redDotDicPath, "redDotDicPath");
            if (str4.length() > 0) {
                f5VarA.f99711k = false;
                f5VarA.f99712l = null;
                f5VarA.f99704d = str4;
                f5VarA.f99705e = redDotDicPath;
                f5VarA.f99706f = SystemClock.elapsedRealtime();
                boolean zB = kotlin.jvm.internal.o.b(str4, "album_dyna_photo_ui_title");
                String str6 = f5VarA.f99702b;
                if (zB) {
                    StringBuilder sb10 = new StringBuilder("sns click ");
                    com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
                    String strU2 = r2VarD.u(68377, "");
                    sb10.append("snsSyncObjUser=" + strU2 + ' ');
                    if (!(strU2 == null || strU2.length() == 0)) {
                        strU = r2VarD.u(68418, "");
                        sb10.append("snsId=" + strU + '!');
                    }
                    com.tencent.mm.sdk.platformtools.m2.j(str6, sb10.toString(), null);
                    str5 = strU;
                }
                f5VarA.f99708h = str5;
                f5VarA.f99709i = listG;
                f5VarA.f99710j = listE;
                Long lValueOf = Long.valueOf(f5VarA.f99720t);
                if (!(lValueOf.longValue() > 0)) {
                    lValueOf = null;
                }
                f5VarA.f99713m = lValueOf != null ? lValueOf.longValue() : kc.e();
                f5VarA.f99717q = xaVarD0;
                if (kotlin.jvm.internal.o.b(f5VarA.f99704d, "find_friends_by_ting") || kotlin.jvm.internal.o.b(f5VarA.f99704d, "find_friends_by_ting_play_state")) {
                    pa0.k2 k2Var = (pa0.k2) ((vj.p8) bv4.n0.c(vj.p8.class));
                    k2Var.getClass();
                    y84.a aVar = y84.a.f432916a;
                    com.tencent.mm.sdk.platformtools.r4 r4Var = y84.a.f432917b;
                    iA = r4Var != null ? r4Var.f("ting_listen_main_page_init_tab_type") : false ? aVar.a("ting_listen_main_page_init_tab_type", false) : ((Number) ((oh5.n) k2Var.f326003f).getValue()).intValue();
                } else {
                    iA = f5VarA.f99703c;
                }
                f5VarA.f99719s = iA;
                StringBuilder sb11 = new StringBuilder("onClick key=");
                sb11.append(str4);
                sb11.append(",clickTingSelectTab=");
                sb11.append(f5VarA.f99719s);
                sb11.append(",redDotDicPath=");
                sb11.append(redDotDicPath);
                sb11.append(",uuid=");
                sb11.append(f5VarA.f99708h);
                sb11.append(",exposeList=");
                ArrayList arrayList2 = new ArrayList(ph5.d0.q(listG, 10));
                Iterator it = ((ArrayList) listG).iterator();
                while (it.hasNext()) {
                    arrayList2.add(((v14) it.next()).getString(2));
                }
                sb11.append(arrayList2);
                sb11.append(",sns=");
                if (listE != null) {
                    arrayList = new ArrayList(ph5.d0.q(listE, 10));
                    Iterator it5 = listE.iterator();
                    while (it5.hasNext()) {
                        arrayList.add(((v14) it5.next()).getString(2));
                    }
                } else {
                    arrayList = null;
                }
                sb11.append(arrayList);
                sb11.append(",nmInfo=");
                sb11.append(xaVarD0);
                com.tencent.mm.sdk.platformtools.m2.j(str6, sb11.toString(), null);
            }
        }
    }

    public void H(String source, String path, ra localFinderRedDotCtrInfo, List allRedDotList, List sortWinList) {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(localFinderRedDotCtrInfo, "localFinderRedDotCtrInfo");
        kotlin.jvm.internal.o.g(allRedDotList, "allRedDotList");
        kotlin.jvm.internal.o.g(sortWinList, "sortWinList");
        ConcurrentHashMap concurrentHashMapY = y();
        if (concurrentHashMapY.isEmpty()) {
            concurrentHashMapY = new ConcurrentHashMap();
            StringBuilder sb6 = new StringBuilder("onRedDotAbandon but penalizedMap is empty ");
            Q(sb6, concurrentHashMapY);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotFreqControlHandler", sb6.toString(), null);
        }
        f5 f5VarA = A();
        String abandonRedDotPath = H.c(path, localFinderRedDotCtrInfo);
        List listE = t().e();
        f5VarA.getClass();
        kotlin.jvm.internal.o.g(abandonRedDotPath, "abandonRedDotPath");
        StringBuilder sb7 = new StringBuilder();
        long j16 = f5VarA.h() ? f5VarA.f99713m : f5VarA.f99720t;
        long jE = kc.e();
        String strG = f5VarA.g(sb7, false, listE);
        ConcurrentHashMap concurrentHashMap = concurrentHashMapY;
        JSONObject jSONObjectF = f5VarA.f(sb7, false, "FinderEntrance", 1, f5.l(allRedDotList, "FinderEntrance"), concurrentHashMap);
        f5VarA.a(jSONObjectF, "FinderEntrance", abandonRedDotPath, sortWinList);
        JSONObject jSONObjectF2 = f5VarA.f(sb7, false, "Listen.Entrance_14", 14, f5.l(allRedDotList, "Listen.Entrance_14"), concurrentHashMap);
        f5VarA.a(jSONObjectF2, "Listen.Entrance_14", abandonRedDotPath, sortWinList);
        JSONObject jSONObjectF3 = f5VarA.f(sb7, false, "Listen.Entrance_10", 10, f5.l(allRedDotList, "Listen.Entrance_10"), concurrentHashMap);
        f5VarA.a(jSONObjectF3, "Listen.Entrance_10", abandonRedDotPath, sortWinList);
        JSONObject jSONObjectF4 = f5VarA.f(sb7, false, "FinderLiveEntrance", 2, f5.l(allRedDotList, "FinderLiveEntrance"), concurrentHashMap);
        f5VarA.a(jSONObjectF4, "FinderLiveEntrance", abandonRedDotPath, sortWinList);
        JSONObject jSONObjectF5 = f5VarA.f(sb7, false, "NewLife.Entrance_6", 6, f5.l(allRedDotList, "NewLife.Entrance_6"), concurrentHashMap);
        f5VarA.a(jSONObjectF5, "NewLife.Entrance_6", abandonRedDotPath, sortWinList);
        JSONObject jSONObjectF6 = f5VarA.f(sb7, false, "NewLife.Entrance_8", 8, f5.l(allRedDotList, "NewLife.Entrance_8"), concurrentHashMap);
        f5VarA.a(jSONObjectF6, "NewLife.Entrance_8", abandonRedDotPath, sortWinList);
        JSONObject jSONObjectF7 = f5VarA.f(sb7, false, "Search.Entrance", 9, f5.l(allRedDotList, "Search.Entrance"), concurrentHashMap);
        f5VarA.a(jSONObjectF7, "Search.Entrance", abandonRedDotPath, sortWinList);
        JSONObject jSONObjectF8 = f5VarA.f(sb7, false, "Game.Entrance", 13, f5.l(allRedDotList, "Game.Entrance"), concurrentHashMap);
        f5VarA.a(jSONObjectF8, "Game.Entrance", abandonRedDotPath, sortWinList);
        f5.m(f5VarA, j16, jE, strG, jSONObjectF, jSONObjectF2, jSONObjectF3, jSONObjectF4, jSONObjectF5, jSONObjectF6, "", jSONObjectF7, "", "", jSONObjectF8, "", f5VarA.d(((r4) f5VarA.f99701a).v()), 0, 0L, 3L, 196608, null);
        StringBuilder sb8 = new StringBuilder();
        sb8.append(source);
        sb8.append(" onRedDotAbandon abandonRedDotPath=");
        sb8.append(abandonRedDotPath);
        sb8.append(",prioritySortList=");
        ArrayList arrayList = new ArrayList(ph5.d0.q(sortWinList, 10));
        Iterator it = sortWinList.iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((Map.Entry) it.next()).getKey());
        }
        sb8.append(arrayList);
        sb8.append(" enterTime=");
        sb8.append(j16);
        sb8.append(",exitTime=");
        sb8.append(jE);
        sb8.append(',');
        sb8.append((Object) sb7);
        com.tencent.mm.sdk.platformtools.m2.j(f5VarA.f99702b, sb8.toString(), null);
    }

    public void I(v14 exposeInfo) {
        String str;
        r5 r5Var;
        ArrayList arrayList;
        Object next;
        oh5.f0 f0Var;
        Object next2;
        oh5.f0 f0Var2;
        kotlin.jvm.internal.o.g(exposeInfo, "exposeInfo");
        m42.g1 g1VarX0 = ((f2) this.f100024a).X0();
        if (g1VarX0 != null) {
            Iterator it = ((LinkedList) ((oh5.n) g1VarX0.f302297r).getValue()).iterator();
            while (true) {
                if (it.hasNext()) {
                    next2 = it.next();
                    if (kotlin.jvm.internal.o.b(((m42.c0) ((pp2.w6) next2)).f302238e, exposeInfo.getString(0))) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            pp2.w6 w6Var = (pp2.w6) next2;
            if (w6Var != null) {
                lk2 lk2Var = (lk2) exposeInfo.getCustom(3);
                m42.c0 c0Var = (m42.c0) w6Var;
                if (lk2Var != null) {
                    if (((Boolean) ((oh5.n) c0Var.f302240g).getValue()).booleanValue()) {
                        com.tencent.mm.sdk.platformtools.m2.j(c0Var.m(), "onRedDotExpose " + lk2Var.f404151x, null);
                    }
                    c0Var.f302235b.post(new m42.a0(c0Var, lk2Var));
                }
                f0Var2 = oh5.f0.f319900a;
            } else {
                f0Var2 = null;
            }
            if (f0Var2 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("FinderKaraInfoManager", "onRedDotExpose " + exposeInfo.getString(0) + " find businessManager is null", null);
            }
        }
        if (this.f100040q) {
            a6 a6VarB = B();
            int integer = exposeInfo.getInteger(1);
            lk2 lk2Var2 = (lk2) exposeInfo.getCustom(3);
            if (lk2Var2 == null || (str = lk2Var2.f404151x) == null) {
                str = "";
            }
            a6VarB.getClass();
            if (a6VarB.f99590m) {
                a6VarB.a(str, integer);
                List listF = a6VarB.f();
                kotlin.jvm.internal.o.f(listF, "<get-historyRecords>(...)");
                synchronized (listF) {
                    Iterator it5 = listF.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            next = it5.next();
                            if (((bn3) next).getInteger(0) == integer) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                }
                bn3 bn3Var = (bn3) next;
                if (bn3Var != null) {
                    int iE = kc.e();
                    if (!a6VarB.j(a6VarB.f99585h * 1000, iE * 1000)) {
                        a6VarB.k(bn3Var);
                    }
                    LinkedList list = bn3Var.getList(1);
                    kotlin.jvm.internal.o.f(list, "getRecord_items(...)");
                    cn3 cn3Var = (cn3) ph5.n0.X(list);
                    if (cn3Var != null) {
                        cn3Var.set(1, Integer.valueOf(cn3Var.getInteger(1) + 1));
                    }
                    d6.f99655a.c(bn3Var, iE);
                    a6VarB.l("expose", iE, integer, bn3Var);
                    f0Var = oh5.f0.f319900a;
                } else {
                    f0Var = null;
                }
                if (f0Var == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("FinderRedDotFreqCtrlXStrategy", "[expose] but businessType=" + integer + " record is null!", null);
                }
            }
            r5 r5Var2 = this.f100046w;
            if (r5Var2 != null) {
                List<Map.Entry> listG = g("onRedDotExposureCall");
                if (listG != null) {
                    arrayList = new ArrayList(ph5.d0.q(listG, 10));
                    for (Map.Entry entry : listG) {
                        arrayList.add(new oh5.l(entry.getKey(), ((o3) entry.getValue()).f99958a.field_tips_uuid));
                    }
                } else {
                    arrayList = null;
                }
                r5Var2.f100060k = arrayList;
            }
            r5 r5Var3 = this.f100046w;
            List list2 = r5Var3 != null ? r5Var3.f100060k : null;
            if ((!(list2 == null || list2.isEmpty()) || B().f99590m) && (r5Var = this.f100046w) != null) {
                r5Var.g(this, v(), x(), y(), o(), (224 & 32) != 0 ? null : null, (224 & 64) != 0 ? null : null, (224 & 128) != 0 ? null : null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:590:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:593:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:619:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:649:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:819:0x07e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:825:0x07ef  */
    /* JADX WARN: Removed duplicated region for block: B:840:0x083e  */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v35, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v39, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference failed for: r7v48, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void J(com.tencent.mm.autogen.events.RedDotExposureEventEvent r23) {
        /*
            Method dump skipped, instructions count: 2236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.r4.J(com.tencent.mm.autogen.events.RedDotExposureEventEvent):void");
    }

    public void K(boolean z16, l2 l2Var) {
        if (this.f100039p) {
            f5 f5VarA = A();
            if (kotlin.jvm.internal.o.b(f5VarA.f99704d, "find_friends_by_look") && z16) {
                f5VarA.f99718r = l2Var;
                com.tencent.mm.sdk.platformtools.m2.j(f5VarA.f99702b, "top story visible, haveClickTab=" + f5VarA.h() + ",clickEntryKey=" + f5VarA.f99704d + ",clickTopStorySelectTab=" + f5VarA.f99718r + ",clickStartTimeMs=" + f5VarA.f99706f + ",clickHide=" + f5VarA.f99711k + ",clickLastEnterFindTime=" + f5VarA.f99713m + ",clickBackgroundTimeList=" + f5VarA.c() + ";enterFindTime=" + f5VarA.f99720t + ",exitFindTime=" + f5VarA.f99721u + '!', null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void L(String source) {
        LinkedList<xa> linkedList;
        List list;
        oh5.f0 f0Var;
        int i16;
        kotlin.jvm.internal.o.g(source, "source");
        boolean z16 = this.f100040q;
        oh5.g gVar = this.B;
        if (!z16) {
            if (this.f100039p) {
                com.tencent.mm.app.x.INSTANCE.a((n3) ((oh5.n) gVar).getValue());
                com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotFreqControlHandler", source.concat(" prepare hitFreqExpt!"), null);
                return;
            }
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        String[] strArr = z4.f100265e;
        z4 z4Var = this.f100025b;
        z4Var.getClass();
        LinkedList linkedList2 = new LinkedList();
        Cursor cursorL = z4Var.f100266d.l("FinderRedDotFreqControl", xa.P.f264827c, null, null, null, null, null);
        boolean z17 = false;
        int i17 = 1;
        if (cursorL != null) {
            try {
                if (cursorL.moveToFirst()) {
                    while (true) {
                        xa xaVar = new xa();
                        xaVar.convertFrom(cursorL);
                        String str = xaVar.field_freqControlId;
                        if ((str == null || str.length() == 0) == true) {
                            com.tencent.mm.sdk.platformtools.m2.e("Finder.RedDotFreqCtrlInfoStorage", "delete[" + z4Var.delete(xaVar.systemRowid) + "] table=FinderRedDotFreqControl field_freqControlId=" + xaVar.field_freqControlId + " path=" + xaVar.field_dicPath, null);
                            linkedList = linkedList2;
                        } else {
                            linkedList = linkedList2;
                            linkedList.add(xaVar);
                        }
                        if (!cursorL.moveToNext()) {
                            break;
                        } else {
                            linkedList2 = linkedList;
                        }
                    }
                } else {
                    linkedList = linkedList2;
                }
                ai5.b.a(cursorL, null);
            } catch (Throwable th6) {
                try {
                    throw th6;
                } catch (Throwable th7) {
                    ai5.b.a(cursorL, th6);
                    throw th7;
                }
            }
        } else {
            linkedList = linkedList2;
        }
        for (xa xaVar2 : linkedList) {
            pk2 freqConfig = v();
            xaVar2.getClass();
            kotlin.jvm.internal.o.g(freqConfig, "freqConfig");
            a14 a14Var = xaVar2.field_exposeCnt;
            a14 a14Var2 = xaVar2.field_banCnt;
            if (a14Var != null && a14Var2 != null) {
                if (a14Var.getInteger(z17 ? 1 : 0) > 0 && a14Var.getInteger(3) <= 0) {
                    int i18 = xaVar2.field_businessType;
                    a14Var.getInteger(z17 ? 1 : 0);
                    boolean z18 = z9.f100271a;
                    u50 u50VarA = z9.a(freqConfig, i18, a14Var.getInteger(z17 ? 1 : 0));
                    a14Var.set(3, Integer.valueOf((u50VarA != null ? u50VarA.getInteger(z17 ? 1 : 0) : z17 ? 1 : 0) - a14Var.getInteger(z17 ? 1 : 0)));
                    if (z9.f100271a) {
                        a14Var.getInteger(z17 ? 1 : 0);
                        a14Var.getInteger(3);
                        if (u50VarA != null) {
                            u50VarA.getInteger(z17 ? 1 : 0);
                        }
                        if (u50VarA != null) {
                            u50VarA.getInteger(i17);
                        }
                    }
                }
                z9.g(a14Var2, xaVar2.field_businessType, freqConfig, a14Var.getInteger(z17 ? 1 : 0));
            }
            boolean z19 = xaVar2.field_isBusinessTypeBanModel;
            m3 m3Var = H;
            Set set = L;
            if (z19) {
                if (xaVar2.field_businessTypeBanModel.getList(i17).isEmpty()) {
                    xa.E0(xaVar2, z4Var, z17, 2, null);
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotFreqControlHandler", "removeInvalidBusinessType " + xaVar2.field_dicPath + " ban path list is empty!", null);
                } else {
                    String str2 = xaVar2.field_findTabRedDotPath;
                    if (set.contains(str2)) {
                        List list2 = (List) m3Var.d().get(str2);
                        if (list2 != null) {
                            LinkedList list3 = xaVar2.field_businessTypeBanModel.getList(i17);
                            kotlin.jvm.internal.o.f(list3, "getBanPathList(...)");
                            for (String str3 : ph5.n0.Q0(list3)) {
                                if (list2.isEmpty()) {
                                    i16 = 0;
                                } else {
                                    Iterator it = list2.iterator();
                                    while (it.hasNext()) {
                                        int iIntValue = ((Number) it.next()).intValue();
                                        kotlin.jvm.internal.o.d(str2);
                                        if (kotlin.jvm.internal.o.b(str3, m3Var.b(str2, iIntValue))) {
                                            i16 = i17;
                                            break;
                                        }
                                    }
                                    i16 = 0;
                                }
                                if (i16 == 0) {
                                    kotlin.jvm.internal.o.d(str3);
                                    xaVar2.y0(str3);
                                    com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotFreqControlHandler", "removeInvalidBusinessType remove businessType path ".concat(str3), null);
                                    sb6.append("remove businessType " + str3 + '\n');
                                }
                                i17 = 1;
                            }
                            if (xaVar2.field_businessTypeBanModel.getList(1).isEmpty()) {
                                xa.E0(xaVar2, z4Var, false, 2, null);
                            }
                            f0Var = oh5.f0.f319900a;
                        } else {
                            f0Var = null;
                        }
                        if (f0Var == null) {
                            com.tencent.mm.sdk.platformtools.m2.e("Finder.RedDotFreqControlHandler", "removeInvalidBusinessType redDot " + str2 + " businessType config doesn't exist!", null);
                        }
                    } else {
                        xa.E0(xaVar2, z4Var, z17 ? 1 : 0, 2, null);
                        com.tencent.mm.sdk.platformtools.m2.e("Finder.RedDotFreqControlHandler", "removeInvalidBusinessType redDot " + str2 + " invalid!", null);
                    }
                }
                if (!xaVar2.field_businessTypeBanModel.getList(1).isEmpty()) {
                    ConcurrentHashMap concurrentHashMapO = o();
                    String field_findTabRedDotPath = xaVar2.field_findTabRedDotPath;
                    kotlin.jvm.internal.o.f(field_findTabRedDotPath, "field_findTabRedDotPath");
                    concurrentHashMapO.put(field_findTabRedDotPath, xaVar2);
                }
            } else {
                String str4 = xaVar2.field_findTabRedDotPath;
                if (m3Var.e().contains(str4) && (!set.contains(str4) || ((list = (List) m3Var.d().get(str4)) != null && list.contains(Integer.valueOf(xaVar2.field_businessType))))) {
                    ConcurrentHashMap concurrentHashMapX = x();
                    String field_dicPath = xaVar2.field_dicPath;
                    kotlin.jvm.internal.o.f(field_dicPath, "field_dicPath");
                    concurrentHashMapX.put(field_dicPath, xaVar2);
                } else {
                    z17 = false;
                    xa.E0(xaVar2, z4Var, false, 2, null);
                    sb6.append("remove nm " + xaVar2.field_dicPath + '(' + xaVar2.field_exposeCnt.getInteger(0) + ',' + xaVar2.field_banCnt.getInteger(0) + ")\n");
                    i17 = 1;
                }
            }
            z17 = false;
            i17 = 1;
        }
        if (this.f100026c) {
            if (sb6.length() > 0) {
                z17 = true;
            }
            if (z17) {
                com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(com.tencent.mm.sdk.platformtools.a3.f181960a);
                r1Var.g("(Debug)" + ((Object) sb6));
                r1Var.a(true);
                r1Var.b(new g4(r1Var));
                r1Var.o();
            }
        }
        B().i((d47) v().getCustom(3), (ol) v().getCustom(6));
        StringBuilder sb7 = new StringBuilder();
        sb7.append(source);
        sb7.append(" prepare N_M=");
        ConcurrentHashMap concurrentHashMapX2 = x();
        ArrayList arrayList = new ArrayList(concurrentHashMapX2.size());
        Iterator it5 = concurrentHashMapX2.entrySet().iterator();
        while (it5.hasNext()) {
            arrayList.add((xa) ((Map.Entry) it5.next()).getValue());
        }
        sb7.append(arrayList);
        sb7.append('\t');
        sb7.append(p());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotFreqControlHandler", sb7.toString(), null);
        com.tencent.mm.app.x.INSTANCE.a((n3) ((oh5.n) gVar).getValue());
        this.f100031h = true;
    }

    public final void M(a14 a14Var) {
        if (a14Var != null) {
            a14Var.set(0, 0);
            a14Var.set(1, 0);
            a14Var.getList(2).clear();
        }
    }

    public final Set N(String str, String str2, LinkedList linkedList) {
        dl2 dl2Var = new dl2();
        LinkedList list = dl2Var.getList(0);
        el2 el2Var = new el2();
        el2Var.set(0, str2);
        el2Var.set(1, 0);
        list.add(el2Var);
        return this.f100024a.d0(str, dl2Var, linkedList);
    }

    /* JADX WARN: Removed duplicated region for block: B:249:0x02c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List O(int r20, java.util.HashMap r21, java.lang.String r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 1035
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.r4.O(int, java.util.HashMap, java.lang.String, boolean):java.util.List");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:417:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:484:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:569:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:570:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:599:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:602:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:603:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:606:0x050f  */
    /* JADX WARN: Removed duplicated region for block: B:607:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:616:0x056a  */
    /* JADX WARN: Removed duplicated region for block: B:619:0x0575  */
    /* JADX WARN: Removed duplicated region for block: B:620:0x057f  */
    /* JADX WARN: Removed duplicated region for block: B:623:0x058a  */
    /* JADX WARN: Removed duplicated region for block: B:624:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:630:0x05ad  */
    /* JADX WARN: Removed duplicated region for block: B:636:0x05ca  */
    /* JADX WARN: Removed duplicated region for block: B:642:0x05e7  */
    /* JADX WARN: Removed duplicated region for block: B:648:0x0601  */
    /* JADX WARN: Removed duplicated region for block: B:662:0x0692  */
    /* JADX WARN: Removed duplicated region for block: B:668:0x06ad  */
    /* JADX WARN: Removed duplicated region for block: B:674:0x06ca  */
    /* JADX WARN: Removed duplicated region for block: B:677:0x0700  */
    /* JADX WARN: Removed duplicated region for block: B:682:0x071b  */
    /* JADX WARN: Removed duplicated region for block: B:691:0x0736  */
    /* JADX WARN: Removed duplicated region for block: B:692:0x073e  */
    /* JADX WARN: Removed duplicated region for block: B:695:0x0743  */
    /* JADX WARN: Removed duplicated region for block: B:761:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21, types: [java.util.LinkedList] */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void P(wq4.pk2 r62) {
        /*
            Method dump skipped, instructions count: 2078
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.r4.P(wq4.pk2):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x015e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Q(java.lang.StringBuilder r19, java.util.concurrent.ConcurrentHashMap r20) {
        /*
            Method dump skipped, instructions count: 665
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.r4.Q(java.lang.StringBuilder, java.util.concurrent.ConcurrentHashMap):void");
    }

    public final oh5.l R(List list, int i16) {
        List listE = B().e();
        if (!(!listE.isEmpty())) {
            return new oh5.l(ph5.p0.f327427d, list);
        }
        LinkedList linkedList = new LinkedList();
        Iterator it = listE.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (((o3) ((Map.Entry) obj).getValue()).f99958a.field_businessType == iIntValue) {
                    arrayList.add(obj);
                } else {
                    arrayList2.add(obj);
                }
            }
            linkedList.addAll(arrayList);
            if (linkedList.size() >= i16 || arrayList2.isEmpty()) {
                list = arrayList2;
                break;
            }
            list = arrayList2;
        }
        Iterator it5 = linkedList.iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it5.next();
            ol olVar = B().f99589l;
            LinkedList list2 = olVar != null ? olVar.getList(0) : null;
            a5 a5Var = (list2 == null || list2.isEmpty()) ^ true ? a5.f99574m : a5.f99571g;
            o3 o3Var = (o3) entry.getValue();
            o3Var.getClass();
            o3Var.f99962e = a5Var;
            if (a5Var == a5.f99571g) {
                Float f16 = (Float) B().g().get(((o3) entry.getValue()).f99958a.field_businessType);
                if ((f16 != null ? f16.floatValue() : 0.0f) > 0.0f) {
                    o3 o3Var2 = (o3) entry.getValue();
                    d5 d5Var = d5.f99651f;
                    o3Var2.getClass();
                    o3Var2.f99963f = d5Var;
                } else {
                    o3 o3Var3 = (o3) entry.getValue();
                    d5 d5Var2 = d5.f99652g;
                    o3Var3.getClass();
                    o3Var3.f99963f = d5Var2;
                }
            }
        }
        if (this.f100026c) {
            StringBuilder sb6 = new StringBuilder("xStrategySort maxCnt=");
            sb6.append(i16);
            sb6.append(",businessTypePriorityList=");
            sb6.append(listE);
            sb6.append("; xStrategySortResult=");
            ArrayList arrayList3 = new ArrayList(ph5.d0.q(linkedList, 10));
            Iterator it6 = linkedList.iterator();
            while (it6.hasNext()) {
                arrayList3.add(((o3) ((Map.Entry) it6.next()).getValue()).a());
            }
            sb6.append(arrayList3);
            sb6.append(";xStrategyRemains=");
            ArrayList arrayList4 = new ArrayList(ph5.d0.q(list, 10));
            Iterator it7 = list.iterator();
            while (it7.hasNext()) {
                arrayList4.add(((o3) ((Map.Entry) it7.next()).getValue()).a());
            }
            sb6.append(arrayList4);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotFreqControlHandler", sb6.toString(), null);
        }
        return new oh5.l(linkedList, list);
    }

    public final void a(a14 a14Var, int i16, boolean z16, pk2 freqConfig, int i17) {
        kotlin.jvm.internal.o.g(freqConfig, "freqConfig");
        if (z16) {
            if (a14Var != null) {
                a14Var.set(0, Integer.valueOf(a14Var.getInteger(0) + 1));
                u50 u50VarA = z9.a(freqConfig, i16, a14Var.getInteger(0));
                a14Var.set(3, Integer.valueOf((u50VarA != null ? u50VarA.getInteger(0) : 0) - a14Var.getInteger(0)));
                a14Var.set(1, Integer.valueOf(a14Var.getInteger(1) + 1));
                a14Var.getList(2).add(Long.valueOf(kc.c()));
                return;
            }
            return;
        }
        if (a14Var != null) {
            a14Var.set(0, Integer.valueOf(a14Var.getInteger(0) + 1));
            u50 u50VarA2 = z9.a(freqConfig, i16, i17);
            a14Var.set(3, Integer.valueOf((u50VarA2 != null ? u50VarA2.getInteger(1) : 0) - a14Var.getInteger(0)));
            a14Var.set(1, Integer.valueOf(a14Var.getInteger(1) + 1));
            a14Var.getList(2).add(Long.valueOf(kc.c()));
        }
    }

    public final void b(String str, b5 b5Var) {
        HashMap map = this.f100033j;
        if (map == null) {
            map = new HashMap();
        }
        this.f100033j = map;
    }

    public final void c(String str, Map map) {
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            s14 s14Var = (s14) ((Map.Entry) it.next()).getValue();
            if (s14Var.getBoolean(0)) {
                String string = s14Var.getString(5);
                if (string == null) {
                    string = "";
                }
                LinkedList linkedList = new LinkedList();
                linkedList.add(s14Var);
                N(str, string, linkedList);
            }
        }
    }

    public void d() {
        if (!this.f100026c || this.f100040q) {
            return;
        }
        if (w() < 1) {
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var.f198353c = "\u6ca1\u6709\u547d\u4e2d\u9891\u63a7\u5b9e\u9a8c";
            b4Var.c();
            return;
        }
        if (z9.d(v(), 0, null, 3, null).size() <= 0) {
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            int i17 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var2 = new com.tencent.mm.ui.widget.dialog.b4(context2);
            b4Var2.f198353c = "\u540e\u53f0\u6ca1\u6709\u4e0b\u53d1\u9891\u63a7\u914d\u7f6e";
            b4Var2.c();
        }
    }

    public final void e() {
        ah0.v.N("Finder.RedDotFreqControlHandler", new s3(this));
        x().clear();
        o().clear();
        y().clear();
        y4 y4VarT = t();
        WeakReference weakReference = y4VarT.f100242k;
        ah0.v.V(new x4(weakReference != null ? (com.tencent.mm.ui.base.preference.h0) weakReference.get() : null, y4VarT));
        t().d();
        u4 u4VarQ = q();
        u4VarQ.f100154e = "";
        u4VarQ.f100155f = "";
        u4VarQ.f100157h = null;
        s4 s4Var = u4VarQ.f100156g;
        if (s4Var != null) {
            ((com.tencent.mm.sdk.platformtools.q3) ((oh5.n) u4VarQ.f100158i).getValue()).removeCallbacks(s4Var);
        }
        u4VarQ.f100156g = null;
    }

    public final List g(String str) {
        int i16 = 2;
        if (v().getInteger(2) <= 0) {
            return null;
        }
        StringBuilder sb6 = new StringBuilder(str + " dropOverXLimitRedDot ");
        oh5.l lVarN = n(sb6, false);
        if (lVarN == null) {
            sb6.append(" after filter drop red dot list is empty!");
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotFreqControlHandler", sb6.toString(), null);
            return null;
        }
        Object obj = lVarN.f319907d;
        List list = (List) obj;
        List<Map.Entry> list2 = (List) lVarN.f319908e;
        LinkedList linkedList = new LinkedList();
        linkedList.addAll(list);
        linkedList.addAll(list2);
        for (Map.Entry entry : list2) {
            int iW0 = ((o3) entry.getValue()).f99958a.W0((String) entry.getKey());
            String str2 = (String) entry.getKey();
            LinkedList linkedList2 = new LinkedList();
            s14 s14Var = new s14();
            s14Var.set(5, (String) entry.getKey());
            s14Var.set(6, Integer.valueOf(iW0));
            s14Var.set(3, Boolean.TRUE);
            s14Var.set(4, Boolean.valueOf(L.contains(entry.getKey())));
            k2[] k2VarArr = k2.f99818d;
            s14Var.set(12, Integer.valueOf(i16));
            s14Var.set(8, Integer.valueOf(((o3) entry.getValue()).f99960c));
            linkedList2.add(s14Var);
            Set setN = N("dropOverXLimitRedDot", str2, linkedList2);
            sb6.append("drop " + ((String) entry.getKey()) + ' ' + ((o3) entry.getValue()).f99958a.field_tips_uuid + "(businessType=" + ((o3) entry.getValue()).f99958a.field_businessType + " - " + iW0 + ") revokeSet=" + setN + ";\t");
            if (setN.contains(entry.getKey())) {
                H(str, (String) entry.getKey(), ((o3) entry.getValue()).f99958a, linkedList, list);
                r5 r5Var = this.f100046w;
                if (r5Var != null) {
                    String field_tips_uuid = ((o3) entry.getValue()).f99958a.field_tips_uuid;
                    kotlin.jvm.internal.o.f(field_tips_uuid, "field_tips_uuid");
                    List<Map.Entry> winList = (List) obj;
                    kotlin.jvm.internal.o.g(winList, "winList");
                    com.tencent.mm.sdk.platformtools.c0 c0VarC = r5Var.c();
                    ArrayList arrayList = new ArrayList(ph5.d0.q(winList, 10));
                    for (Map.Entry entry2 : winList) {
                        arrayList.add(new oh5.l(((o3) entry2.getValue()).f99959b, ((o3) entry2.getValue()).f99962e));
                    }
                    c0VarC.d(field_tips_uuid, arrayList);
                }
            }
            i16 = 2;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotFreqControlHandler", sb6.toString(), null);
        return list2;
    }

    public boolean h() {
        boolean z16;
        boolean z17;
        oc0 oc0Var = oc0.f120146a;
        if (!((Boolean) g20.f(g20.f119691a, a20.f118939a, "\u53d1\u73b0\u9875\u7ea2\u70b9\u9891\u63a7\u4f7f\u7528AI\u9884\u6d4b", iw1.c0.clicfg_finder_reddot_freq_ctrl_use_mode_predict, Boolean.FALSE, false, ma0.f120034d, 8, null)).booleanValue()) {
            return false;
        }
        ((rf0.h) ((rr.f) ((oh5.n) this.f100047x).getValue())).getClass();
        rf0.e eVar = rf0.e.f344876f;
        synchronized (eVar) {
            z16 = eVar.f344880d;
        }
        if (!z16) {
            return false;
        }
        int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_REDDOT_KARA_START_TIME_INT_SYNC, 0);
        if (iR > 0) {
            int iE = kc.e() - iR;
            int iT = oc0Var.t();
            boolean z18 = this.f100026c;
            z17 = !z18 ? iT <= 0 || iE < ((Number) ((oh5.n) this.E).getValue()).intValue() * iT : iE < ((Number) ((oh5.n) this.F).getValue()).intValue();
            if (z18) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotFreqControlHandler", "karaInfoReady timePass=" + iE + "(startTime=" + iR + "),threshold=" + iT + ",karaThreshold=" + (iT * ((Number) ((oh5.n) this.E).getValue()).intValue()) + ",timeTenMinSec=" + ((Number) ((oh5.n) this.F).getValue()).intValue(), null);
            }
        } else {
            z17 = false;
        }
        return z17;
    }

    /* JADX WARN: Removed duplicated region for block: B:601:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:721:0x0788 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:723:0x06e5 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.tencent.mm.plugin.finder.extension.reddot.ra, com.tencent.mm.plugin.finder.extension.reddot.s4, java.lang.Object, java.lang.Object[], java.util.LinkedList] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i(com.tencent.mm.plugin.finder.extension.reddot.i2 r35, com.tencent.mm.ui.base.preference.h0 r36) {
        /*
            Method dump skipped, instructions count: 2136
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.r4.i(com.tencent.mm.plugin.finder.extension.reddot.i2, com.tencent.mm.ui.base.preference.h0):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1251:0x0cc9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1255:0x0c22 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:790:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:875:0x06af  */
    /* JADX WARN: Removed duplicated region for block: B:879:0x06c2  */
    /* JADX WARN: Removed duplicated region for block: B:883:0x0710  */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v29, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v58 */
    /* JADX WARN: Type inference failed for: r11v59 */
    /* JADX WARN: Type inference failed for: r11v60, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r19v10 */
    /* JADX WARN: Type inference failed for: r19v11 */
    /* JADX WARN: Type inference failed for: r19v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r19v14 */
    /* JADX WARN: Type inference failed for: r19v15 */
    /* JADX WARN: Type inference failed for: r19v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v115 */
    /* JADX WARN: Type inference failed for: r3v116 */
    /* JADX WARN: Type inference failed for: r3v117, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v92 */
    /* JADX WARN: Type inference failed for: r3v93 */
    /* JADX WARN: Type inference failed for: r3v94, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v74 */
    /* JADX WARN: Type inference failed for: r4v75 */
    /* JADX WARN: Type inference failed for: r4v76, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j(com.tencent.mm.plugin.finder.extension.reddot.i2 r37) {
        /*
            Method dump skipped, instructions count: 3739
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.r4.j(com.tencent.mm.plugin.finder.extension.reddot.i2):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Integer k(java.lang.String r5) {
        /*
            r4 = this;
            java.lang.String r0 = "dicPath"
            kotlin.jvm.internal.o.g(r5, r0)
            java.util.concurrent.ConcurrentHashMap r0 = r4.y()
            java.lang.Object r0 = r0.get(r5)
            wq4.s14 r0 = (wq4.s14) r0
            r1 = 0
            if (r0 == 0) goto L1a
            boolean r2 = r0.getBoolean(r1)
            r3 = 1
            if (r2 != r3) goto L1a
            goto L1b
        L1a:
            r3 = r1
        L1b:
            if (r3 == 0) goto L28
            r5 = 8
            int r5 = r0.getInteger(r5)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            goto L42
        L28:
            java.util.concurrent.ConcurrentHashMap r0 = r4.x()
            java.lang.Object r5 = r0.get(r5)
            com.tencent.mm.plugin.finder.extension.reddot.xa r5 = (com.tencent.mm.plugin.finder.extension.reddot.xa) r5
            if (r5 == 0) goto L41
            wq4.a14 r5 = r5.field_exposeCnt
            if (r5 == 0) goto L41
            int r5 = r5.getInteger(r1)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            goto L42
        L41:
            r5 = 0
        L42:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.r4.k(java.lang.String):java.lang.Integer");
    }

    public final List l(List list) {
        o3 o3Var;
        int size = list.size();
        boolean z16 = this.f100026c;
        if (size <= 1) {
            if (z16) {
                StringBuilder sb6 = new StringBuilder("exposeCntSort size ");
                sb6.append(list.size());
                sb6.append(" result=");
                Map.Entry entry = (Map.Entry) ph5.n0.X(list);
                sb6.append((entry == null || (o3Var = (o3) entry.getValue()) == null) ? null : o3Var.a());
                com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotFreqControlHandler", sb6.toString(), null);
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                o3 o3Var2 = (o3) ((Map.Entry) it.next()).getValue();
                a5 a5Var = a5.f99572h;
                o3Var2.getClass();
                o3Var2.f99962e = a5Var;
            }
            return list;
        }
        List listD0 = ph5.n0.D0(list, rh5.a.a((di5.l) ((oh5.n) this.C).getValue(), (di5.l) ((oh5.n) this.D).getValue()));
        Iterator it5 = listD0.iterator();
        while (it5.hasNext()) {
            o3 o3Var3 = (o3) ((Map.Entry) it5.next()).getValue();
            a5 a5Var2 = a5.f99572h;
            o3Var3.getClass();
            o3Var3.f99962e = a5Var2;
        }
        if (z16) {
            StringBuilder sb7 = new StringBuilder("exposeCntSort result=");
            ArrayList arrayList = new ArrayList(ph5.d0.q(listD0, 10));
            Iterator it6 = listD0.iterator();
            while (it6.hasNext()) {
                arrayList.add(((o3) ((Map.Entry) it6.next()).getValue()).a());
            }
            sb7.append(arrayList);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotFreqControlHandler", sb7.toString(), null);
        }
        return listD0;
    }

    public boolean m() {
        return this.f100040q && ((Boolean) ((oh5.n) this.f100041r).getValue()).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:174:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x01b6 A[LOOP:2: B:187:0x01b0->B:189:0x01b6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0203  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public oh5.l n(java.lang.StringBuilder r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 688
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.r4.n(java.lang.StringBuilder, boolean):oh5.l");
    }

    public final ConcurrentHashMap o() {
        return (ConcurrentHashMap) ((oh5.n) this.f100028e).getValue();
    }

    public final String p() {
        StringBuilder sb6 = new StringBuilder("businessTypePenalizedMap=");
        ConcurrentHashMap concurrentHashMapO = o();
        ArrayList arrayList = new ArrayList(concurrentHashMapO.size());
        for (Map.Entry entry : concurrentHashMapO.entrySet()) {
            arrayList.add(((String) entry.getKey()) + ':' + entry.getValue());
        }
        sb6.append(arrayList);
        return sb6.toString();
    }

    public final u4 q() {
        return (u4) ((oh5.n) this.f100043t).getValue();
    }

    public String r(Map descMap) {
        ArrayList arrayList;
        bn3 bn3Var;
        int integer;
        int integer2;
        int i16;
        Object objValueOf;
        LinkedList<cn3> list;
        LinkedList list2;
        Object next;
        LinkedList list3;
        LinkedList list4;
        kotlin.jvm.internal.o.g(descMap, "descMap");
        if (!this.f100026c) {
            return "";
        }
        a6 a6VarB = B();
        pk2 freqConfig = v();
        a6VarB.getClass();
        kotlin.jvm.internal.o.g(freqConfig, "freqConfig");
        ol olVar = a6VarB.f99589l;
        int i17 = 0;
        LinkedList list5 = olVar != null ? olVar.getList(0) : null;
        boolean z16 = list5 == null || list5.isEmpty();
        Iterable linkedList = ph5.p0.f327427d;
        if (!z16) {
            ol olVar2 = a6VarB.f99589l;
            LinkedList list6 = olVar2 != null ? olVar2.getList(0) : null;
            if (list6 != null) {
                linkedList = list6;
            }
            StringBuilder sb6 = new StringBuilder("\u5f3a\u5236x\u7b56\u7565:");
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(linkedList, 10));
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                arrayList2.add((String) descMap.get((Integer) it.next()));
            }
            sb6.append(arrayList2);
            sb6.append('\n');
            return sb6.toString();
        }
        if (!a6VarB.f99590m) {
            return "\u4e0b\u53d1\u7b56\u7565\u4e0d\u53ef\u7528\n";
        }
        d47 d47Var = a6VarB.f99588k;
        if (d47Var != null && (list4 = d47Var.getList(1)) != null) {
            linkedList = new LinkedList(list4);
        }
        List listD0 = ph5.n0.D0(linkedList, new v5(a6VarB));
        StringBuilder sb7 = new StringBuilder("\u5927\u76d8\u987a\u5e8f:");
        d47 d47Var2 = a6VarB.f99588k;
        if (d47Var2 == null || (list3 = d47Var2.getList(1)) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(ph5.d0.q(list3, 10));
            Iterator it5 = list3.iterator();
            while (it5.hasNext()) {
                arrayList.add((String) descMap.get((Integer) it5.next()));
            }
        }
        sb7.append(arrayList);
        sb7.append("\npctr\u91cd\u6392:");
        ArrayList arrayList3 = new ArrayList(ph5.d0.q(listD0, 10));
        Iterator it6 = listD0.iterator();
        while (it6.hasNext()) {
            arrayList3.add((String) descMap.get((Integer) it6.next()));
        }
        sb7.append(arrayList3);
        sb7.append("\npctr:\n");
        StringBuilder sb8 = new StringBuilder(sb7.toString());
        SparseArray sparseArrayG = a6VarB.g();
        int size = sparseArrayG.size();
        int i18 = 0;
        while (i18 < size) {
            int iKeyAt = sparseArrayG.keyAt(i18);
            float fFloatValue = ((Number) sparseArrayG.valueAt(i18)).floatValue();
            oh5.l lVar = (oh5.l) ((SparseArray) ((oh5.n) a6VarB.f99584g).getValue()).get(iKeyAt);
            boolean z17 = z9.f100271a;
            d47 d47Var3 = (d47) freqConfig.getCustom(3);
            if (d47Var3 == null || (list2 = d47Var3.getList(2)) == null) {
                bn3Var = null;
            } else {
                Iterator it7 = list2.iterator();
                while (true) {
                    if (!it7.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it7.next();
                    if ((((bn3) next).getInteger(i17) == iKeyAt ? 1 : i17) != 0) {
                        break;
                    }
                }
                bn3Var = (bn3) next;
            }
            if (bn3Var == null || (list = bn3Var.getList(1)) == null) {
                integer = 0;
                integer2 = 0;
            } else {
                integer = i17;
                integer2 = integer;
                for (cn3 cn3Var : list) {
                    integer += cn3Var.getInteger(1);
                    integer2 += cn3Var.getInteger(2);
                }
            }
            Integer numValueOf = Integer.valueOf(integer);
            Integer numValueOf2 = Integer.valueOf(integer2);
            StringBuilder sb9 = new StringBuilder();
            sb9.append((String) descMap.get(Integer.valueOf(iKeyAt)));
            sb9.append(':');
            sb9.append(fFloatValue);
            sb9.append('(');
            sb9.append(((Number) lVar.f319908e).intValue());
            sb9.append('/');
            sb9.append(((Number) lVar.f319907d).intValue());
            sb9.append(");\u540e\u53f0\u4e0b\u53d1\uff1a");
            if (numValueOf.intValue() > 0) {
                objValueOf = Float.valueOf(numValueOf2.intValue() / numValueOf.floatValue());
                i16 = 0;
            } else {
                i16 = 0;
                objValueOf = 0;
            }
            sb9.append(objValueOf);
            sb9.append('(');
            sb9.append(numValueOf2.intValue());
            sb9.append('/');
            sb9.append(numValueOf.intValue());
            sb9.append(")\n");
            sb8.append(sb9.toString());
            i18++;
            i17 = i16;
        }
        String string = sb8.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public String s(Map descMap) {
        ArrayList arrayList;
        kotlin.jvm.internal.o.g(descMap, "descMap");
        if (!this.f100026c) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder("\u662f\u5426\u91c7\u96c6AI\u7279\u5f81:");
        oc0 oc0Var = oc0.f120146a;
        sb6.append(oc0Var.v() ? "\u662f\n" : "\u5426\n");
        sb6.append("\u662f\u5426\u4e0a\u62a5AI\u7279\u5f81:");
        sb6.append(oc0Var.s() ? "\u662f" : "\u5426");
        sb6.append(";\u4e0a\u62a5\u6982\u73871/" + oc0Var.u() + '\n');
        sb6.append("\u662f\u5426\u542f\u52a8AI\u9884\u6d4b:");
        sb6.append(h() ? "\u662f\n" : "\u5426\n");
        if (this.f100048y != null) {
            StringBuilder sb7 = new StringBuilder("AI\u6700\u4f18\u7ec4\u5408");
            List list = this.f100048y;
            ArrayList arrayList2 = null;
            if (list != null) {
                arrayList = new ArrayList(ph5.d0.q(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    m42.g.f302266e.getClass();
                    arrayList.add((String) ((Map) ((oh5.n) m42.g.f302267f).getValue()).get(Integer.valueOf(iIntValue)));
                }
            } else {
                arrayList = null;
            }
            sb7.append(arrayList);
            sb7.append("\uff0c\u5206\u6570:");
            sb7.append(this.A);
            sb7.append("(\u7ea2\u70b9:");
            List list2 = this.f100049z;
            if (list2 != null) {
                arrayList2 = new ArrayList(ph5.d0.q(list2, 10));
                Iterator it5 = list2.iterator();
                while (it5.hasNext()) {
                    arrayList2.add((String) descMap.get((String) it5.next()));
                }
            }
            sb7.append(arrayList2);
            sb7.append(")\n");
            sb6.append(sb7.toString());
        } else if (this.f100049z != null) {
            sb6.append("\u6ca1\u6709\u5408\u9002\u7684\u9884\u6d4b\u7ed3\u679c\n");
        } else {
            sb6.append("\u672a\u8fd0\u884cAI\u9884\u6d4b\n");
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final y4 t() {
        return (y4) ((oh5.n) this.f100042s).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:285:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x02e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public wq4.qk2 u(int r21) {
        /*
            Method dump skipped, instructions count: 2166
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.r4.u(int):wq4.qk2");
    }

    public final pk2 v() {
        return (pk2) this.f100038o.getValue();
    }

    public final int w() {
        iw1.e0 e0Var = (iw1.e0) bv4.n0.c(iw1.e0.class);
        iw1.c0 c0Var = iw1.c0.clicfg_finder_reddot_freq_n_m_limit;
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return ((oy1.e) e0Var).sa(c0Var, -1);
    }

    public final ConcurrentHashMap x() {
        return (ConcurrentHashMap) ((oh5.n) this.f100027d).getValue();
    }

    public final ConcurrentHashMap y() {
        return (ConcurrentHashMap) ((oh5.n) this.f100029f).getValue();
    }

    public int z() {
        d47 d47Var = (d47) v().getCustom(3);
        int integer = d47Var != null ? d47Var.getInteger(3) : 0;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotFreqControlHandler", "getRedDotHistoryRecordUpdateTime " + integer, null);
        return integer;
    }
}
