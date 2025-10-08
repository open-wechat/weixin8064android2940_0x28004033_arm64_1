package com.tencent.mm.plugin.fts.logic;

import android.database.Cursor;
import android.database.CursorWrapper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public class w1 extends fs2.s {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ e2 f129482q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(e2 e2Var, fs2.t tVar) {
        super(tVar);
        this.f129482q = e2Var;
    }

    @Override // fs2.c
    public String getName() {
        return "SearchConvTalkerMessageTask";
    }

    @Override // fs2.c
    public int k() {
        return 29;
    }

    @Override // fs2.s
    public void p(fs2.u uVar) {
        o("start");
        fs2.t tVar = this.f233105n;
        String str = tVar.f233111c;
        e2 e2Var = this.f129482q;
        uVar.f233129d = fs2.q.c(str, false, e2Var.f129303r);
        fs2.q qVarB = fs2.q.b(tVar.f233113e, true);
        HashMap map = new HashMap();
        Cursor cursorM = ((ls2.b) ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ka(3)).M(qVarB, tVar.f233114f, es2.d.f223663j, es2.d.f223666m);
        while (cursorM.moveToNext()) {
            fs2.x xVar = new fs2.x();
            xVar.f233145e = cursorM.getString(0);
            xVar.f233142b = cursorM.getInt(1);
            xVar.f233143c = cursorM.getInt(2);
            xVar.f233162v = qVarB;
            if (!map.containsKey(xVar.f233145e)) {
                map.put(xVar.f233145e, xVar);
            }
            if (map.size() > 100) {
                break;
            }
        }
        cursorM.close();
        o("findHitContact");
        Cursor cursorL = e2Var.f129296h.L(uVar.f233129d, tVar.f233112d, map.keySet());
        HashMap map2 = new HashMap();
        while (((CursorWrapper) cursorL).moveToNext()) {
            fs2.x xVar2 = new fs2.x();
            xVar2.d(cursorL);
            xVar2.f233162v = uVar.f233129d;
            xVar2.f233155o = 1;
            List arrayList = map2.containsKey(xVar2.f233147g) ? (List) map2.get(xVar2.f233147g) : new ArrayList();
            arrayList.add(xVar2);
            map2.put(xVar2.f233147g, arrayList);
        }
        ((com.tencent.mm.plugin.fts.e) cursorL).close();
        uVar.f233130e = new ArrayList();
        for (Map.Entry entry : map2.entrySet()) {
            fs2.w wVar = (fs2.w) map.get(entry.getKey());
            if (wVar != null) {
                Collections.sort((List) entry.getValue(), tVar.f233120l);
                wVar.f233155o = entry.getValue();
                wVar.f233146f = ((fs2.w) ((List) entry.getValue()).get(0)).f233146f;
                uVar.f233130e.add(wVar);
            }
        }
        Collections.sort(uVar.f233130e, tVar.f233120l);
        o("findHitMessage");
    }
}
