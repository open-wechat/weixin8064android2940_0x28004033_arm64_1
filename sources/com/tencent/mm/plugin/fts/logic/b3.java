package com.tencent.mm.plugin.fts.logic;

import android.database.Cursor;
import android.database.CursorWrapper;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* loaded from: classes9.dex */
public class b3 extends fs2.c {

    /* renamed from: n, reason: collision with root package name */
    public String f129262n;

    /* renamed from: o, reason: collision with root package name */
    public fs2.w f129263o;

    /* renamed from: p, reason: collision with root package name */
    public int f129264p;

    /* renamed from: q, reason: collision with root package name */
    public HashMap f129265q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ c3 f129266r;

    public b3(c3 c3Var, y2 y2Var) {
        this.f129266r = c3Var;
    }

    @Override // fs2.c
    public String getName() {
        return "UpdateTopHitsWithQueryTask";
    }

    @Override // fs2.c
    public boolean i() {
        int i16;
        int i17;
        String str;
        String str2;
        String str3;
        long j16;
        long j17;
        ls2.i iVar = this.f129266r.f129278g;
        String str4 = this.f129262n;
        fs2.w wVar = this.f129263o;
        int i18 = this.f129264p;
        HashMap map = this.f129265q;
        iVar.getClass();
        String strTrim = str4.trim();
        map.remove(wVar.f233145e);
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i19 = wVar.f233142b;
        if ((i19 == 131072 || i19 == 131075) && iVar.J(wVar.f233145e)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5TopHitsStorage", "last contact msg time older than 60 days", null);
            return true;
        }
        ((com.tencent.mm.plugin.fts.o) iVar.f223637f).a();
        Cursor cursorO = ((com.tencent.mm.plugin.fts.o) iVar.f223637f).o(String.format("SELECT docid, score FROM %s WHERE query=? AND aux_index=? AND subtype = ? AND scene=?;", iVar.q()), new String[]{strTrim, wVar.f233145e, String.valueOf(wVar.f233143c), String.valueOf(i18)});
        CursorWrapper cursorWrapper = (CursorWrapper) cursorO;
        if (cursorWrapper.moveToNext()) {
            i17 = cursorWrapper.getInt(0);
            i16 = cursorWrapper.getInt(1);
        } else {
            i16 = -1;
            i17 = -1;
        }
        ((com.tencent.mm.plugin.fts.e) cursorO).close();
        String str5 = "";
        String str6 = "";
        for (Map.Entry entry : map.entrySet()) {
            if (!((String) entry.getValue()).equals("\u200bchatroom_tophits")) {
                str6 = str6 + "'" + ((String) entry.getKey()) + "',";
            }
        }
        if (str6.length() > 0) {
            str2 = "MicroMsg.FTS.FTS5TopHitsStorage";
            StringBuilder sb6 = new StringBuilder("AND aux_index IN (");
            str = strTrim;
            sb6.append(str6.substring(0, str6.length() - 1));
            sb6.append(")");
            ((com.tencent.mm.plugin.fts.o) iVar.f223637f).i(String.format("UPDATE %s SET score=CASE WHEN score > 6 THEN 6 WHEN score > 2 THEN (score - 1) ELSE score END WHERE scene = %d %s;", iVar.q(), Integer.valueOf(i18), sb6.toString()));
        } else {
            str = strTrim;
            str2 = "MicroMsg.FTS.FTS5TopHitsStorage";
        }
        String str7 = "";
        for (Map.Entry entry2 : map.entrySet()) {
            if (((String) entry2.getValue()).equals("\u200bchatroom_tophits")) {
                str7 = str7 + "'" + ((String) entry2.getKey()) + "',";
            }
        }
        if (str7.length() > 0) {
            ((com.tencent.mm.plugin.fts.o) iVar.f223637f).j(String.format("UPDATE %s SET score=CASE WHEN score = 1 THEN 0 WHEN score < 5 THEN (score - 1) ELSE 4 END WHERE query = ? AND scene = %d %s;", iVar.q(), Integer.valueOf(i18), "AND aux_index IN(" + str7.substring(0, str7.length() - 1) + ")"), new String[]{"\u200bchatroom_tophits"});
        }
        if (i17 < 0 || i16 < 0) {
            iVar.f300252r.bindString(1, wVar.f233148h);
            iVar.f300252r.execute();
            iVar.f300253s.bindLong(1, wVar.f233142b);
            iVar.f300253s.bindLong(2, wVar.f233143c);
            iVar.f300253s.bindLong(3, wVar.f233144d);
            iVar.f300253s.bindString(4, wVar.f233145e);
            iVar.f300253s.bindLong(5, jCurrentTimeMillis);
            str3 = str;
            iVar.f300253s.bindString(6, str3);
            iVar.f300253s.bindLong(7, 3L);
            iVar.f300253s.bindLong(8, i18);
            iVar.f300253s.bindString(9, wVar.f233148h);
            iVar.f300253s.execute();
        } else {
            ((com.tencent.mm.plugin.fts.o) iVar.f223637f).j(String.format("UPDATE %s SET score=?, timestamp=? WHERE docid=?", iVar.q()), new String[]{String.valueOf(i16 > 6 ? i16 + 1 : i16 + 3), String.valueOf(jCurrentTimeMillis), String.valueOf(i17)});
            str3 = str;
        }
        ((com.tencent.mm.plugin.fts.o) iVar.f223637f).d();
        String[] strArrSplit = es2.c.f223652f.split(str3);
        if (strArrSplit.length <= 1 || wVar.f233142b != 131075 || wVar.f233143c != 38) {
            return true;
        }
        HashSet hashSet = new HashSet();
        Cursor cursorO2 = ((com.tencent.mm.plugin.fts.o) iVar.f223637f).o(String.format("SELECT docid, query, score, scene, aux_index, entity_id, type, subtype, timestamp, meta_content FROM %s WHERE aux_index=? AND query=?;", iVar.q()), new String[]{wVar.f233145e, "\u200bchatroom_tophits"});
        CursorWrapper cursorWrapper2 = (CursorWrapper) cursorO2;
        if (cursorWrapper2.moveToNext()) {
            long j18 = cursorWrapper2.getLong(0);
            cursorWrapper2.getString(1);
            j17 = cursorWrapper2.getLong(2);
            cursorWrapper2.getLong(3);
            cursorWrapper2.getString(4);
            cursorWrapper2.getLong(5);
            cursorWrapper2.getInt(6);
            cursorWrapper2.getInt(7);
            cursorWrapper2.getLong(8);
            String string = cursorWrapper2.getString(9);
            for (String str8 : es2.c.f223649c.split(string)) {
                hashSet.add(str8);
            }
            str5 = string;
            j16 = j18;
        } else {
            j16 = 0;
            j17 = 0;
        }
        ((com.tencent.mm.plugin.fts.e) cursorO2).close();
        String str9 = str5;
        for (int i26 = 0; i26 < wVar.f233154n.size() && i26 < strArrSplit.length; i26++) {
            fs2.k kVar = (fs2.k) wVar.f233154n.get(i26);
            if (hashSet.add(kVar.f233082c)) {
                str9 = str9 + kVar.f233082c + "\u200b";
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(str2, "update tophits content=%s", str9);
        if (j16 > 0) {
            iVar.l(j16);
        }
        long j19 = i18;
        String str10 = wVar.f233145e;
        long j26 = wVar.f233144d;
        int i27 = wVar.f233142b;
        int i28 = wVar.f233143c;
        ((com.tencent.mm.plugin.fts.o) iVar.f223637f).a();
        iVar.f300252r.bindString(1, str9);
        iVar.f300252r.execute();
        iVar.f300253s.bindLong(1, i27);
        iVar.f300253s.bindLong(2, i28);
        iVar.f300253s.bindLong(3, j26);
        iVar.f300253s.bindString(4, str10);
        iVar.f300253s.bindLong(5, jCurrentTimeMillis);
        iVar.f300253s.bindString(6, "\u200bchatroom_tophits");
        iVar.f300253s.bindLong(7, j17 + 1);
        iVar.f300253s.bindLong(8, j19);
        iVar.f300253s.bindString(9, str9);
        iVar.f300253s.execute();
        ((com.tencent.mm.plugin.fts.o) iVar.f223637f).d();
        return true;
    }

    public String toString() {
        return String.format("%s : query=%s scene=%d", super.toString(), this.f129262n, Integer.valueOf(this.f129264p));
    }
}
