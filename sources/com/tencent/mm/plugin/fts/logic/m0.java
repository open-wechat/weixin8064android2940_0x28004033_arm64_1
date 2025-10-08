package com.tencent.mm.plugin.fts.logic;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

/* loaded from: classes9.dex */
public class m0 extends fs2.s {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ v0 f129353q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(v0 v0Var, fs2.t tVar) {
        super(tVar);
        this.f129353q = v0Var;
    }

    @Override // fs2.c
    public String getName() {
        return "SearchChatroomTask";
    }

    @Override // fs2.c
    public int k() {
        return 19;
    }

    @Override // fs2.s
    public void p(fs2.u uVar) throws InterruptedException {
        fs2.t tVar = this.f233105n;
        fs2.q qVarB = fs2.q.b(tVar.f233111c, true);
        uVar.f233129d = qVarB;
        v0 v0Var = this.f129353q;
        Cursor cursorE = v0Var.f129462g.E(qVarB, new int[]{131075}, null, null, true, true);
        HashMap map = new HashMap();
        while (cursorE.moveToNext()) {
            fs2.x xVar = new fs2.x();
            xVar.c(cursorE);
            if (!tVar.f233118j.contains(xVar.f233145e)) {
                fs2.w wVar = (fs2.w) map.get(xVar.f233145e);
                if (wVar == null || es2.n.b(es2.d.f223669p, xVar.f233143c, wVar.f233143c) < 0) {
                    map.put(xVar.f233145e, xVar);
                }
                if (Thread.interrupted() || this.f233039f) {
                    cursorE.close();
                    throw new InterruptedException();
                }
            }
        }
        cursorE.close();
        ArrayList arrayList = new ArrayList(map.size());
        for (fs2.x xVar2 : map.values()) {
            xVar2.a();
            xVar2.b(uVar.f233129d);
            arrayList.add(xVar2);
            if (Thread.interrupted() || this.f233039f) {
                throw new InterruptedException();
            }
        }
        Comparator comparator = tVar.f233120l;
        if (comparator != null) {
            Collections.sort(arrayList, comparator);
        }
        uVar.f233130e = new ArrayList(map.size());
        StringBuffer stringBuffer = new StringBuffer();
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            fs2.w wVar2 = (fs2.w) arrayList.get(i16);
            stringBuffer.append(wVar2.f233156p);
            stringBuffer.append("|");
            stringBuffer.append(wVar2.f233146f);
            stringBuffer.append(" ");
            uVar.f233130e.add(wVar2);
            if (i16 >= tVar.f233117i) {
                break;
            }
        }
        if (((ArrayList) uVar.f233129d.f233103e).size() > 1 && v0Var.f129462g.L(uVar.f233129d)) {
            fs2.w wVar3 = new fs2.w();
            wVar3.f233145e = "create_chatroom\u200b";
            uVar.f233130e.add(0, wVar3);
            stringBuffer.append(" needCreateChatroom");
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchContactLogic", "rank score: %s", stringBuffer.toString());
    }
}
