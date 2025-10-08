package com.tencent.mm.plugin.fts.logic;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes9.dex */
public class p0 extends fs2.s {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ v0 f129386q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(v0 v0Var, fs2.t tVar) {
        super(tVar);
        this.f129386q = v0Var;
    }

    @Override // fs2.c
    public String getName() {
        return "SearchContactTask";
    }

    @Override // fs2.c
    public int k() {
        return 20;
    }

    @Override // fs2.s
    public void p(fs2.u uVar) throws InterruptedException {
        String str;
        Cursor cursorO;
        fs2.q qVarB = fs2.q.b(this.f233105n.f233111c, true);
        uVar.f233129d = qVarB;
        ls2.b bVar = this.f129386q.f129462g;
        int[] iArr = this.f233105n.f233115g;
        bVar.getClass();
        if (qVarB.a()) {
            cursorO = new xu4.d();
        } else {
            String strF = qVarB.f();
            if (iArr == null || iArr.length <= 0) {
                str = "";
            } else {
                str = " AND type IN " + es2.n.l(iArr);
            }
            cursorO = ((com.tencent.mm.plugin.fts.o) bVar.f223637f).o(String.format("SELECT %s.docid, type, subtype, entity_id, aux_index, timestamp, content, MMHighlight(%s, %d, type, subtype) FROM %s NOT INDEXED JOIN %s ON (%s.docid = %s.rowid) WHERE %s MATCH '%s'" + str + " AND status >= 0 ORDER BY subtype;", bVar.q(), bVar.o(), Long.valueOf(((ArrayList) qVarB.f233103e).size()), bVar.q(), bVar.o(), bVar.q(), bVar.o(), bVar.o(), strF), null);
        }
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.f233105n.f233118j);
        int i16 = 0;
        while (cursorO.moveToNext()) {
            if (hashSet.add(cursorO.getString(4))) {
                fs2.x xVar = new fs2.x();
                xVar.c(cursorO);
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
