package com.tencent.mm.plugin.fts.logic;

import android.database.Cursor;
import android.database.CursorWrapper;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes9.dex */
public class s extends fs2.c {

    /* renamed from: n, reason: collision with root package name */
    public int f129413n = 0;

    /* renamed from: o, reason: collision with root package name */
    public int f129414o = 0;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ v0 f129415p;

    public s(v0 v0Var, l lVar) {
        this.f129415p = v0Var;
    }

    @Override // fs2.c
    public String getName() {
        return "BuildChatroomIndexTask";
    }

    @Override // fs2.c
    public boolean i() throws InterruptedException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchContactLogic", "Start building chatroom index.", null);
        HashSet hashSet = new HashSet();
        Cursor cursorO = ((com.tencent.mm.plugin.fts.o) this.f129415p.f129462g.f223637f).o("SELECT DISTINCT chatroom FROM FTS5ChatRoomMembers;", null);
        while (true) {
            CursorWrapper cursorWrapper = (CursorWrapper) cursorO;
            if (!cursorWrapper.moveToNext()) {
                break;
            }
            hashSet.add(cursorWrapper.getString(0));
        }
        ((com.tencent.mm.plugin.fts.e) cursorO).close();
        Cursor cursorD = ((com.tencent.mm.plugin.fts.p) this.f129415p.f129463h).d("SELECT chatroomname, memberlist FROM chatroom;", null, 2);
        int i16 = 5;
        while (cursorD.moveToNext()) {
            if (Thread.interrupted() || this.f233039f) {
                cursorD.close();
                this.f129415p.f129462g.j();
                throw new InterruptedException();
            }
            String string = cursorD.getString(0);
            String string2 = cursorD.getString(1);
            if (!x8.K0(string2) && !x8.K0(string)) {
                String[] strArrSplit = es2.c.f223647a.split(string2);
                this.f129415p.f129466n.put(string, strArrSplit);
                if (!hashSet.remove(string)) {
                    if (i16 >= 5) {
                        this.f129415p.f129462g.j();
                        this.f129415p.f129462g.h();
                        i16 = 0;
                    }
                    this.f129415p.f129462g.J(string, strArrSplit);
                    i16++;
                    this.f129413n++;
                }
            }
        }
        cursorD.close();
        this.f129415p.f129462g.j();
        Iterator it = hashSet.iterator();
        int i17 = 5;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (i17 >= 5) {
                this.f129415p.f129462g.j();
                this.f129415p.f129462g.h();
                i17 = 0;
            }
            ls2.b bVar = this.f129415p.f129462g;
            bVar.f300237t.bindString(1, str);
            bVar.f300237t.execute();
            i17++;
            this.f129414o++;
        }
        this.f129415p.f129462g.j();
        return true;
    }

    @Override // fs2.c
    public String j() {
        return String.format("{new: %d removed: %d}", Integer.valueOf(this.f129413n), Integer.valueOf(this.f129414o));
    }

    @Override // fs2.c
    public int k() {
        return 3;
    }
}
