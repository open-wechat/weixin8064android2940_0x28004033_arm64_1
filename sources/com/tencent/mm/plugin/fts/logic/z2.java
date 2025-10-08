package com.tencent.mm.plugin.fts.logic;

import android.database.Cursor;
import android.database.CursorWrapper;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class z2 extends fs2.c {

    /* renamed from: n, reason: collision with root package name */
    public int f129522n;

    /* renamed from: o, reason: collision with root package name */
    public int f129523o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ c3 f129524p;

    public z2(c3 c3Var, y2 y2Var) {
        this.f129524p = c3Var;
    }

    @Override // fs2.c
    public String getName() {
        return "BuildTopHitsIndexTask";
    }

    @Override // fs2.c
    public boolean i() {
        this.f129523o = this.f129524p.f129278g.L();
        long jCurrentTimeMillis = System.currentTimeMillis() - 5184000000L;
        ls2.i iVar = this.f129524p.f129278g;
        String str = String.format("SELECT docid FROM %s WHERE timestamp < ? OR score = 0;", iVar.q());
        Cursor cursorO = ((com.tencent.mm.plugin.fts.o) iVar.f223637f).o(str, new String[]{String.valueOf(jCurrentTimeMillis)});
        LinkedList linkedList = new LinkedList();
        while (true) {
            CursorWrapper cursorWrapper = (CursorWrapper) cursorO;
            if (!cursorWrapper.moveToNext()) {
                ((com.tencent.mm.plugin.fts.e) cursorO).close();
                iVar.m(linkedList);
                this.f129522n = linkedList.size();
                return true;
            }
            linkedList.add(Long.valueOf(cursorWrapper.getLong(0)));
        }
    }

    @Override // fs2.c
    public String j() {
        return String.format("{topHitsUpdateCount: %d deleteExpiredCount: %d}", Integer.valueOf(this.f129523o), Integer.valueOf(this.f129522n));
    }
}
