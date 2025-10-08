package com.tencent.mm.plugin.fts.logic;

import android.database.Cursor;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes9.dex */
public final class h extends fs2.s {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ k f129320q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(k kVar, fs2.t ftsRequest) {
        super(ftsRequest);
        kotlin.jvm.internal.o.g(ftsRequest, "ftsRequest");
        this.f129320q = kVar;
    }

    @Override // fs2.c
    public String getName() {
        return "SearchCommonChatroomUserTask";
    }

    @Override // fs2.s
    public void p(fs2.u uVar) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        fs2.t tVar = this.f233105n;
        k kVar = this.f129320q;
        if (uVar == null || tVar == null) {
            return;
        }
        fs2.q qVarD = fs2.q.d(tVar.f233125q);
        uVar.f233129d = qVarD;
        HashSet hashSet = new HashSet();
        String strS = nt0.w1.s();
        ls2.a aVar = kVar.f129342g;
        if (aVar != null) {
            String str = String.format("SELECT content FROM " + aVar.o() + " NOT INDEXED JOIN " + aVar.q() + " ON (" + aVar.q() + ".docid = " + aVar.o() + ".rowid) WHERE " + aVar.o() + " MATCH '" + qVarD.f() + "' AND entity_id <= 50 ORDER BY timestamp DESC LIMIT 10;", Arrays.copyOf(new Object[0], 0));
            kotlin.jvm.internal.o.f(str, "format(...)");
            Cursor cursorO = ((com.tencent.mm.plugin.fts.o) aVar.f223637f).o(str, null);
            while (cursorO.moveToNext()) {
                try {
                    String[] strArrSplit = es2.c.f223649c.split(cursorO.getString(0));
                    kotlin.jvm.internal.o.f(strArrSplit, "split(...)");
                    for (String str2 : strArrSplit) {
                        if (!((ArrayList) tVar.f233125q).contains(str2) && !strS.equals(str2)) {
                            hashSet.add(str2);
                        }
                    }
                } catch (Throwable th6) {
                    try {
                        throw th6;
                    } catch (Throwable th7) {
                        ai5.b.a(cursorO, th6);
                        throw th7;
                    }
                }
            }
            ai5.b.a(cursorO, null);
        }
        o("queryCommonChatroom");
        ArrayList arrayList = new ArrayList(ph5.d0.q(hashSet, 10));
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        HashMap map = es2.n.f223678a;
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = ((ArrayList) zs4.b.c(arrayList, 500)).iterator();
        while (it5.hasNext()) {
            List list = (List) it5.next();
            lt4.i0 i0Var = gl.c3.f248663n;
            LinkedList linkedList = new LinkedList();
            LinkedList linkedList2 = new LinkedList();
            LinkedList linkedList3 = new LinkedList();
            lt4.a aVar2 = gl.c3.f248666q;
            linkedList.add(aVar2);
            linkedList.add(gl.c3.f248667r);
            lt4.i iVarD = aVar2.l(list).d(gl.c3.f248665p.i(5));
            lt4.d0 d0VarG = gl.c3.f248663n.g(linkedList);
            d0VarG.f300465d = iVarD;
            d0VarG.d(linkedList2);
            d0VarG.b(linkedList3);
            arrayList2.addAll(d0VarG.a().k(((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).f129185f.l(), gl.c3.class));
        }
        Collections.sort(arrayList2, new es2.m());
        ArrayList<String> arrayList3 = new ArrayList();
        Iterator it6 = arrayList2.iterator();
        while (it6.hasNext()) {
            arrayList3.add(((gl.c3) it6.next()).y0());
        }
        for (String str3 : arrayList3) {
            fs2.x xVar = new fs2.x();
            xVar.f233145e = str3;
            uVar.f233130e.add(xVar);
            if (uVar.f233130e.size() >= tVar.f233117i) {
                break;
            }
        }
        o("queryRelatedUser");
    }
}
