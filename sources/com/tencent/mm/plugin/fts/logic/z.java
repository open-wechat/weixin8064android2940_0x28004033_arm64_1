package com.tencent.mm.plugin.fts.logic;

import android.database.Cursor;
import android.database.CursorWrapper;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class z extends fs2.c {

    /* renamed from: n, reason: collision with root package name */
    public int f129513n = 0;

    /* renamed from: o, reason: collision with root package name */
    public int f129514o = 0;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ v0 f129515p;

    public z(v0 v0Var, l lVar) {
        this.f129515p = v0Var;
    }

    @Override // fs2.c
    public String getName() {
        return "LoadLabelCacheTask";
    }

    @Override // fs2.c
    public boolean i() {
        Cursor cursorO = ((com.tencent.mm.plugin.fts.o) this.f129515p.f129462g.f223637f).o("SELECT user, label_id FROM FTS5ContactLabels;", null);
        while (true) {
            CursorWrapper cursorWrapper = (CursorWrapper) cursorO;
            if (!cursorWrapper.moveToNext()) {
                ((com.tencent.mm.plugin.fts.e) cursorO).close();
                return true;
            }
            String string = cursorWrapper.getString(0);
            long j16 = cursorWrapper.getLong(1);
            List arrayList = (List) this.f129515p.f129467o.get(string);
            if (arrayList == null) {
                arrayList = new ArrayList(16);
                this.f129515p.f129467o.put(string, arrayList);
                this.f129513n++;
            }
            arrayList.add(Long.valueOf(j16));
            this.f129514o++;
        }
    }

    @Override // fs2.c
    public String j() {
        return String.format("{users: %d labels: %d}", Integer.valueOf(this.f129513n), Integer.valueOf(this.f129514o));
    }
}
