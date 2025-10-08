package com.tencent.mm.plugin.fts.logic;

import android.database.Cursor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public class u extends fs2.c {
    public int A;
    public final /* synthetic */ v0 B;

    /* renamed from: p, reason: collision with root package name */
    public HashSet f129435p;

    /* renamed from: y, reason: collision with root package name */
    public int f129444y;

    /* renamed from: z, reason: collision with root package name */
    public int f129445z;

    /* renamed from: n, reason: collision with root package name */
    public final HashMap f129433n = new HashMap();

    /* renamed from: o, reason: collision with root package name */
    public final HashSet f129434o = new HashSet();

    /* renamed from: q, reason: collision with root package name */
    public final HashMap f129436q = new HashMap();

    /* renamed from: r, reason: collision with root package name */
    public long f129437r = -1;

    /* renamed from: s, reason: collision with root package name */
    public long f129438s = -1;

    /* renamed from: t, reason: collision with root package name */
    public int f129439t = 0;

    /* renamed from: u, reason: collision with root package name */
    public int f129440u = 0;

    /* renamed from: v, reason: collision with root package name */
    public int f129441v = 0;

    /* renamed from: w, reason: collision with root package name */
    public int f129442w = 0;

    /* renamed from: x, reason: collision with root package name */
    public int f129443x = 0;

    public u(v0 v0Var, l lVar) {
        this.B = v0Var;
    }

    @Override // fs2.c
    public String getName() {
        return "BuildContactIndexTask";
    }

    @Override // fs2.c
    public boolean i() throws IllegalAccessException, InterruptedException, IllegalArgumentException, InvocationTargetException {
        int iL;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchContactLogic", "Start building contact index.", null);
        o("start");
        HashSet hashSet = this.f129435p;
        HashSet hashSet2 = this.f129434o;
        HashMap map = this.f129433n;
        v0 v0Var = this.B;
        if (hashSet == null) {
            this.f129435p = new HashSet();
            Cursor cursorF = v0Var.f129462g.F(es2.d.f223662i, true, false, true, false, true);
            while (cursorF.moveToNext()) {
                String string = cursorF.getString(1);
                int i16 = cursorF.getInt(2);
                long j16 = cursorF.getLong(0);
                if (i16 == 1) {
                    List arrayList = (List) map.get(string);
                    if (arrayList == null) {
                        arrayList = new ArrayList(16);
                        map.put(string, arrayList);
                    }
                    arrayList.add(Long.valueOf(j16));
                } else {
                    this.f129435p.add(string);
                    if (i16 == 2) {
                        hashSet2.add(string);
                    }
                }
            }
            cursorF.close();
            this.f129444y = map.size();
            this.f129445z = hashSet2.size();
            int size = this.f129435p.size();
            this.A = size;
            if (size < 5) {
                this.f233041h |= 1;
            }
        }
        o("getBuildContact");
        if (Thread.interrupted() || this.f233039f) {
            throw new InterruptedException();
        }
        if (map.size() > 0) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                arrayList2.addAll((List) it.next());
            }
            map.clear();
            v0Var.f129462g.m(arrayList2);
        }
        o("deleteDirtyContact");
        if (Thread.interrupted() || this.f233039f) {
            throw new InterruptedException();
        }
        if (hashSet2.size() > 0) {
            Iterator it5 = hashSet2.iterator();
            while (it5.hasNext()) {
                String str = (String) it5.next();
                v0Var.f129462g.I(str, ((com.tencent.mm.plugin.fts.p) v0Var.f129463h).b(str));
            }
            hashSet2.clear();
        }
        o("updateTimestampContact");
        if (Thread.interrupted() || this.f233039f) {
            throw new InterruptedException();
        }
        Cursor cursorD = ((com.tencent.mm.plugin.fts.p) v0Var.f129463h).d("SELECT ROWID, username, alias, conRemark, nickname, verifyFlag, type, lvbuff, contactLabelIds FROM rcontact WHERE ROWID > ? AND deleteFlag=0 ORDER BY ROWID;", new String[]{Long.toString(this.f129437r)}, 2);
        int i17 = 50;
        while (true) {
            boolean zMoveToNext = cursorD.moveToNext();
            HashMap map2 = this.f129436q;
            if (!zMoveToNext) {
                cursorD.close();
                v0Var.f129462g.j();
                o("buildWXContact");
                if (Thread.interrupted() || this.f233039f) {
                    throw new InterruptedException();
                }
                Cursor cursorD2 = ((com.tencent.mm.plugin.fts.p) v0Var.f129463h).d("SELECT rowid, chatroomname, memberlist, roomdata FROM chatroom WHERE ROWID > ? ORDER BY ROWID;", new String[]{Long.toString(this.f129438s)}, 2);
                int iP = 50;
                while (cursorD2.moveToNext()) {
                    if (Thread.interrupted() || this.f233039f) {
                        cursorD2.close();
                        v0Var.f129462g.j();
                        throw new InterruptedException();
                    }
                    this.f129438s = cursorD2.getLong(0);
                    String string2 = cursorD2.getString(1);
                    if (!this.f129435p.remove(string2)) {
                        com.tencent.mm.storage.d3 d3Var = (com.tencent.mm.storage.d3) map2.get(string2);
                        if (d3Var == null) {
                            this.f129443x++;
                        } else {
                            String string3 = cursorD2.getString(2);
                            byte[] blob = cursorD2.getBlob(3);
                            try {
                                String[] strArrSplit = es2.c.f223647a.split(string3);
                                Arrays.sort(strArrSplit, new t(this));
                                iP = iP + v0Var.p(string2, strArrSplit) + this.B.j(string2, d3Var, string3, strArrSplit, blob);
                                this.f129439t++;
                            } catch (Exception e16) {
                                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FTS.FTS5SearchContactLogic", e16, "Build contact index failed with exception.\n", new Object[0]);
                                this.f129443x++;
                            }
                            if (iP >= 50) {
                                v0Var.f129462g.j();
                                v0Var.f129462g.h();
                                iP = 0;
                            }
                        }
                    }
                }
                cursorD2.close();
                v0Var.f129462g.j();
                o("buildChatroomContact");
                if (Thread.interrupted() || this.f233039f) {
                    throw new InterruptedException();
                }
                this.f129441v = this.f129435p.size();
                Iterator it6 = this.f129435p.iterator();
                while (it6.hasNext()) {
                    String str2 = (String) it6.next();
                    ls2.b bVar = v0Var.f129462g;
                    int[] iArr = es2.d.f223662i;
                    bVar.e0(iArr, str2);
                    ((com.tencent.mm.plugin.fts.d0) bv4.n0.c(com.tencent.mm.plugin.fts.d0.class)).Pa().f129278g.e0(iArr, str2);
                }
                this.f129435p.clear();
                map2.clear();
                o("deleteUnusedContact");
                return true;
            }
            if (Thread.interrupted() || this.f233039f) {
                break;
            }
            long j17 = cursorD.getLong(0);
            this.f129437r = j17;
            com.tencent.mm.storage.d3 d3Var2 = new com.tencent.mm.storage.d3();
            d3Var2.f61774x2 = j17;
            d3Var2.c2(cursorD.getString(1));
            d3Var2.u1(cursorD.getString(2));
            d3Var2.y1(cursorD.getString(3));
            d3Var2.U1(cursorD.getString(4));
            d3Var2.e2(cursorD.getInt(5));
            d3Var2.l3(cursorD.getInt(6));
            d3Var2.T1(cursorD.getBlob(7));
            d3Var2.H1(cursorD.getString(8));
            d3Var2.K1(0);
            if (com.tencent.mm.storage.d3.E4(d3Var2.h1())) {
                map2.put(d3Var2.h1(), d3Var2);
            } else if (v0Var.n(d3Var2) && !this.f129435p.remove(d3Var2.h1())) {
                if (i17 >= 50) {
                    v0Var.f129462g.j();
                    v0Var.f129462g.h();
                    iL = 0;
                } else {
                    iL = i17;
                }
                try {
                    if (!com.tencent.mm.storage.d3.E4(d3Var2.h1())) {
                        try {
                            v0Var.f129468p.invoke(d3Var2, new Object[0]);
                        } catch (Exception e17) {
                            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FTS.FTS5SearchContactLogic", e17, "Failed parsing RContact LVBuffer.", new Object[0]);
                        }
                        d3Var2.L4();
                    }
                    iL += v0Var.l(d3Var2);
                    this.f129440u++;
                } catch (Exception e18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FTS.FTS5SearchContactLogic", e18, "Build contact index failed with exception.\n", new Object[0]);
                    this.f129442w++;
                }
                i17 = iL;
            }
        }
        cursorD.close();
        v0Var.f129462g.j();
        throw new InterruptedException();
    }

    @Override // fs2.c
    public String j() {
        return String.format("{build: %d newContact: %d, newChatroom: %d, remove: %d, dirty: %d, timestamp: %d, failContact: %d, failChatroom}", Integer.valueOf(this.A), Integer.valueOf(this.f129440u), Integer.valueOf(this.f129439t), Integer.valueOf(this.f129441v), Integer.valueOf(this.f129444y), Integer.valueOf(this.f129445z), Integer.valueOf(this.f129442w), Integer.valueOf(this.f129443x));
    }

    @Override // fs2.c
    public int k() {
        return 1;
    }
}
