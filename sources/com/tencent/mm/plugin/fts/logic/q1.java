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
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import tq4.lf;

/* loaded from: classes9.dex */
public class q1 extends fs2.c {

    /* renamed from: n, reason: collision with root package name */
    public int f129391n = 0;

    /* renamed from: o, reason: collision with root package name */
    public int f129392o = 0;

    /* renamed from: p, reason: collision with root package name */
    public int f129393p = 0;

    /* renamed from: q, reason: collision with root package name */
    public int f129394q = 0;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ e2 f129395r;

    public q1(e2 e2Var, FTS5SearchMessageLogic$1 fTS5SearchMessageLogic$1) {
        this.f129395r = e2Var;
    }

    @Override // fs2.c
    public String getName() {
        return "BuildMessageIndexTask";
    }

    @Override // fs2.c
    public boolean i() throws InterruptedException {
        String[] strArr;
        ArrayList arrayList;
        long j16;
        long jK = ((com.tencent.mm.plugin.fts.o) this.f129395r.f129296h.f223637f).k(-200L, Database.DictDefaultMatchValue);
        long jE0 = ((b4) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ma()).e0("");
        if (jK > jE0) {
            this.f129395r.f129296h.H(-310L, System.currentTimeMillis());
            this.f129395r.f129296h.H(-311L, lf.f366626g);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchMessageLogic", "Start building message index, last createTime: %s last from createTime: %s", Long.valueOf(jK), Long.valueOf(jE0));
        if (Thread.interrupted() || this.f233039f) {
            throw new InterruptedException();
        }
        String[] strArr2 = new String[3];
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i16 = Integer.MAX_VALUE;
        while (i16 >= 50) {
            strArr2[0] = Long.toString(jK);
            strArr2[1] = Long.toString(jE0);
            strArr2[2] = Integer.toString(this.f129391n);
            ((com.tencent.mm.plugin.fts.p) this.f129395r.f129295g).getClass();
            rg0.j1.i();
            Cursor cursorA = rg0.j1.u().f345459f.a("SELECT msgId, talker, createTime, content, type, isSend FROM message WHERE createTime<=? AND createTime>? AND (type = 1 OR (type & 0xFFFF = 49)) ORDER BY createTime DESC, msgId DESC LIMIT 50 OFFSET ?;", strArr2, 0);
            long j17 = 0;
            int i17 = 0;
            while (cursorA.moveToNext()) {
                u1 u1Var = new u1(this.f129395r, null);
                long j18 = jE0;
                u1Var.f129448a = cursorA.getLong(0);
                u1Var.f129449b = cursorA.getString(1);
                u1Var.f129450c = cursorA.getLong(2);
                u1Var.f129451d = cursorA.getString(3);
                u1Var.f129452e = cursorA.getInt(4);
                u1Var.f129454g = cursorA.getInt(5);
                u1Var.f129453f = 41;
                if (e2.j(this.f129395r, u1Var)) {
                    u1Var.a();
                    if (!x8.K0(u1Var.f129455h)) {
                        arrayList2.add(u1Var);
                    } else {
                        arrayList3.add(u1Var);
                    }
                } else {
                    arrayList3.add(u1Var);
                }
                i17++;
                j17 = u1Var.f129450c;
                jE0 = j18;
            }
            long j19 = jE0;
            cursorA.close();
            if (Thread.interrupted() || this.f233039f) {
                throw new InterruptedException();
            }
            int size = arrayList2.size();
            if (size == 0) {
                StringBuilder sb6 = new StringBuilder();
                if (!arrayList3.isEmpty()) {
                    for (Iterator it = arrayList3.iterator(); it.hasNext(); it = it) {
                        sb6.append(((u1) it.next()).f129448a);
                        sb6.append(",");
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchMessageLogic", "build msgRecList size %d offset %s filterLastMsgCreateTime %s skipMsgInfo %s", Integer.valueOf(size), Integer.valueOf(this.f129391n), Long.valueOf(j17), sb6.toString());
            } else {
                int i18 = size - 1;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchMessageLogic", "build msgRecList size %d Id FROM %d to %d Time FROM %s to %s offset %s", Integer.valueOf(size), Long.valueOf(((u1) arrayList2.get(0)).f129448a), Long.valueOf(((u1) arrayList2.get(i18)).f129448a), qp4.m1.d(TimeUtil.YYYY2MM2DD_HH1MM1SS, ((u1) arrayList2.get(0)).f129450c / 1000), qp4.m1.d(TimeUtil.YYYY2MM2DD_HH1MM1SS, ((u1) arrayList2.get(i18)).f129450c / 1000), Integer.valueOf(this.f129391n));
            }
            if (size > 0) {
                long j26 = ((u1) arrayList2.get(0)).f129450c;
                long j27 = ((u1) arrayList2.get(arrayList2.size() - 1)).f129450c;
                ls2.f fVar = this.f129395r.f129296h;
                fVar.getClass();
                lt4.i0 i0Var = gl.d3.f248877n;
                LinkedList linkedList = new LinkedList();
                LinkedList linkedList2 = new LinkedList();
                strArr = strArr2;
                LinkedList linkedList3 = new LinkedList();
                arrayList = arrayList3;
                linkedList.add(gl.d3.f248878o);
                lt4.a aVar = gl.d3.f248879p;
                linkedList.add(aVar);
                lt4.i iVarD = aVar.w(Long.valueOf(j26)).d(aVar.o(Long.valueOf(j27)));
                lt4.d0 d0VarG = gl.d3.f248877n.g(linkedList);
                d0VarG.f300465d = iVarD;
                d0VarG.f300467f = linkedList2;
                d0VarG.f300468g = linkedList3;
                List listK = d0VarG.a().k(((com.tencent.mm.plugin.fts.o) fVar.f223637f).l(), gl.d3.class);
                HashSet hashSet = new HashSet();
                Iterator it5 = ((ArrayList) listK).iterator();
                while (it5.hasNext()) {
                    gl.d3 d3Var = (gl.d3) it5.next();
                    hashSet.add(new Pair(Long.valueOf(d3Var.y0()), Long.valueOf(d3Var.D0())));
                }
                this.f129395r.f129296h.h();
                Iterator it6 = arrayList2.iterator();
                while (it6.hasNext()) {
                    u1 u1Var2 = (u1) it6.next();
                    long j28 = u1Var2.f129448a;
                    long j29 = u1Var2.f129450c;
                    if (j29 == jK) {
                        this.f129391n++;
                    } else {
                        this.f129391n = 0;
                        jK = j29;
                    }
                    if (hashSet.remove(new Pair(Long.valueOf(j28), Long.valueOf(j29)))) {
                        j16 = jK;
                    } else {
                        try {
                            j16 = jK;
                            try {
                                this.f129395r.f129296h.J(65536, u1Var2.f129453f, j28, u1Var2.f129449b, j29, u1Var2.f129455h, u1Var2.f129456i);
                                this.f129392o++;
                            } catch (Exception e16) {
                                e = e16;
                                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FTS.FTS5SearchMessageLogic", e, "Build message index failed with exception. \n%s", u1Var2.f129455h);
                                this.f129394q++;
                                jK = j16;
                            }
                        } catch (Exception e17) {
                            e = e17;
                            j16 = jK;
                        }
                    }
                    jK = j16;
                }
                Iterator it7 = hashSet.iterator();
                while (it7.hasNext()) {
                    Pair pair = (Pair) it7.next();
                    ls2.f fVar2 = this.f129395r.f129296h;
                    int[] iArr = es2.d.f223654a;
                    long jLongValue = ((Long) pair.first).longValue();
                    long jLongValue2 = ((Long) pair.second).longValue();
                    fVar2.getClass();
                    ArrayList arrayList4 = new ArrayList(4);
                    Cursor cursorO = ((com.tencent.mm.plugin.fts.o) fVar2.f223637f).o(String.format("SELECT docid FROM %s WHERE type IN " + es2.n.l(iArr) + " AND entity_id=? AND timestamp=?;", fVar2.q()), new String[]{Long.toString(jLongValue), Long.toString(jLongValue2)});
                    while (true) {
                        CursorWrapper cursorWrapper = (CursorWrapper) cursorO;
                        if (cursorWrapper.moveToNext()) {
                            arrayList4.add(Long.valueOf(cursorWrapper.getLong(0)));
                        }
                    }
                    ((com.tencent.mm.plugin.fts.e) cursorO).close();
                    fVar2.m(arrayList4);
                    this.f129393p++;
                    it7.remove();
                }
                this.f129395r.f129296h.j();
                this.f129395r.f129296h.H(-200L, jK);
            } else {
                strArr = strArr2;
                arrayList = arrayList3;
                if (jK == j17) {
                    this.f129391n += i17;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchMessageLogic", "same last create time, increase queryCount %s mCreateTimeOffset %s", Integer.valueOf(i17), Integer.valueOf(this.f129391n));
                } else {
                    this.f129391n = 0;
                    jK = j17;
                }
            }
            arrayList2.clear();
            arrayList.clear();
            if (Thread.interrupted() || this.f233039f) {
                throw new InterruptedException();
            }
            i16 = i17;
            strArr2 = strArr;
            jE0 = j19;
            arrayList3 = arrayList;
        }
        ls2.f fVar3 = this.f129395r.f129296h;
        fVar3.getClass();
        lt4.i0 i0Var2 = gl.d3.f248877n;
        LinkedList linkedList4 = new LinkedList();
        LinkedList linkedList5 = new LinkedList();
        LinkedList linkedList6 = new LinkedList();
        linkedList4.add(gl.d3.f248878o);
        lt4.h0 h0VarI = gl.d3.f248880q.i(-1);
        lt4.d0 d0VarG2 = gl.d3.f248877n.g(linkedList4);
        d0VarG2.f300465d = h0VarI;
        d0VarG2.f300467f = linkedList5;
        d0VarG2.f300468g = linkedList6;
        List listK2 = d0VarG2.a().k(((com.tencent.mm.plugin.fts.o) fVar3.f223637f).l(), gl.d3.class);
        ArrayList arrayList5 = new ArrayList();
        Iterator it8 = ((ArrayList) listK2).iterator();
        while (it8.hasNext()) {
            arrayList5.add(Long.valueOf(((gl.d3) it8.next()).y0()));
        }
        ListIterator listIterator = arrayList5.listIterator(arrayList5.size());
        int i19 = 50;
        while (listIterator.hasPrevious()) {
            if (Thread.interrupted() || this.f233039f) {
                this.f129395r.f129296h.j();
                throw new InterruptedException();
            }
            if (i19 >= 50) {
                this.f129395r.f129296h.j();
                this.f129395r.f129296h.h();
                i19 = 0;
            }
            this.f129395r.f129296h.l(((Long) listIterator.previous()).longValue());
            i19++;
            this.f129393p++;
            listIterator.remove();
        }
        this.f129395r.f129296h.H(-200L, jK - 1);
        this.f129395r.f129296h.j();
        this.f129395r.f129297i = false;
        return true;
    }

    @Override // fs2.c
    public String j() {
        return String.format("{new: %d removed: %d failed: %d}", Integer.valueOf(this.f129392o), Integer.valueOf(this.f129393p), Integer.valueOf(this.f129394q));
    }

    @Override // fs2.c
    public int k() {
        return 4;
    }
}
