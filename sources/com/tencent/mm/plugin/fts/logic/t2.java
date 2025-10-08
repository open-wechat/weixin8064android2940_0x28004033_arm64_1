package com.tencent.mm.plugin.fts.logic;

import android.database.Cursor;
import android.database.CursorWrapper;
import com.tencent.mm.storage.w8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class t2 extends fs2.s {

    /* renamed from: q */
    public final /* synthetic */ x2 f129432q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(x2 x2Var, fs2.t tVar) {
        super(tVar);
        this.f129432q = x2Var;
    }

    @Override // fs2.c
    public String getName() {
        return "SearchSenderAndMessageTask";
    }

    @Override // fs2.c
    public int k() {
        return 32;
    }

    @Override // fs2.s
    public void p(fs2.u uVar) {
        o("start");
        fs2.t tVar = this.f233105n;
        String str = tVar.f233111c;
        x2 x2Var = this.f129432q;
        fs2.q qVarC = fs2.q.c(str, false, x2Var.f129503p);
        uVar.f233129d = qVarC;
        x2Var.f129498h.getClass();
        Cursor cursorR0 = ((w8) ((jd3.e) ((un0.f) bv4.n0.c(un0.f.class))).aa()).R0(qVarC.f233099a);
        if (cursorR0 == null) {
            return;
        }
        try {
            try {
                cursorR0.moveToFirst();
                while (!cursorR0.isAfterLast()) {
                    fs2.w wVar = new fs2.w();
                    wVar.f233148h = cursorR0.getString(0);
                    wVar.f233145e = cursorR0.getString(1);
                    wVar.f233155o = Integer.valueOf(cursorR0.getInt(2));
                    wVar.f233143c = 55;
                    uVar.f233130e.add(wVar);
                    cursorR0.moveToNext();
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FTS.FTS5SearchServiceNotifyLogic", e16, "", new Object[0]);
            }
            cursorR0.close();
            Cursor cursorL = x2Var.f129498h.L(uVar.f233129d, tVar.f233112d);
            ArrayList arrayList = new ArrayList();
            while (((CursorWrapper) cursorL).moveToNext()) {
                fs2.x xVar = new fs2.x();
                xVar.d(cursorL);
                xVar.f233155o = 1;
                arrayList.add(xVar);
                if (arrayList.size() > 100) {
                    break;
                }
            }
            ((com.tencent.mm.plugin.fts.e) cursorL).close();
            Collections.sort(arrayList, tVar.f233120l);
            uVar.f233130e.addAll(arrayList);
            o("findSenderAndMessage");
        } catch (Throwable th6) {
            cursorR0.close();
            throw th6;
        }
    }
}
