package com.tencent.mm.plugin.fts.logic;

import android.database.Cursor;
import android.database.CursorWrapper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public class b0 extends fs2.c {

    /* renamed from: n, reason: collision with root package name */
    public final String f129255n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f129256o = false;

    /* renamed from: p, reason: collision with root package name */
    public boolean f129257p = false;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ v0 f129258q;

    public b0(v0 v0Var, String str) {
        this.f129258q = v0Var;
        this.f129255n = str;
    }

    @Override // fs2.c
    public String getName() {
        return "MarkContactDirtyTask";
    }

    @Override // fs2.c
    public boolean i() {
        String str = this.f129255n;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchContactLogic", "Dirty Contact %s", str);
        v0 v0Var = this.f129258q;
        if (v0Var.f129465m.containsKey(str)) {
            this.f129256o = true;
            return true;
        }
        v0Var.f129462g.G(str);
        List listT = v0Var.f129462g.t(es2.d.f223662i, str, 1);
        v0Var.f129465m.put(str, listT);
        if (((ArrayList) listT).isEmpty()) {
            this.f129257p = true;
            ((com.tencent.mm.plugin.fts.t) v0Var.f129460e).b(65556, new y(v0Var, str));
            return true;
        }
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
            v0Var.f129462g.G(str2);
            if (!v0Var.f129465m.containsKey(str2)) {
                v0Var.f129465m.put(str2, v0Var.f129462g.t(es2.d.f223662i, str2, 1));
            }
        }
        v0Var.f129464i.remove(str);
        ((com.tencent.mm.plugin.fts.d0) bv4.n0.c(com.tencent.mm.plugin.fts.d0.class)).Pa().j(str);
        return true;
    }

    @Override // fs2.c
    public String j() {
        return String.format("{username: %s cached: %b isSkipped: %b}", this.f129255n, Boolean.valueOf(this.f129256o), Boolean.valueOf(this.f129257p));
    }

    @Override // fs2.c
    public int k() {
        return 17;
    }
}
