package b02;

import android.database.Cursor;
import com.tencent.mm.plugin.fts.o;
import fs2.q;
import fs2.s;
import fs2.t;
import fs2.u;
import fs2.x;
import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: classes9.dex */
public class h extends s {

    /* renamed from: q */
    public final /* synthetic */ i f10556q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, t tVar) {
        super(tVar);
        this.f10556q = iVar;
    }

    @Override // fs2.c
    public String getName() {
        return "SearchTopFavoriteTask";
    }

    @Override // fs2.c
    public int k() {
        return 9;
    }

    @Override // fs2.s
    public void p(u uVar) throws InterruptedException {
        Cursor cursorO;
        q qVarB = q.b(this.f233105n.f233111c, true);
        uVar.f233129d = qVarB;
        a aVar = this.f10556q.f10560h;
        int i16 = this.f233105n.f233117i + 1;
        aVar.getClass();
        if (qVarB.a()) {
            cursorO = new xu4.d();
        } else {
            cursorO = ((o) aVar.f223637f).o(String.format("SELECT %s.docid, type, subtype, entity_id, aux_index, timestamp FROM %s NOT INDEXED JOIN %s ON (%s.docid = %s.rowid) WHERE %s MATCH '%s' ORDER BY -timestamp, subtype limit " + (i16 + 1) + ";", aVar.q(), aVar.q(), aVar.o(), aVar.q(), aVar.o(), aVar.o(), qVarB.f()), null);
        }
        uVar.f233130e = new ArrayList();
        HashSet hashSet = new HashSet();
        while (cursorO.moveToNext()) {
            if (hashSet.add(String.valueOf(cursorO.getLong(3)))) {
                x xVar = new x();
                xVar.c(cursorO);
                uVar.f233130e.add(xVar);
                if (uVar.f233130e.size() > this.f233105n.f233117i) {
                    break;
                }
                if (Thread.interrupted() || this.f233039f) {
                    cursorO.close();
                    throw new InterruptedException();
                }
            }
        }
        cursorO.close();
    }
}
