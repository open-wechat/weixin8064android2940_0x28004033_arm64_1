package com.tencent.mm.plugin.fts.logic;

import android.database.Cursor;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public final class e1 extends fs2.s {

    /* renamed from: q */
    public final /* synthetic */ m1 f129292q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(m1 m1Var, fs2.t ftsRequest) {
        super(ftsRequest);
        kotlin.jvm.internal.o.g(ftsRequest, "ftsRequest");
        this.f129292q = m1Var;
    }

    @Override // fs2.c
    public String getName() {
        return "SearchKefuContactTask";
    }

    @Override // fs2.s
    public void p(fs2.u uVar) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Cursor cursorO;
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.f233105n.f233118j);
        lt4.d0 d0VarI = gl.f2.K.i();
        lt4.a aVar = gl.f2.L;
        d0VarI.f300465d = aVar.p("'%@kefu.openim'").b(aVar.p("'%@app'"));
        List listK = d0VarI.a().k(rg0.j1.u().f345459f, com.tencent.mm.storage.p3.class);
        ArrayList arrayList = new ArrayList(ph5.d0.q(listK, 10));
        Iterator it = listK.iterator();
        while (it.hasNext()) {
            arrayList.add(((com.tencent.mm.storage.p3) it.next()).l1());
        }
        fs2.t tVar = this.f233105n;
        m1 m1Var = this.f129292q;
        if (uVar == null || tVar == null) {
            return;
        }
        fs2.q qVarB = fs2.q.b(tVar.f233111c, true);
        uVar.f233129d = qVarB;
        ls2.e eVar = m1Var.f129355f;
        if (eVar != null) {
            if (qVarB.a()) {
                cursorO = new xu4.d();
            } else {
                String str = String.format("SELECT %s.docid, type, subtype, entity_id, aux_index, timestamp, content, MMHighlight(%s, %s, type, subtype) FROM %s NOT INDEXED JOIN %s ON (%s.docid = %s.rowid) WHERE %s MATCH '%s' AND status >= 0 ORDER BY subtype;", Arrays.copyOf(new Object[]{eVar.q(), eVar.o(), Long.valueOf(((ArrayList) qVarB.f233103e).size()), eVar.q(), eVar.o(), eVar.q(), eVar.o(), eVar.o(), qVarB.f()}, 9));
                kotlin.jvm.internal.o.f(str, "format(...)");
                cursorO = ((com.tencent.mm.plugin.fts.o) eVar.f223637f).o(str, null);
            }
            while (cursorO.moveToNext()) {
                try {
                    fs2.x xVar = new fs2.x();
                    xVar.c(cursorO);
                    if (hashSet.add(xVar.f233145e)) {
                        if (arrayList.contains(xVar.f233145e)) {
                            uVar.f233130e.add(xVar);
                            if (uVar.f233130e.size() > tVar.f233117i) {
                                break;
                            }
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchKefuContactLogic", xVar.f233145e + " already delete", null);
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
    }
}
