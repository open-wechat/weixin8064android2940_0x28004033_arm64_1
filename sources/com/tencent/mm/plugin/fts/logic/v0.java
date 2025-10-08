package com.tencent.mm.plugin.fts.logic;

import android.database.Cursor;
import android.database.DatabaseUtils;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.UpdateLanguageEvent;
import com.tencent.mm.autogen.events.UpdateSearchIndexAtOnceEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import vj.s6;

/* loaded from: classes9.dex */
public class v0 extends es2.b {

    /* renamed from: y */
    public static final Set f129459y = new HashSet();

    /* renamed from: e */
    public es2.y f129460e;

    /* renamed from: f */
    public es2.y f129461f;

    /* renamed from: g */
    public ls2.b f129462g;

    /* renamed from: h */
    public es2.v f129463h;

    /* renamed from: i */
    public HashSet f129464i;

    /* renamed from: m */
    public HashMap f129465m;

    /* renamed from: n */
    public HashMap f129466n;

    /* renamed from: o */
    public HashMap f129467o;

    /* renamed from: p */
    public Method f129468p;

    /* renamed from: q */
    public final ht4.x0 f129469q = new l(this);

    /* renamed from: r */
    public final ht4.x0 f129470r = new m(this);

    /* renamed from: s */
    public final ht4.o0 f129471s = new n(this);

    /* renamed from: t */
    public final ht4.o0 f129472t = new o(this);

    /* renamed from: u */
    public final IListener f129473u;

    /* renamed from: v */
    public final IListener f129474v;

    /* renamed from: w */
    public final e4 f129475w;

    /* renamed from: x */
    public final e4 f129476x;

