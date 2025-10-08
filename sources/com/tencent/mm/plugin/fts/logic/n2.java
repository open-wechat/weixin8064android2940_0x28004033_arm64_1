package com.tencent.mm.plugin.fts.logic;

import android.database.Cursor;
import android.database.CursorWrapper;
import android.util.Pair;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.b4;
import com.tencent.tav.coremedia.TimeUtil;
import com.tencent.wcdb.core.Database;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.ListIterator;

/* loaded from: classes9.dex */
public class n2 extends fs2.c {

    /* renamed from: n, reason: collision with root package name */
    public HashSet f129370n = null;

    /* renamed from: o, reason: collision with root package name */
    public ArrayList f129371o = null;

    /* renamed from: p, reason: collision with root package name */
    public long f129372p = Database.DictDefaultMatchValue;

    /* renamed from: q, reason: collision with root package name */
    public long f129373q = -1;

    /* renamed from: r, reason: collision with root package name */
    public int f129374r = 0;

    /* renamed from: s, reason: collision with root package name */
    public int f129375s = 0;

    /* renamed from: t, reason: collision with root package name */
    public int f129376t = 0;

    /* renamed from: u, reason: collision with root package name */
    public int f129377u = 0;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ x2 f129378v;

    public n2(x2 x2Var, FTS5SearchServiceNotifyLogic$1 fTS5SearchServiceNotifyLogic$1) {
        this.f129378v = x2Var;
    }

    @Override // fs2.c
    public String getName() {
        return "BuildServiceNotifyIndexTask";
    }

