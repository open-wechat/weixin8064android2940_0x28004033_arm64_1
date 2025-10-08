package com.tencent.mm.plugin.fts.logic;

import android.database.Cursor;
import android.database.CursorWrapper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes9.dex */
public class b2 extends fs2.s {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ e2 f129261q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(e2 e2Var, fs2.t tVar) {
        super(tVar);
        this.f129261q = e2Var;
    }

    @Override // fs2.c
    public String getName() {
        return "SearchTalkerMessageTask";
    }

    @Override // fs2.c
    public int k() {
        return 28;
    }

    @Override // fs2.s
    public void p(fs2.u uVar) {
        o("start");
        fs2.t tVar = this.f233105n;
        String str = tVar.f233111c;
        e2 e2Var = this.f129261q;
        uVar.f233129d = fs2.q.c(str, false, e2Var.f129303r);
        fs2.q qVarB = fs2.q.b(tVar.f233113e, true);
        HashMap map = new HashMap();
        Cursor cursorM = ((ls2.b) ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ka(3)).M(qVarB, null, es2.d.f223663j, es2.d.f223666m);
        while (cursorM.moveToNext()) {
            fs2.x xVar = new fs2.x();
            xVar.f233145e = cursorM.getString(0);
            xVar.f233142b = cursorM.getInt(1);
            xVar.f233143c = cursorM.getInt(2);
            xVar.f233162v = qVarB;
            xVar.f233155o = 1;
            if (!map.containsKey(xVar.f233145e)) {
                map.put(xVar.f233145e, xVar);
            }
            if (map.size() > 100) {
                break;
            }
        }
        cursorM.close();
        o("findHitContact");
        Cursor cursorL = e2Var.f129296h.L(uVar.f233129d, null, map.keySet());
        HashMap map2 = new HashMap();
        while (((CursorWrapper) cursorL).moveToNext()) {
            fs2.x xVar2 = new fs2.x();
            xVar2.d(cursorL);
            xVar2.f233162v = uVar.f233129d;
            xVar2.f233155o = 1;
            HashMap map3 = map2.containsKey(xVar2.f233147g) ? (HashMap) map2.get(xVar2.f233147g) : new HashMap();
            if (map3.containsKey(xVar2.f233145e)) {
                fs2.w wVar = (fs2.w) map3.get(xVar2.f233145e);
                int iIntValue = ((Integer) wVar.f233155o).intValue() + 1;
                if (wVar.f233146f < xVar2.f233146f) {
                    xVar2.f233155o = Integer.valueOf(iIntValue);
                    map3.put(xVar2.f233145e, xVar2);
                } else {
                    wVar.f233155o = Integer.valueOf(iIntValue);
                    map3.put(wVar.f233145e, wVar);
                }
            } else {
                map3.put(xVar2.f233145e, xVar2);
            }
            map2.put(xVar2.f233147g, map3);
        }
        ((com.tencent.mm.plugin.fts.e) cursorL).close();
        uVar.f233130e = new ArrayList();
        for (fs2.w wVar2 : map.values()) {
            if (map2.containsKey(wVar2.f233145e)) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(((HashMap) map2.get(wVar2.f233145e)).values());
                Collections.sort(arrayList, tVar.f233120l);
                wVar2.f233155o = arrayList;
                wVar2.f233146f = ((fs2.w) arrayList.get(0)).f233146f;
                uVar.f233130e.add(wVar2);
            }
        }
        Collections.sort(uVar.f233130e, tVar.f233120l);
        o("findHitMessage");
    }
}