    static {
        String[] strArrSplit = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.bll).split(";");
        if (strArrSplit != null) {
            for (String str : strArrSplit) {
                f129459y.add(str);
            }
        }
    }

    public v0() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f129473u = new IListener<UpdateSearchIndexAtOnceEvent>(b0Var) { // from class: com.tencent.mm.plugin.fts.logic.FTS5SearchContactLogic$5
            {
                this.__eventId = -981145195;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                UpdateSearchIndexAtOnceEvent updateSearchIndexAtOnceEvent = (UpdateSearchIndexAtOnceEvent) iEvent;
                long j16 = updateSearchIndexAtOnceEvent.f52264g.f212357a;
                v0 v0Var = this.f129237d;
                if (j16 <= 0) {
                    ((com.tencent.mm.plugin.fts.t) v0Var.f129460e).b(131093, new t0(v0Var, null));
                    return false;
                }
                if (!v0Var.f129476x.e()) {
                    return false;
                }
                e4 e4Var = v0Var.f129476x;
                long j17 = updateSearchIndexAtOnceEvent.f52264g.f212357a;
                e4Var.c(j17, j17);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchContactLogic", "* Update contact at once triggered.", null);
                return false;
            }
        };
        this.f129474v = new IListener<UpdateLanguageEvent>(b0Var) { // from class: com.tencent.mm.plugin.fts.logic.FTS5SearchContactLogic$6
            {
                this.__eventId = -1874260055;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                v0 v0Var = this.f129238d;
                ((com.tencent.mm.plugin.fts.t) v0Var.f129460e).b(65556, new a0(v0Var, es2.d.f223663j));
                ((com.tencent.mm.plugin.fts.t) v0Var.f129460e).b(131093, new t0(v0Var, null));
                return false;
            }
        };
        this.f129475w = new e4(rg0.j1.e().a(), (d4) new p(this), true);
        this.f129476x = new e4(rg0.j1.e().a(), (d4) new q(this), false);
    }

    @Override // es2.w
    public fs2.c b(fs2.t tVar) {
        fs2.c l0Var;
        int i16 = tVar.f233110b;
        if (i16 == 12) {
            l0Var = new l0(this, tVar);
        } else if (i16 == 14) {
            l0Var = new e0(this, tVar);
        } else if (i16 == 32) {
            l0Var = new m0(this, tVar);
        } else if (i16 == 48) {
            l0Var = new s0(this, tVar);
        } else if (i16 == 64) {
            l0Var = new r0(this, tVar);
        } else if (i16 == 96) {
            l0Var = new q0(this, tVar);
        } else if (i16 == 99) {
            l0Var = new g0(this, tVar);
        } else if (i16 == 16) {
            l0Var = new p0(this, tVar);
        } else if (i16 != 17) {
            switch (i16) {
                case 5:
                    l0Var = new h0(this, tVar);
                    break;
                case 6:
                    l0Var = new f0(this, tVar);
                    break;
                case 7:
                    l0Var = new i0(this, tVar);
                    break;
                case 8:
                    l0Var = new n0(this, tVar);
                    break;
                case 9:
                    l0Var = new o0(this, tVar);
                    break;
                default:
                    l0Var = new d0(this, tVar);
                    break;
            }
        } else {
            l0Var = new v(this, tVar);
        }
        if (17 == tVar.f233110b) {
            ((com.tencent.mm.plugin.fts.t) this.f129461f).b(-131072, l0Var);
            return l0Var;
        }
        ((com.tencent.mm.plugin.fts.t) this.f129461f).b(-65536, l0Var);
        return l0Var;
    }

    @Override // es2.w
    public String getName() {
        return "FTS5SearchContactLogic";
    }

    @Override // es2.b
    public boolean h() throws NoSuchMethodException, SecurityException {
        if (!((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ra()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchContactLogic", "Create Fail!", null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchContactLogic", "Create Success!", null);
        this.f129462g = (ls2.b) ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ka(3);
        this.f129460e = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).f129183d;
        this.f129461f = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).f129184e;
        this.f129463h = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ma();
        this.f129464i = new HashSet();
        this.f129465m = new HashMap();
        this.f129466n = new HashMap();
        this.f129467o = new HashMap();
        try {
            Method declaredMethod = gl.b2.class.getDeclaredMethod("t1", new Class[0]);
            this.f129468p = declaredMethod;
            declaredMethod.setAccessible(true);
            ((com.tencent.mm.plugin.fts.t) this.f129460e).b(131072, new z(this, null));
            ((com.tencent.mm.plugin.fts.t) this.f129460e).b(131082, new s(this, null));
            ((com.tencent.mm.plugin.fts.t) this.f129460e).b(131092, new u(this, null));
            ((com.tencent.mm.plugin.fts.t) this.f129460e).b(Integer.MAX_VALUE, new w(this, null));
            ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().add(this.f129471s);
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().a(this.f129470r);
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().a(this.f129469q);
            ht4.o0 o0Var = this.f129472t;
            ((d40.a) ((e40.i) bv4.n0.c(e40.i.class))).f208062d.getClass();
            kz2.r.aa().add(o0Var);
            this.f129475w.c(600000L, 600000L);
            this.f129473u.alive();
            this.f129474v.alive();
            return true;
        } catch (NoSuchMethodException e16) {
            nh5.b bVar = new nh5.b("Can't find BaseContact.parseBuff method, class prototype has changed.");
            bVar.initCause(e16);
            throw bVar;
        }
    }

    @Override // es2.b
    public boolean i() {
        this.f129473u.dead();
        this.f129474v.dead();
        this.f129476x.d();
        this.f129475w.d();
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().e(this.f129470r);
        ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().remove(this.f129471s);
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().e(this.f129469q);
        ht4.o0 o0Var = this.f129472t;
        ((d40.a) ((e40.i) bv4.n0.c(e40.i.class))).f208062d.getClass();
        kz2.r.aa().remove(o0Var);
        HashMap map = this.f129465m;
        if (map != null) {
            map.clear();
        }
        HashSet hashSet = this.f129464i;
        if (hashSet != null) {
            hashSet.clear();
        }
        this.f129462g = null;
        this.f129460e = null;
        this.f129461f = null;
        return true;
    }

    public int j(String str, com.tencent.mm.storage.d3 d3Var, String str2, String[] strArr, byte[] bArr) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int i16;
        int i17;
        int i18;
        long j16;
        long j17;
        HashMap map;
        boolean z16;
        String strF;
        int i19;
        String[] strArr2 = strArr;
        String strS0 = d3Var.S0();
        String strF0 = d3Var.F0();
        String strI = es2.n.i(strF0, false);
        String strI2 = es2.n.i(strF0, true);
        String strI3 = es2.n.i(strS0, false);
        String strI4 = es2.n.i(strS0, true);
        long jB = ((com.tencent.mm.plugin.fts.p) this.f129463h).b(str);
        if (x8.K0(strS0)) {
            i16 = 0;
        } else {
            this.f129462g.s(131075, 5, 0L, str, jB, strS0);
            if (x8.K0(strI3)) {
                i16 = 1;
            } else {
                this.f129462g.s(131075, 6, 0L, str, jB, strI3);
                i16 = 2;
            }
            if (!x8.K0(strI4)) {
                this.f129462g.s(131075, 7, 0L, str, jB, strI4);
                i16++;
            }
        }
        if (x8.K0(strF0)) {
            i17 = 0;
        } else {
            i17 = 0;
            this.f129462g.s(131075, 1, 0L, str, jB, strF0);
            i16++;
            if (!x8.K0(strI3)) {
                this.f129462g.s(131075, 2, 0L, str, jB, strI);
                i16++;
            }
            if (!x8.K0(strI4)) {
                this.f129462g.s(131075, 3, 0L, str, jB, strI2);
                i16++;
            }
        }
        if (!(str2 == null ? "" : str2).contains(nt0.w1.s())) {
            return i16;
        }
        StringBuilder sb6 = new StringBuilder();
        if (strArr2 == null || strArr2.length <= 0) {
            i18 = i17;
            j16 = 0;
        } else {
            long length = strArr2.length;
            HashMap map2 = new HashMap();
            mn.a aVar = new mn.a();
            try {
                aVar.parseFrom(bArr);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FTS.FTS5SearchContactLogic", e16, "parse chatroom data", new Object[i17]);
            }
            Iterator it = aVar.f305921d.iterator();
            while (it.hasNext()) {
                mn.b bVar = (mn.b) it.next();
                if (!x8.K0(bVar.f305930e)) {
                    map2.put(bVar.f305929d, bVar.f305930e);
                }
            }
            HashMap map3 = new HashMap();
            StringBuilder sb7 = new StringBuilder("SELECT rowid, username, alias, conRemark, nickname , lvbuff, type FROM rcontact WHERE username IN ");
            HashMap map4 = es2.n.f223678a;
            StringBuilder sb8 = new StringBuilder(256);
            sb8.append('(');
            int length2 = strArr2.length;
            for (int i26 = i17; i26 < length2; i26++) {
                sb8.append(DatabaseUtils.sqlEscapeString(strArr2[i26]) + ',');
            }
            sb8.setCharAt(sb8.length() - 1, ')');
            sb7.append(sb8.toString());
            sb7.append(";");
            Cursor cursorD = ((com.tencent.mm.plugin.fts.p) this.f129463h).d(sb7.toString(), null, 2);
            while (cursorD.moveToNext()) {
                try {
                    com.tencent.mm.storage.d3 d3Var2 = new com.tencent.mm.storage.d3();
                    d3Var2.convertFrom(cursorD);
                    map3.put(d3Var2.h1(), d3Var2);
                } catch (Throwable th6) {
                    if (cursorD != null) {
                        cursorD.close();
                    }
                    throw th6;
                }
            }
            cursorD.close();
            int i27 = i17;
            int i28 = i27;
            while (i28 < strArr2.length) {
                StringBuilder sb9 = new StringBuilder();
                String str3 = strArr2[i28];
                com.tencent.mm.storage.d3 d3Var3 = (com.tencent.mm.storage.d3) map3.get(str3);
                if (d3Var3 == null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchContactLogic", "can not get chatroomMemberContact data memberUsername:%s i:%s", str3, Integer.valueOf(i28));
                    sb9.append("\u200b");
                    j17 = length;
                    map = map2;
                    z16 = false;
                } else {
                    String strF02 = d3Var3.F0();
                    String strS02 = d3Var3.S0();
                    int i29 = i27;
                    String strI5 = es2.n.i(strF02, false);
                    String strI6 = es2.n.i(strF02, true);
                    if (strF02 == null) {
                        strF02 = "\u2002";
                    }
                    sb9.append(strF02);
                    j17 = length;
                    sb9.append("\u200c");
                    sb9.append(strI5 == null ? "\u2002" : strI5);
                    sb9.append("\u200c");
                    sb9.append(strI6 == null ? "\u2002" : strI6);
                    sb9.append("\u200c");
                    String strI7 = es2.n.i(strS02, false);
                    String strI8 = es2.n.i(strS02, true);
                    if (strS02 == null) {
                        strS02 = "\u2002";
                    }
                    sb9.append(strS02);
                    sb9.append("\u200c");
                    if (strI7 == null) {
                        strI7 = "\u2002";
                    }
                    sb9.append(strI7);
                    sb9.append("\u200c");
                    sb9.append(strI8 == null ? "\u2002" : strI8);
                    sb9.append("\u200c");
                    String str4 = (String) map2.get(str3);
                    if (str4 == null) {
                        str4 = "\u2002";
                    }
                    sb9.append(str4);
                    sb9.append("\u200c");
                    try {
                        this.f129468p.invoke(d3Var3, new Object[0]);
                        map = map2;
                        z16 = false;
                    } catch (Exception e17) {
                        map = map2;
                        z16 = false;
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FTS.FTS5SearchContactLogic", e17, "Failed parsing RContact LVBuffer.", new Object[0]);
                    }
                    String str5 = d3Var3.f248410r1;
                    if (str5 == null) {
                        str5 = "\u2002";
                    }
                    sb9.append(str5);
                    sb9.append("\u200c");
                    if (!d3Var3.u2() || (strF = es2.n.f(str3, d3Var3.y0())) == null) {
                        strF = "\u2002";
                    }
                    sb9.append(strF);
                    sb9.append("\u200c");
                    if (sb9.indexOf("\u200b") >= 0) {
                        sb9 = new StringBuilder(sb9.toString().replace("\u200b", "\u2002"));
                        i19 = 1;
                    } else {
                        i19 = i29;
                    }
                    sb9.append("\u200b");
                    sb6.append((CharSequence) sb9);
                    i27 = i19;
                }
                i28++;
                map2 = map;
                strArr2 = strArr;
                length = j17;
            }
            i18 = i27;
            j16 = length;
        }
        if (sb6.length() > 0) {
            sb6.setLength(sb6.length() - 1);
            this.f129462g.s(131075, 38, j16, str, jB, sb6.toString());
            i16++;
        }
        if (i18 != 0) {
            ql3.f.INSTANCE.idkeyStat(146L, 29L, 1L, false);
        }
        return i16;
    }

    public int k(com.tencent.mm.storage.d3 d3Var) {
        int i16;
        String str;
        byte[] bArr;
        if (!com.tencent.mm.storage.d3.E4(d3Var.h1())) {
            return l(d3Var);
        }
        Cursor cursorD = ((com.tencent.mm.plugin.fts.p) this.f129463h).d(String.format("SELECT memberlist, roomdata, chatroomStatus FROM %s WHERE chatroomname = ?", "chatroom"), new String[]{d3Var.h1()}, 2);
        try {
            if (cursorD.moveToNext()) {
                String string = cursorD.getString(0);
                byte[] blob = cursorD.getBlob(1);
                i16 = cursorD.getInt(2);
                bArr = blob;
                str = string;
            } else {
                i16 = 0;
                str = null;
                bArr = null;
            }
            cursorD.close();
            if (!x8.K0(str) && bArr != null) {
                ht4.e0 e0Var = com.tencent.mm.storage.e2.V1;
                if (!((((long) i16) & 2) == 2)) {
                    String[] strArrSplit = es2.c.f223647a.split(str);
                    Arrays.sort(strArrSplit, new r(this));
                    int iP = p(d3Var.h1(), strArrSplit);
                    if (iP > 0) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchContactLogic", "updateChatroomMember %s %d", d3Var.h1(), Integer.valueOf(iP));
                    }
                    return j(d3Var.h1(), d3Var, str, strArrSplit, bArr);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchContactLogic", "error chatroom data %s", d3Var.h1());
            int iP2 = p(d3Var.h1(), null);
            if (iP2 > 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchContactLogic", "updateChatroomMember %s %d", d3Var.h1(), Integer.valueOf(iP2));
            }
            return 0;
        } catch (Throwable th6) {
            if (cursorD != null) {
                cursorD.close();
            }
            throw th6;
        }
    }

    public int l(com.tencent.mm.storage.d3 d3Var) throws JSONException {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        long j16;
        String strC1;
        int i16;
        int i17;
        String str6;
        String str7;
        ArrayList arrayList;
        String str8;
        char c16;
        int i18;
        int i19;
        int i26;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        int i27;
        int i28;
        int i29;
        Cursor cursor;
        ArrayList arrayList2;
        long j17 = d3Var.f61774x2;
        String strH1 = d3Var.h1();
        String strY0 = d3Var.y0();
        String strS0 = d3Var.S0();
        int i36 = 0;
        String strI = es2.n.i(strS0, false);
        String strI2 = es2.n.i(strS0, true);
        String strF0 = d3Var.F0();
        String strI3 = es2.n.i(strF0, false);
        String strI4 = es2.n.i(strF0, true);
        String str21 = d3Var.f248410r1;
        String strK0 = d3Var.K0();
        String str22 = d3Var.f248423x1;
        int iL1 = d3Var.l1();
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.u2 u2Var = com.tencent.mm.storage.d3.F2;
        String str23 = null;
        if ((iL1 & 8) != 0) {
            int i37 = d3Var.p2() ? 2097171 : 131076;
            ((nt0.h0) ((s6) bv4.n0.c(s6.class))).getClass();
            try {
                arrayList2 = bu0.x2.Ka().g1(strH1).K0(false).b().f383012a;
            } catch (Exception unused) {
                arrayList2 = new ArrayList();
            }
            i16 = i37;
            str = "\u200b";
            str2 = str22;
            str3 = str21;
            str4 = strF0;
            str5 = strS0;
            j16 = jCurrentTimeMillis;
            i17 = 0;
            strC1 = x8.c1(arrayList2, "\u200b");
        } else {
            if (com.tencent.mm.storage.d3.d4(strH1)) {
                str = "\u200b";
                str2 = str22;
                str3 = str21;
                str4 = strF0;
                str5 = strS0;
                i19 = 131081;
            } else {
                jCurrentTimeMillis = ((com.tencent.mm.plugin.fts.p) this.f129463h).b(strH1);
                if (strK0 == null || strK0.length() <= 0) {
                    str = "\u200b";
                    str2 = str22;
                    str3 = str21;
                    str4 = strF0;
                    str5 = strS0;
                    j16 = jCurrentTimeMillis;
                    strC1 = "";
                    i16 = 131072;
                    i17 = 0;
                } else {
                    if (strK0.endsWith("\u0000")) {
                        strK0 = strK0.substring(0, strK0.length() - 1);
                    }
                    if (strK0.length() == 0) {
                        str = "\u200b";
                        str2 = str22;
                        str3 = str21;
                        str4 = strF0;
                        str5 = strS0;
                        i18 = 0;
                    } else {
                        String[] strArrSplit = es2.c.f223653g.split(strK0);
                        if (strArrSplit.length != 0) {
                            arrayList = new ArrayList(strArrSplit.length);
                            int i38 = 0;
                            for (int length = strArrSplit.length; i38 < length; length = length) {
                                arrayList.add(Long.valueOf(x8.U(strArrSplit[i38], 0L)));
                                i38++;
                                str22 = str22;
                                strF0 = strF0;
                            }
                            str6 = str22;
                            str7 = strF0;
                        } else {
                            str6 = str22;
                            str7 = strF0;
                            arrayList = null;
                        }
                        List list = (List) this.f129467o.get(strH1);
                        if (list == null) {
                            ls2.b bVar = this.f129462g;
                            bVar.f300240w.bindString(1, strH1);
                            bVar.f300240w.execute();
                            if (arrayList == null || arrayList.isEmpty()) {
                                str8 = str21;
                            } else {
                                ls2.b bVar2 = this.f129462g;
                                bVar2.getClass();
                                if (arrayList.isEmpty()) {
                                    str8 = str21;
                                } else {
                                    boolean zM = ((com.tencent.mm.plugin.fts.o) bVar2.f223637f).m();
                                    if (!zM) {
                                        ((com.tencent.mm.plugin.fts.o) bVar2.f223637f).a();
                                    }
                                    bVar2.f300238u.bindString(1, strH1);
                                    for (Iterator it = arrayList.iterator(); it.hasNext(); it = it) {
                                        bVar2.f300238u.bindLong(2, ((Long) it.next()).longValue());
                                        bVar2.f300238u.execute();
                                        str21 = str21;
                                    }
                                    str8 = str21;
                                    if (!zM) {
                                        ((com.tencent.mm.plugin.fts.o) bVar2.f223637f).d();
                                    }
                                }
                                this.f129467o.put(strH1, arrayList);
                            }
                            c16 = 2;
                        } else {
                            str8 = str21;
                            if (arrayList == null || arrayList.isEmpty()) {
                                c16 = 2;
                                ls2.b bVar3 = this.f129462g;
                                bVar3.f300240w.bindString(1, strH1);
                                bVar3.f300240w.execute();
                                this.f129467o.remove(strH1);
                            } else {
                                HashSet hashSet = new HashSet(list);
                                Iterator it5 = arrayList.iterator();
                                while (it5.hasNext()) {
                                    long jLongValue = ((Long) it5.next()).longValue();
                                    if (!hashSet.remove(Long.valueOf(jLongValue))) {
                                        ls2.b bVar4 = this.f129462g;
                                        bVar4.f300238u.bindString(1, strH1);
                                        bVar4.f300238u.bindLong(2, jLongValue);
                                        bVar4.f300238u.execute();
                                        it5 = it5;
                                    }
                                }
                                Iterator it6 = hashSet.iterator();
                                while (it6.hasNext()) {
                                    long jLongValue2 = ((Long) it6.next()).longValue();
                                    ls2.b bVar5 = this.f129462g;
                                    bVar5.f300239v.bindString(1, strH1);
                                    bVar5.f300239v.bindLong(2, jLongValue2);
                                    bVar5.f300239v.execute();
                                }
                                c16 = 2;
                                this.f129467o.put(strH1, arrayList);
                            }
                        }
                        List listC = ((com.tencent.mm.plugin.fts.p) this.f129463h).c(strK0);
                        if (((ArrayList) listC).size() == 0) {
                            str = "\u200b";
                            str5 = strS0;
                            str2 = str6;
                            str4 = str7;
                            str3 = str8;
                            i36 = 0;
                            i18 = 0;
                        } else {
                            str = "\u200b";
                            str2 = str6;
                            str3 = str8;
                            str4 = str7;
                            str5 = strS0;
                            i18 = 0;
                            this.f129462g.s(131072, 11, j17, strH1, jCurrentTimeMillis, x8.c1(listC, "\u200b"));
                            i36 = 1;
                        }
                    }
                    i36 += i18;
                    i19 = 131072;
                }
            }
            i16 = i19;
            j16 = jCurrentTimeMillis;
            i17 = i36;
            strC1 = "";
        }
        String strF = es2.n.f(strH1, strY0);
        if (strF == null || strF.length() == 0) {
            i26 = i16;
            str9 = strC1;
        } else {
            i26 = i16;
            str9 = strC1;
            this.f129462g.s(i16, 15, j17, strH1, j16, strF);
            i17++;
        }
        if (str4 == null || str4.length() == 0) {
            str10 = strI;
            str11 = strI2;
            str12 = null;
            str13 = null;
            str14 = null;
            str15 = str5;
        } else {
            str12 = strI;
            str13 = strI2;
            str10 = strI3;
            str11 = strI4;
            str15 = str4;
            str14 = str5;
        }
        if (str15 == null || str15.length() == 0) {
            str16 = str12;
            str17 = str13;
        } else {
            String str24 = str15.equalsIgnoreCase(str10) ? null : str10;
            String str25 = (str24 == null || str24.length() == 0 || str24.equalsIgnoreCase(str11)) ? null : str11;
            String str26 = str24;
            str16 = str12;
            str17 = str13;
            this.f129462g.s(i26, 1, j17, strH1, j16, str15);
            if (str26 != null && str26.length() != 0) {
                this.f129462g.s(i26, 2, j17, strH1, j16, str26);
            }
            if (str25 != null && str25.length() != 0) {
                this.f129462g.s(i26, 3, j17, strH1, j16, str25);
            }
            i17 += 3;
        }
        if (str14 != null && str14.length() != 0) {
            if (str14.equalsIgnoreCase(str16)) {
                str16 = null;
            }
            if (str16 != null && str16.length() != 0) {
                String str27 = str17;
                if (!str16.equalsIgnoreCase(str27)) {
                    str23 = str27;
                }
            }
            this.f129462g.s(i26, 5, j17, strH1, j16, str14);
            if (str16 != null && str16.length() != 0) {
                this.f129462g.s(i26, 6, j17, strH1, j16, str16);
            }
            if (str23 != null && str23.length() != 0) {
                this.f129462g.s(i26, 7, j17, strH1, j16, str23);
            }
            i17 += 3;
        }
        if (str3 != null && str3.length() > 0) {
            this.f129462g.s(i26, 4, j17, strH1, j16, str3);
            i17++;
        }
        int i39 = i26;
        if (i39 == 131072) {
            if (x8.K0(str2)) {
                str18 = str;
                Cursor cursorD = ((com.tencent.mm.plugin.fts.p) this.f129463h).d("SELECT moblie FROM addr_upload2 WHERE username=?;", new String[]{strH1}, 2);
                if (cursorD.moveToFirst()) {
                    cursor = cursorD;
                    this.f129462g.s(i39, 16, j17, strH1, j16, cursorD.getString(0));
                    i17++;
                } else {
                    cursor = cursorD;
                }
                cursor.close();
            } else {
                str18 = str;
                this.f129462g.s(i39, 16, j17, strH1, j16, str2.replace(d3Var.D1 == 0 ? "," : "\uff0c", str18));
                i17++;
            }
            String str28 = d3Var.W;
            String str29 = ((HashSet) f129459y).contains(str28) ? "" : str28;
            if (str29 != null && str29.length() != 0) {
                this.f129462g.s(i39, 18, j17, strH1, j16, str29);
                i17++;
            }
            String str30 = d3Var.X;
            if (str30 != null && str30.length() != 0) {
                this.f129462g.s(i39, 17, j17, strH1, j16, str30);
                i17++;
            }
        } else {
            str18 = str;
        }
        if ((i39 == 131076 || i39 == 2097171) && !x8.K0(str9)) {
            String str31 = str9;
            this.f129462g.s(i39, 19, j17, strH1, j16, str31);
            i17++;
            String strI5 = es2.n.i(str31, false);
            if (x8.K0(strI5)) {
                str19 = str18;
                str20 = str31;
            } else {
                str19 = str18;
                str20 = str31;
                this.f129462g.s(i39, 20, j17, strH1, j16, strI5);
                i17++;
            }
            String strI6 = es2.n.i(str20, true);
            if (x8.K0(strI6)) {
                i27 = 1;
            } else {
                i27 = 1;
                this.f129462g.s(i39, 21, j17, strH1, j16, strI6);
                i17++;
            }
        } else {
            str19 = str18;
            i27 = 1;
        }
        if (i39 != 131081) {
            return i17;
        }
        String str32 = d3Var.C1;
        if (!x8.K0(str32)) {
            LinkedList linkedList = new LinkedList();
            try {
                JSONArray jSONArrayOptJSONArray = new JSONObject(str32).optJSONArray("custom_info");
                if (jSONArrayOptJSONArray != null) {
                    for (int i46 = 0; i46 < jSONArrayOptJSONArray.length(); i46++) {
                        JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i46);
                        mx0.d0 d0Var = new mx0.d0();
                        d0Var.a(jSONObject);
                        linkedList.add(d0Var);
                    }
                }
                i28 = 0;
            } catch (JSONException e16) {
                i28 = 0;
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.OpenIMCustomDetail", e16, "parse", new Object[0]);
            }
            StringBuffer stringBuffer = new StringBuffer();
            for (int i47 = i28; i47 < linkedList.size(); i47++) {
                Iterator it7 = ((mx0.d0) linkedList.get(i47)).f307428b.iterator();
                while (it7.hasNext()) {
                    String strA = ((mx0.e0) it7.next()).a(d3Var.V0());
                    if (!x8.K0(strA)) {
                        stringBuffer.append(strA);
                        stringBuffer.append("\u200c");
                    }
                }
                stringBuffer.append(str19);
            }
            if (!x8.K0(stringBuffer.toString())) {
                this.f129462g.s(131081, 51, d3Var.f61774x2, d3Var.h1(), j16, stringBuffer.toString());
                i29 = i27;
            }
            return i17 + i29;
        }
        i28 = 0;
        i29 = i28;
        return i17 + i29;
    }

    public boolean m(String str) {
        return (x8.K0(str) || str.endsWith("@stranger") || str.endsWith("@qqim") || str.endsWith("@app") || com.tencent.mm.storage.d3.g4(str) || str.contains(",") || str.endsWith("@gamelifesess") || str.endsWith("@gamelife") || str.endsWith("@gamelifehistory")) ? false : true;
    }

    public boolean n(com.tencent.mm.storage.d3 d3Var) {
        String strH1 = d3Var.h1();
        if (!o(d3Var) || !m(strH1) || com.tencent.mm.storage.d3.L3(strH1) || com.tencent.mm.storage.d3.N3(strH1)) {
            return false;
        }
        if (d3Var.u2()) {
            return true;
        }
        if (d3Var.t2() || d3Var.o2()) {
            return false;
        }
        com.tencent.mm.plugin.fts.p pVar = (com.tencent.mm.plugin.fts.p) this.f129463h;
        pVar.getClass();
        Cursor cursorD = pVar.d(String.format("SELECT 1 FROM rconversation WHERE username = ?", new Object[0]), new String[]{strH1}, 2);
        try {
            boolean zMoveToNext = cursorD.moveToNext();
            cursorD.close();
            return zMoveToNext;
        } catch (Throwable th6) {
            if (cursorD != null) {
                cursorD.close();
            }
            throw th6;
        }
    }

    public boolean o(com.tencent.mm.storage.d3 d3Var) {
        if ((d3Var.x2() && !"notifymessage".equals(d3Var.h1())) || d3Var.r2() || d3Var.L0() != 0) {
            return false;
        }
        if (d3Var.u2()) {
            return true;
        }
        return (d3Var.t2() || d3Var.o2()) ? false : true;
    }

    public int p(String str, String[] strArr) {
        int iSimpleQueryForLong;
        String[] strArr2 = (String[]) this.f129466n.get(str);
        this.f129462g.h();
        if (strArr2 == null) {
            ls2.b bVar = this.f129462g;
            bVar.f300237t.bindString(1, str);
            bVar.f300237t.execute();
            iSimpleQueryForLong = ((int) this.f129462g.f300241x.simpleQueryForLong()) + 0;
            if (strArr != null) {
                this.f129462g.J(str, strArr);
                this.f129466n.put(str, strArr);
                iSimpleQueryForLong += strArr.length;
            }
        } else if (strArr == null) {
            ls2.b bVar2 = this.f129462g;
            bVar2.f300237t.bindString(1, str);
            bVar2.f300237t.execute();
            iSimpleQueryForLong = ((int) this.f129462g.f300241x.simpleQueryForLong()) + 0;
            this.f129466n.remove(str);
        } else {
            HashSet hashSet = new HashSet(Arrays.asList(strArr2));
            int i16 = 0;
            for (String str2 : strArr) {
                if (!hashSet.remove(str2)) {
                    ls2.b bVar3 = this.f129462g;
                    bVar3.f300235r.bindString(1, str);
                    bVar3.f300235r.bindString(2, str2);
                    bVar3.f300235r.execute();
                    i16++;
                }
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                ls2.b bVar4 = this.f129462g;
                bVar4.f300236s.bindString(1, str);
                bVar4.f300236s.bindString(2, str3);
                bVar4.f300236s.execute();
                i16++;
            }
            this.f129466n.put(str, strArr);
            iSimpleQueryForLong = i16;
        }
        this.f129462g.j();
        return iSimpleQueryForLong;
    }
}
