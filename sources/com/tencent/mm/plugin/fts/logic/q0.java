package com.tencent.mm.plugin.fts.logic;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes9.dex */
public class q0 extends fs2.s {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ v0 f129390q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(v0 v0Var, fs2.t tVar) {
        super(tVar);
        this.f129390q = v0Var;
    }

    @Override // fs2.c
    public String getName() {
        return "SearchTopChatroomInnerRankTask";
    }

    @Override // fs2.c
    public int k() {
        return 25;
    }

    @Override // fs2.s
    public void p(fs2.u uVar) throws InterruptedException {
        Cursor cursorO;
        o("start");
        fs2.q qVarB = fs2.q.b(this.f233105n.f233111c, true);
        uVar.f233129d = qVarB;
        ls2.b bVar = this.f129390q.f129462g;
        bVar.getClass();
        if (qVarB.a()) {
            cursorO = new xu4.d();
        } else {
            String strF = qVarB.f();
            long jCurrentTimeMillis = System.currentTimeMillis() - 1209600000;
            long size = ((ArrayList) qVarB.f233103e).size();
            cursorO = ((com.tencent.mm.plugin.fts.o) bVar.f223637f).o(String.format("SELECT %s.docid, type, subtype, entity_id, aux_index, timestamp, content, MMHighlight(%s, %d, type, subtype) AS Offsets, MMChatroomRank(%s, timestamp / 1000 - %d / 1000, subtype, ?, entity_id, %d) AS Rank FROM %s NOT INDEXED JOIN %s ON (%s.docid = %s.rowid) WHERE %s MATCH '%s' AND type = 131075 ORDER BY Rank, timestamp desc ;", bVar.q(), bVar.o(), Long.valueOf(size), bVar.o(), Long.valueOf(jCurrentTimeMillis), Long.valueOf(size), bVar.q(), bVar.o(), bVar.q(), bVar.o(), bVar.o(), strF), new String[]{qVarB.f233100b});
        }
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.f233105n.f233118j);
        while (cursorO.moveToNext()) {
            fs2.x xVar = new fs2.x();
            xVar.e(cursorO);
            if (hashSet.add(xVar.f233145e)) {
                if (arrayList.size() > this.f233105n.f233117i) {
                    break;
                }
                arrayList.add(xVar);
                if (Thread.interrupted() || this.f233039f) {
                    cursorO.close();
                    throw new InterruptedException("Task is Cancel: " + this.f233105n.f233111c);
                }
            }
        }
        cursorO.close();
        if (Thread.interrupted() || this.f233039f) {
            throw new InterruptedException();
        }
        o("orm");
        uVar.f233130e = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            fs2.x xVar2 = (fs2.x) it.next();
            xVar2.a();
            xVar2.b(uVar.f233129d);
            uVar.f233130e.add(xVar2);
        }
        if (Thread.interrupted() || this.f233039f) {
            throw new InterruptedException();
        }
        Comparator comparator = this.f233105n.f233120l;
        if (comparator != null) {
            Collections.sort(uVar.f233130e, comparator);
        }
        o("calOffsets");
        if (((ArrayList) uVar.f233129d.f233103e).size() > 1 && this.f129390q.f129462g.L(uVar.f233129d)) {
            fs2.w wVar = new fs2.w();
            wVar.f233145e = "create_chatroom\u200b";
            if (uVar.f233130e.size() > 3) {
                uVar.f233130e.add(3, wVar);
            } else {
                uVar.f233130e.add(wVar);
            }
        }
        o("checkChatroom");
    }
}
