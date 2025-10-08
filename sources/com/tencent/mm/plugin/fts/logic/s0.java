package com.tencent.mm.plugin.fts.logic;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes9.dex */
public class s0 extends fs2.s {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ v0 f129416q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(v0 v0Var, fs2.t tVar) {
        super(tVar);
        this.f129416q = v0Var;
    }

    @Override // fs2.c
    public String getName() {
        return "SearchTopContactTask";
    }

    @Override // fs2.c
    public int k() {
        return 22;
    }

    @Override // fs2.s
    public void p(fs2.u uVar) throws InterruptedException {
        Cursor cursorO;
        fs2.q qVarB = fs2.q.b(this.f233105n.f233111c, true);
        uVar.f233129d = qVarB;
        ls2.b bVar = this.f129416q.f129462g;
        bVar.getClass();
        if (qVarB.a()) {
            cursorO = new xu4.d();
        } else {
            cursorO = ((com.tencent.mm.plugin.fts.o) bVar.f223637f).o(String.format("SELECT %s.docid, type, subtype, entity_id, aux_index, timestamp, content, MMHighlight(%s, %d, type, subtype), CASE WHEN timestamp - %d > 0 THEN 1 ELSE 0 END AS time_range FROM %s NOT INDEXED JOIN %s ON (%s.docid = %s.rowid) WHERE %s MATCH '%s' AND type = 131072 ORDER BY time_range desc, subtype ;", bVar.q(), bVar.o(), Long.valueOf(((ArrayList) qVarB.f233103e).size()), Long.valueOf(System.currentTimeMillis() - 1105032704), bVar.q(), bVar.o(), bVar.q(), bVar.o(), bVar.o(), qVarB.f()), null);
        }
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.f233105n.f233118j);
        int i16 = 0;
        while (cursorO.moveToNext()) {
            fs2.x xVar = new fs2.x();
            xVar.c(cursorO);
            if (hashSet.add(xVar.f233145e)) {
                if (i16 >= xVar.f233143c) {
                    arrayList.add(xVar);
                } else {
                    if (arrayList.size() > this.f233105n.f233117i) {
                        break;
                    }
                    i16 = xVar.f233143c;
                    arrayList.add(xVar);
                }
                if (Thread.interrupted() || this.f233039f) {
                    cursorO.close();
                    throw new InterruptedException("Task is Cancel: " + this.f233105n.f233111c);
                }
            }
        }
        cursorO.close();
        uVar.f233130e = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            fs2.x xVar2 = (fs2.x) it.next();
            xVar2.a();
            xVar2.b(uVar.f233129d);
            uVar.f233130e.add(xVar2);
        }
        Comparator comparator = this.f233105n.f233120l;
        if (comparator != null) {
            Collections.sort(uVar.f233130e, comparator);
        }
    }
}
