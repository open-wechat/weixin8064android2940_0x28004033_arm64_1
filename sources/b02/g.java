package b02;

import android.database.Cursor;
import es2.n;
import fs2.q;
import fs2.s;
import fs2.t;
import fs2.u;
import fs2.w;
import fs2.x;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

/* loaded from: classes9.dex */
public class g extends s {

    /* renamed from: q */
    public final /* synthetic */ i f10555q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i iVar, t tVar) {
        super(tVar);
        this.f10555q = iVar;
    }

    @Override // fs2.c
    public String getName() {
        return "SearchFavoriteTask";
    }

    @Override // fs2.s
    public void p(u uVar) throws InterruptedException {
        t tVar = this.f233105n;
        uVar.f233129d = q.b(tVar.f233111c, true);
        HashMap map = new HashMap();
        Cursor cursorE = this.f10555q.f10560h.E(uVar.f233129d, es2.d.f223655b, null, null, false, false);
        while (cursorE.moveToNext()) {
            x xVar = new x();
            xVar.c(cursorE);
            w wVar = (w) map.get(Long.valueOf(xVar.f233144d));
            if (wVar == null || n.b(es2.d.f223670q, xVar.f233143c, wVar.f233143c) < 0) {
                map.put(Long.valueOf(xVar.f233144d), xVar);
            }
            if (Thread.interrupted() || this.f233039f) {
                cursorE.close();
                throw new InterruptedException();
            }
        }
        cursorE.close();
        ArrayList arrayList = new ArrayList(map.size());
        uVar.f233130e = arrayList;
        arrayList.addAll(map.values());
        Comparator comparator = tVar.f233120l;
        if (comparator != null) {
            Collections.sort(uVar.f233130e, comparator);
        }
    }
}
