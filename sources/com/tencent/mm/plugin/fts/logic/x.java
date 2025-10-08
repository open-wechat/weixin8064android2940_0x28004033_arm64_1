package com.tencent.mm.plugin.fts.logic;

import android.database.Cursor;
import android.database.CursorWrapper;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes9.dex */
public class x extends fs2.c {

    /* renamed from: n, reason: collision with root package name */
    public final String f129486n;

    /* renamed from: o, reason: collision with root package name */
    public int f129487o = 0;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ v0 f129488p;

    public x(v0 v0Var, String str) {
        this.f129488p = v0Var;
        this.f129486n = str;
    }

    @Override // fs2.c
    public String getName() {
        return "DeleteContactTask";
    }

    @Override // fs2.c
    public boolean i() {
        String str = this.f129486n;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchContactLogic", "Delete Contact %s", str);
        v0 v0Var = this.f129488p;
        ls2.b bVar = v0Var.f129462g;
        int[] iArr = es2.d.f223662i;
        bVar.e0(iArr, str);
        ((com.tencent.mm.plugin.fts.d0) bv4.n0.c(com.tencent.mm.plugin.fts.d0.class)).Pa().f129278g.e0(iArr, str);
        Cursor cursorO = ((com.tencent.mm.plugin.fts.o) v0Var.f129462g.f223637f).o("SELECT DISTINCT chatroom FROM FTS5ChatRoomMembers WHERE member=?;", new String[]{str});
        HashSet hashSet = new HashSet();
        while (true) {
            CursorWrapper cursorWrapper = (CursorWrapper) cursorO;
            if (!cursorWrapper.moveToNext()) {
                break;
            }
            hashSet.add(cursorWrapper.getString(0));
        }
        ((com.tencent.mm.plugin.fts.e) cursorO).close();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (!v0Var.f129465m.containsKey(str2)) {
                v0Var.f129465m.put(str2, v0Var.f129462g.t(es2.d.f223662i, str2, 1));
                ((com.tencent.mm.plugin.fts.d0) bv4.n0.c(com.tencent.mm.plugin.fts.d0.class)).Pa().j(str2);
                this.f129487o++;
            }
        }
        return true;
    }

    @Override // fs2.c
    public String j() {
        return String.format("{username: %s mDirtyCount: %d}", this.f129486n, Integer.valueOf(this.f129487o));
    }
}
