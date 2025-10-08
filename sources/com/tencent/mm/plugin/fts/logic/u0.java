package com.tencent.mm.plugin.fts.logic;

import android.database.Cursor;
import android.database.CursorWrapper;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes9.dex */
public class u0 extends fs2.c {

    /* renamed from: n, reason: collision with root package name */
    public final long f129446n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ v0 f129447o;

    public u0(v0 v0Var, long j16) {
        this.f129447o = v0Var;
        this.f129446n = j16;
    }

    @Override // fs2.c
    public String getName() {
        return "UpdateLabelTask";
    }

    @Override // fs2.c
    public boolean i() {
        ArrayList arrayList = new ArrayList(32);
        ls2.b bVar = this.f129447o.f129462g;
        long j16 = this.f129446n;
        Cursor cursorO = ((com.tencent.mm.plugin.fts.o) bVar.f223637f).o("SELECT user FROM FTS5ContactLabels WHERE label_id=?;", new String[]{Long.toString(j16)});
        while (true) {
            CursorWrapper cursorWrapper = (CursorWrapper) cursorO;
            if (!cursorWrapper.moveToNext()) {
                break;
            }
            arrayList.add(cursorWrapper.getString(0));
        }
        ((com.tencent.mm.plugin.fts.e) cursorO).close();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!this.f129447o.f129465m.containsKey(str)) {
                this.f129447o.f129465m.put(str, this.f129447o.f129462g.t(es2.d.f223663j, str, 1));
            }
        }
        return true;
    }

    @Override // fs2.c
    public String j() {
        return String.format("{mLabelId: %d mContactCount: %d}", Long.valueOf(this.f129446n), 0);
    }
}