    @Override // fs2.c
    public boolean i() throws InterruptedException {
        int i16;
        int i17;
        int i18 = 0;
        FTS5SearchServiceNotifyLogic$1 fTS5SearchServiceNotifyLogic$1 = null;
        String str = "MicroMsg.FTS.FTS5SearchServiceNotifyLogic";
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_android_close_wxpay_search_recreate, false)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchServiceNotifyLogic", "BuildServiceNotifyIndexTask is disable by abtest", null);
            return false;
        }
        this.f129372p = ((com.tencent.mm.plugin.fts.o) this.f129378v.f129498h.f223637f).k(-201L, Database.DictDefaultMatchValue);
        this.f129373q = ((b4) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ma()).e0("");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchServiceNotifyLogic", "Start building service notify index, last createTime: %s last from createTime: %s", Long.valueOf(this.f129372p), Long.valueOf(this.f129373q));
        int i19 = 2;
        int i26 = 1;
        if (this.f129370n == null) {
            this.f129370n = new HashSet();
            this.f129371o = new ArrayList();
            Cursor cursorF = this.f129378v.f129498h.F(es2.d.f223658e, true, true, false, true, true);
            while (cursorF.moveToNext()) {
                long j16 = cursorF.getLong(0);
                long j17 = cursorF.getLong(1);
                long j18 = cursorF.getLong(2);
                if (cursorF.getInt(3) == -1) {
                    this.f129371o.add(Long.valueOf(j16));
                } else if (j18 <= this.f129372p) {
                    this.f129370n.add(new Pair(Long.valueOf(j17), Long.valueOf(j18)));
                }
            }
            cursorF.close();
        }
        if (Thread.interrupted() || this.f233039f) {
            throw new InterruptedException();
        }
        String[] strArr = new String[3];
        ArrayList arrayList = new ArrayList();
        int i27 = Integer.MAX_VALUE;
        while (i27 >= 50) {
            strArr[i18] = Long.toString(this.f129372p);
            strArr[i26] = Long.toString(this.f129373q);
            strArr[i19] = Integer.toString(this.f129374r);
            ((com.tencent.mm.plugin.fts.p) this.f129378v.f129497g).getClass();
            rg0.j1.i();
            Cursor cursorA = rg0.j1.u().f345459f.a("SELECT msgId, createTime, content, type, isSend, talker FROM message WHERE (talker = 'notifymessage' OR talker = 'gh_3dfda90e39d6') AND createTime<=? AND createTime>? ORDER BY createTime DESC, msgId DESC LIMIT 50 OFFSET ?;", strArr, i18);
            long j19 = 0;
            int i28 = i18;
            while (cursorA.moveToNext()) {
                r2 r2Var = new r2(this.f129378v, fTS5SearchServiceNotifyLogic$1);
                r2Var.f129405a = cursorA.getLong(i18);
                r2Var.f129407c = cursorA.getLong(i26);
                r2Var.f129408d = cursorA.getString(i19);
                cursorA.getInt(3);
                cursorA.getInt(4);
                String string = cursorA.getString(5);
                r2Var.f129406b = string;
                if ("gh_3dfda90e39d6".equals(string)) {
                    r2Var.f129409e = 57;
                } else if ("notifymessage".equals(r2Var.f129406b)) {
                    r2Var.f129409e = 56;
                } else {
                    fTS5SearchServiceNotifyLogic$1 = null;
                }
                r2Var.a();
                if (((x8.K0(r2Var.f129410f) ? 1 : 0) ^ i26) != 0) {
                    arrayList.add(r2Var);
                }
                j19 = r2Var.f129407c;
                i28++;
                fTS5SearchServiceNotifyLogic$1 = null;
            }
            cursorA.close();
            if (Thread.interrupted() || this.f233039f) {
                throw new InterruptedException();
            }
            int size = arrayList.size();
            if (size == 0) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "build msgRecList size %d offset %s", Integer.valueOf(size), Integer.valueOf(this.f129374r));
            } else {
                int i29 = size - 1;
                str = str;
                com.tencent.mm.sdk.platformtools.m2.j(str, "build msgRecList size %d Id FROM %d to %d Time FROM %s to %s offset %s", Integer.valueOf(size), Long.valueOf(((r2) arrayList.get(i18)).f129405a), Long.valueOf(((r2) arrayList.get(i29)).f129405a), qp4.m1.d(TimeUtil.YYYY2MM2DD_HH1MM1SS, ((r2) arrayList.get(i18)).f129407c / 1000), qp4.m1.d(TimeUtil.YYYY2MM2DD_HH1MM1SS, ((r2) arrayList.get(i29)).f129407c / 1000), Integer.valueOf(this.f129374r));
            }
            if (size > 0) {
                this.f129378v.f129498h.h();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    r2 r2Var2 = (r2) it.next();
                    long j26 = r2Var2.f129405a;
                    int i36 = i28;
                    long j27 = r2Var2.f129407c;
                    if (j27 == this.f129372p) {
                        this.f129374r++;
                    } else {
                        this.f129372p = j27;
                        this.f129374r = 0;
                    }
                    if (!this.f129370n.remove(new Pair(Long.valueOf(j26), Long.valueOf(j27)))) {
                        try {
                            ls2.h hVar = this.f129378v.f129498h;
                            int i37 = r2Var2.f129409e;
                            String str2 = r2Var2.f129406b;
                            String str3 = str2 == null ? "" : str2;
                            String str4 = r2Var2.f129410f;
                            String str5 = str4 == null ? "" : str4;
                            String str6 = r2Var2.f129411g;
                            hVar.J(524288, i37, j26, str3, j27, str5, str6 == null ? "" : str6);
                            this.f129375s++;
                        } catch (Exception e16) {
                            com.tencent.mm.sdk.platformtools.m2.n(str, e16, "Build message index failed with exception. \n%s", r2Var2.f129410f);
                            this.f129377u++;
                        }
                    }
                    i28 = i36;
                }
                i17 = i28;
                this.f129378v.f129498h.j();
                this.f129378v.f129498h.H(-201L, this.f129372p);
            } else {
                i17 = i28;
                this.f129372p = j19;
                this.f129374r = 0;
            }
            arrayList.clear();
            if (Thread.interrupted() || this.f233039f) {
                throw new InterruptedException();
            }
            i27 = i17;
            fTS5SearchServiceNotifyLogic$1 = null;
            i18 = 0;
            i19 = 2;
            i26 = 1;
        }
        Iterator it5 = this.f129370n.iterator();
        int i38 = 50;
        while (it5.hasNext()) {
            if (Thread.interrupted() || this.f233039f) {
                this.f129378v.f129498h.j();
                throw new InterruptedException();
            }
            if (i38 >= 50) {
                this.f129378v.f129498h.j();
                this.f129378v.f129498h.h();
                i16 = 0;
            } else {
                i16 = i38;
            }
            Pair pair = (Pair) it5.next();
            ls2.h hVar2 = this.f129378v.f129498h;
            int[] iArr = es2.d.f223658e;
            long jLongValue = ((Long) pair.first).longValue();
            long jLongValue2 = ((Long) pair.second).longValue();
            hVar2.getClass();
            ArrayList arrayList2 = new ArrayList(4);
            Cursor cursorO = ((com.tencent.mm.plugin.fts.o) hVar2.f223637f).o(String.format("SELECT docid FROM %s WHERE type IN " + es2.n.l(iArr) + " AND entity_id=? AND timestamp=?;", hVar2.q()), new String[]{Long.toString(jLongValue), Long.toString(jLongValue2)});
            while (true) {
                CursorWrapper cursorWrapper = (CursorWrapper) cursorO;
                if (cursorWrapper.moveToNext()) {
                    arrayList2.add(Long.valueOf(cursorWrapper.getLong(0)));
                }
            }
            ((com.tencent.mm.plugin.fts.e) cursorO).close();
            hVar2.m(arrayList2);
            this.f129376t++;
            it5.remove();
            i38 = i16 + 1;
        }
        this.f129378v.f129498h.j();
        ArrayList arrayList3 = this.f129371o;
        ListIterator listIterator = arrayList3.listIterator(arrayList3.size());
        int i39 = 50;
        while (listIterator.hasPrevious()) {
            if (Thread.interrupted() || this.f233039f) {
                this.f129378v.f129498h.j();
                throw new InterruptedException();
            }
            if (i39 >= 50) {
                this.f129378v.f129498h.j();
                this.f129378v.f129498h.h();
                i39 = 0;
            }
            this.f129378v.f129498h.l(((Long) listIterator.previous()).longValue());
            i39++;
            this.f129376t++;
            listIterator.remove();
        }
        this.f129378v.f129498h.H(-201L, this.f129372p - 1);
        this.f129378v.f129498h.j();
        this.f129378v.f129499i = false;
        return true;
    }

    @Override // fs2.c
    public String j() {
        return String.format("{new: %d removed: %d failed: %d}", Integer.valueOf(this.f129375s), Integer.valueOf(this.f129376t), Integer.valueOf(this.f129377u));
    }

    @Override // fs2.c
    public int k() {
        return 31;
    }
}
