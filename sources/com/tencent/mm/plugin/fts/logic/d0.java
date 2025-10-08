package com.tencent.mm.plugin.fts.logic;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

/* loaded from: classes9.dex */
public class d0 extends fs2.s {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ v0 f129282q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(v0 v0Var, fs2.t tVar) {
        super(tVar);
        this.f129282q = v0Var;
    }

    @Override // fs2.c
    public String getName() {
        return "SearchContactLogic.SearchTask";
    }

    @Override // fs2.c
    public int k() {
        return 11;
    }

    @Override // fs2.s
    public void p(fs2.u uVar) throws InterruptedException {
        boolean z16;
        fs2.w wVar;
        fs2.t tVar = this.f233105n;
        fs2.q qVarB = fs2.q.b(tVar.f233111c, true);
        uVar.f233129d = qVarB;
        Cursor cursorE = this.f129282q.f129462g.E(qVarB, tVar.f233115g, tVar.f233116h, null, true, true);
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        while (cursorE.moveToNext()) {
            fs2.x xVar = new fs2.x();
            xVar.c(cursorE);
            if (!tVar.f233118j.contains(xVar.f233145e)) {
                int[] iArr = es2.d.f223662i;
                int i16 = xVar.f233142b;
                HashMap map3 = es2.n.f223678a;
                boolean z17 = false;
                int i17 = 0;
                while (true) {
                    if (i17 >= 5) {
                        z16 = false;
                        break;
                    } else {
                        if (iArr[i17] == i16) {
                            z16 = true;
                            break;
                        }
                        i17++;
                    }
                }
                if (z16) {
                    fs2.w wVar2 = (fs2.w) map.get(xVar.f233145e);
                    if (wVar2 == null || es2.n.b(es2.d.f223669p, xVar.f233143c, wVar2.f233143c) < 0) {
                        map.put(xVar.f233145e, xVar);
                    }
                } else {
                    int[] iArr2 = es2.d.f223664k;
                    int i18 = xVar.f233142b;
                    int i19 = 0;
                    while (true) {
                        if (i19 >= 2) {
                            break;
                        }
                        if (iArr2[i19] == i18) {
                            z17 = true;
                            break;
                        }
                        i19++;
                    }
                    if (z17 && ((wVar = (fs2.w) map2.get(Long.valueOf(xVar.f233144d))) == null || es2.n.b(es2.d.f223669p, xVar.f233143c, wVar.f233143c) < 0)) {
                        map2.put(Long.valueOf(xVar.f233144d), xVar);
                    }
                }
                if (Thread.interrupted() || this.f233039f) {
                    cursorE.close();
                    throw new InterruptedException();
                }
            }
        }
        cursorE.close();
        if (Thread.interrupted() || this.f233039f) {
            throw new InterruptedException();
        }
        uVar.f233130e = new ArrayList(map.size());
        for (fs2.x xVar2 : map.values()) {
            xVar2.a();
            xVar2.b(uVar.f233129d);
            uVar.f233130e.add(xVar2);
        }
        uVar.f233130e.addAll(map2.values());
        if (Thread.interrupted() || this.f233039f) {
            throw new InterruptedException();
        }
        Comparator comparator = tVar.f233120l;
        if (comparator != null) {
            Collections.sort(uVar.f233130e, comparator);
        }
    }
}
