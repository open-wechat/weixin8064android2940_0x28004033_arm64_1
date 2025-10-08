package es2;

import android.database.Cursor;
import android.database.CursorWrapper;
import bv4.n0;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.wcdb.database.SQLiteStatement;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public abstract class a implements u {

    /* renamed from: d */
    public volatile boolean f223635d;

    /* renamed from: e */
    public rj.j f223636e;

    /* renamed from: f */
    public volatile t f223637f;

    /* renamed from: g */
    public SQLiteStatement f223638g;

    /* renamed from: h */
    public SQLiteStatement f223639h;

    /* renamed from: i */
    public SQLiteStatement f223640i;

    /* renamed from: m */
    public SQLiteStatement f223641m;

    /* renamed from: n */
    public SQLiteStatement f223642n;

    /* renamed from: o */
    public SQLiteStatement f223643o;

    /* renamed from: p */
    public SQLiteStatement f223644p;

    /* renamed from: q */
    public SQLiteStatement f223645q;

    public a() {
        m2.j(p(), "Create %s", getName());
    }

    @Override // es2.u
    public void A(int[] iArr, long j16) {
        ArrayList arrayList = new ArrayList(16);
        Cursor cursorO = ((com.tencent.mm.plugin.fts.o) this.f223637f).o(String.format("SELECT docid FROM %s WHERE type IN " + n.l(iArr) + " AND entity_id=?;", q()), new String[]{Long.toString(j16)});
        while (true) {
            CursorWrapper cursorWrapper = (CursorWrapper) cursorO;
            if (!cursorWrapper.moveToNext()) {
                ((com.tencent.mm.plugin.fts.e) cursorO).close();
                m(arrayList);
                return;
            }
            arrayList.add(Long.valueOf(cursorWrapper.getLong(0)));
        }
    }

    public abstract void B();

    @Override // es2.u
    public String C(String str, int i16) {
        if (x()) {
            String str2 = str + "\u200b" + i16;
            if (((u2) this.f223636e).k(str2)) {
                m2.j(p(), "hit lru insert content map", null);
                return (String) ((u2) this.f223636e).get(str2);
            }
        }
        Cursor cursorO = ((com.tencent.mm.plugin.fts.o) this.f223637f).o(String.format("SELECT content FROM %s JOIN %s ON (%s.docid = %s.rowid) WHERE aux_index=? AND subtype=?", q(), o(), q(), o()), new String[]{str, String.valueOf(i16)});
        CursorWrapper cursorWrapper = (CursorWrapper) cursorO;
        String string = cursorWrapper.moveToFirst() ? cursorWrapper.getString(0) : null;
        ((com.tencent.mm.plugin.fts.e) cursorO).close();
        return string;
    }

    public boolean D() {
        SQLiteStatement sQLiteStatement = this.f223638g;
        if (sQLiteStatement != null) {
            sQLiteStatement.close();
        }
        SQLiteStatement sQLiteStatement2 = this.f223639h;
        if (sQLiteStatement2 != null) {
            sQLiteStatement2.close();
        }
        SQLiteStatement sQLiteStatement3 = this.f223640i;
        if (sQLiteStatement3 != null) {
            sQLiteStatement3.close();
        }
        SQLiteStatement sQLiteStatement4 = this.f223641m;
        if (sQLiteStatement4 != null) {
            sQLiteStatement4.close();
        }
        SQLiteStatement sQLiteStatement5 = this.f223642n;
        if (sQLiteStatement5 != null) {
            sQLiteStatement5.close();
        }
        SQLiteStatement sQLiteStatement6 = this.f223645q;
        if (sQLiteStatement6 != null) {
            sQLiteStatement6.close();
        }
        rj.j jVar = this.f223636e;
        if (jVar != null) {
            ((rj.l) jVar).clear();
        }
        this.f223637f = null;
        return true;
    }

    public Cursor E(fs2.q qVar, int[] iArr, int[] iArr2, String str, boolean z16, boolean z17) {
        String str2;
        String str3;
        if (qVar.a()) {
            return new xu4.d();
        }
        String strF = qVar.f();
        String str4 = z16 ? String.format(", MMHighlight(%s, %d, type, subtype)", o(), Integer.valueOf(((ArrayList) qVar.f233103e).size())) : "";
        String str5 = str != null ? " AND aux_index = ?" : "";
        if (iArr2 == null || iArr2.length <= 0) {
            str2 = "";
        } else {
            str2 = " AND subtype IN " + n.l(iArr2);
        }
        if (iArr == null || iArr.length <= 0) {
            str3 = "";
        } else {
            str3 = " AND type IN " + n.l(iArr);
        }
        StringBuilder sb6 = new StringBuilder("SELECT %s.docid, type, subtype, entity_id, aux_index, timestamp");
        sb6.append(z17 ? ", content" : "");
        sb6.append(str4);
        sb6.append(" FROM %s NOT INDEXED JOIN %s ON (%s.docid = %s.rowid) WHERE %s MATCH '%s'");
        sb6.append(str3);
        sb6.append(str5);
        sb6.append(" AND status >= 0");
        sb6.append(str2);
        sb6.append(";");
        return ((com.tencent.mm.plugin.fts.o) this.f223637f).o(String.format(sb6.toString(), q(), q(), o(), q(), o(), o(), strF), str != null ? new String[]{str} : null);
    }

    public Cursor F(int[] iArr, boolean z16, boolean z17, boolean z18, boolean z19, boolean z26) {
        if (!z16 && !z17 && !z18 && !z19 && !z26) {
            return xu4.d.a();
        }
        if (iArr == null || iArr.length == 0) {
            return xu4.d.a();
        }
        StringBuilder sb6 = new StringBuilder(64);
        if (z16) {
            sb6.append("docid,");
        }
        if (z17) {
            sb6.append("entity_id,");
        }
        if (z18) {
            sb6.append("aux_index,");
        }
        if (z19) {
            sb6.append("timestamp,");
        }
        if (z26) {
            sb6.append("status,");
        }
        sb6.setLength(sb6.length() - 1);
        return ((com.tencent.mm.plugin.fts.o) this.f223637f).o(String.format("SELECT %s FROM %s WHERE type IN " + n.l(iArr) + ";", sb6.toString(), q()), null);
    }

    public void G(String str) {
        HashSet hashSet = new HashSet();
        for (String str2 : ((u2) this.f223636e).keySet()) {
            if (str2.startsWith(str)) {
                hashSet.add(str2);
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((u2) this.f223636e).remove((String) it.next());
        }
    }

    public void H(long j16, long j17) {
        ((com.tencent.mm.plugin.fts.o) this.f223637f).p(j16, j17);
    }

    public final void I(String str, long j16) {
        this.f223644p.bindLong(1, j16);
        this.f223644p.bindString(2, str);
        this.f223644p.execute();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        u uVar = (u) obj;
        if (getPriority() < uVar.getPriority()) {
            return -1;
        }
        return getPriority() > uVar.getPriority() ? 1 : 0;
    }

    @Override // es2.u
    public synchronized void create() {
        m2.j(p(), "OnCreate %s | isCreated =%b", getName(), Boolean.valueOf(this.f223635d));
        if (!this.f223635d && z()) {
            m2.j(p(), "SetCreated", null);
            this.f223635d = true;
        }
    }

    @Override // es2.u
    public final void destroy() {
        m2.j(p(), "OnDestroy %s | isCreated %b", getName(), Boolean.valueOf(this.f223635d));
        if (this.f223635d && D()) {
            m2.j(p(), "SetDestroyed", null);
            this.f223635d = false;
        }
    }

    @Override // es2.u
    public final void e0(int[] iArr, String str) {
        ArrayList arrayList = new ArrayList(16);
        Cursor cursorO = ((com.tencent.mm.plugin.fts.o) this.f223637f).o(String.format("SELECT docid FROM %s WHERE type IN " + n.l(iArr) + " AND aux_index=?;", q()), new String[]{str});
        while (true) {
            CursorWrapper cursorWrapper = (CursorWrapper) cursorO;
            if (!cursorWrapper.moveToNext()) {
                ((com.tencent.mm.plugin.fts.e) cursorO).close();
                m(arrayList);
                return;
            }
            arrayList.add(Long.valueOf(cursorWrapper.getLong(0)));
        }
    }

    public void h() {
        ((com.tencent.mm.plugin.fts.o) this.f223637f).a();
    }

    public boolean i(int i16, int i17) {
        return ((com.tencent.mm.plugin.fts.o) this.f223637f).b(i16, i17);
    }

    public void j() {
        ((com.tencent.mm.plugin.fts.o) this.f223637f).d();
    }

    public void k(int[] iArr) {
        ArrayList arrayList = new ArrayList(2048);
        Cursor cursorO = ((com.tencent.mm.plugin.fts.o) this.f223637f).o(String.format("SELECT docid FROM %s WHERE type IN " + n.l(iArr) + ";", q()), null);
        while (true) {
            CursorWrapper cursorWrapper = (CursorWrapper) cursorO;
            if (!cursorWrapper.moveToNext()) {
                ((com.tencent.mm.plugin.fts.e) cursorO).close();
                m(arrayList);
                return;
            }
            arrayList.add(Long.valueOf(cursorWrapper.getLong(0)));
        }
    }

    public final void l(long j16) {
        boolean zM = ((com.tencent.mm.plugin.fts.o) this.f223637f).m();
        if (!zM) {
            ((com.tencent.mm.plugin.fts.o) this.f223637f).a();
        }
        this.f223640i.bindLong(1, j16);
        try {
            this.f223640i.execute();
        } catch (Exception e16) {
            m2.n(p(), e16, "deleteIndexByDocId", new Object[0]);
        }
        this.f223641m.bindLong(1, j16);
        try {
            this.f223641m.execute();
        } catch (Exception e17) {
            m2.n(p(), e17, "deleteMetaByDocIdStmt", new Object[0]);
        }
        if (zM) {
            return;
        }
        j();
    }

    public final void m(List list) {
        boolean zM = ((com.tencent.mm.plugin.fts.o) this.f223637f).m();
        if (!zM) {
            ((com.tencent.mm.plugin.fts.o) this.f223637f).a();
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.f223640i.bindLong(1, ((Long) it.next()).longValue());
            try {
                this.f223640i.execute();
            } catch (Exception e16) {
                m2.n(p(), e16, "deleteIndexByDocIdStmt", new Object[0]);
            }
        }
        Iterator it5 = list.iterator();
        while (it5.hasNext()) {
            try {
                this.f223641m.bindLong(1, ((Long) it5.next()).longValue());
                this.f223641m.execute();
            } catch (Exception e17) {
                m2.n(p(), e17, "deleteMetaByDocIdStmt", new Object[0]);
            }
        }
        if (zM) {
            return;
        }
        j();
    }

    public String n() {
        return String.format("CREATE TABLE IF NOT EXISTS %s (docid INTEGER PRIMARY KEY, type INT, subtype INT DEFAULT 0, entity_id INTEGER, aux_index TEXT, timestamp INTEGER, status INT DEFAULT 0);", q());
    }

    public final String o() {
        return "FTS5Index" + r();
    }

    public String p() {
        return "MicroMsg.FTS.BaseFTS5NativeStorage";
    }

    public final String q() {
        return "FTS5Meta" + r();
    }

    public abstract String r();

    /* JADX WARN: Removed duplicated region for block: B:75:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void s(int r15, int r16, long r17, java.lang.String r19, long r20, java.lang.String r22) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: es2.a.s(int, int, long, java.lang.String, long, java.lang.String):void");
    }

    public List t(int[] iArr, String str, int i16) {
        Cursor cursorO = ((com.tencent.mm.plugin.fts.o) this.f223637f).o(String.format("SELECT docid FROM %s WHERE aux_index=? AND type IN " + n.l(iArr) + ";", q()), new String[]{str});
        ArrayList arrayList = new ArrayList();
        while (true) {
            CursorWrapper cursorWrapper = (CursorWrapper) cursorO;
            if (!cursorWrapper.moveToNext()) {
                ((com.tencent.mm.plugin.fts.e) cursorO).close();
                u(arrayList, i16);
                return arrayList;
            }
            arrayList.add(Long.valueOf(cursorWrapper.getLong(0)));
        }
    }

    public final void u(List list, int i16) {
        boolean zM = ((com.tencent.mm.plugin.fts.o) this.f223637f).m();
        if (!zM) {
            ((com.tencent.mm.plugin.fts.o) this.f223637f).a();
        }
        this.f223642n.bindLong(1, i16);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.f223642n.bindLong(2, ((Long) it.next()).longValue());
            this.f223642n.execute();
        }
        if (zM) {
            return;
        }
        ((com.tencent.mm.plugin.fts.o) this.f223637f).d();
    }

    public List w(int[] iArr, int i16) {
        Cursor cursorO = ((com.tencent.mm.plugin.fts.o) this.f223637f).o(String.format("SELECT docid, type, subtype, aux_index FROM %s WHERE type IN " + n.l(iArr) + ";", q()), null);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        while (true) {
            CursorWrapper cursorWrapper = (CursorWrapper) cursorO;
            if (!cursorWrapper.moveToNext()) {
                ((com.tencent.mm.plugin.fts.e) cursorO).close();
                u(arrayList2, i16);
                return arrayList;
            }
            fs2.d dVar = new fs2.d();
            dVar.f233044a = cursorWrapper.getLong(0);
            cursorWrapper.getInt(1);
            cursorWrapper.getInt(2);
            dVar.f233045b = cursorWrapper.getString(3);
            arrayList.add(dVar);
            arrayList2.add(Long.valueOf(dVar.f233044a));
        }
    }

    public boolean x() {
        return this instanceof ls2.b;
    }

    public abstract boolean y();

    public final boolean z() {
        if (!((d0) ((z) n0.c(z.class))).Ra()) {
            m2.j(p(), "Create Fail!", null);
            return false;
        }
        this.f223637f = ((d0) ((z) n0.c(z.class))).f129185f;
        m2.j(p(), "Create Success!", null);
        String strO = o();
        String strQ = q();
        m2.j(p(), "indexTableName=%s | metaTableName=%s | TableName=%s", strO, strQ, r());
        if (((com.tencent.mm.plugin.fts.o) this.f223637f).n(strO) && ((com.tencent.mm.plugin.fts.o) this.f223637f).n(strQ) && !y()) {
            m2.j(p(), "Table Exist, Not Need To Create", null);
        } else {
            m2.j(p(), "Table Not Exist, Need To Create", null);
            String str = String.format("DROP TABLE IF EXISTS %s;", strO);
            String str2 = String.format("DROP TABLE IF EXISTS %s;", strQ);
            ((com.tencent.mm.plugin.fts.o) this.f223637f).i(str);
            ((com.tencent.mm.plugin.fts.o) this.f223637f).i(str2);
            ((com.tencent.mm.plugin.fts.o) this.f223637f).i(String.format("CREATE VIRTUAL TABLE %s USING fts5(content, tokenize='mmSimple', prefix='1 2 3 4 5');", o()));
            ((com.tencent.mm.plugin.fts.o) this.f223637f).i(n());
            ((com.tencent.mm.plugin.fts.o) this.f223637f).i(String.format("CREATE INDEX IF NOT EXISTS %s_typeId ON %s(type, entity_id);", strQ, strQ));
            ((com.tencent.mm.plugin.fts.o) this.f223637f).i(String.format("CREATE INDEX IF NOT EXISTS %s_entity_id_subtype ON %s(entity_id, subtype);", strQ, strQ));
            ((com.tencent.mm.plugin.fts.o) this.f223637f).i(String.format("CREATE INDEX IF NOT EXISTS %s_aux_index_subtype ON %s(aux_index, subtype);", strQ, strQ));
            ((com.tencent.mm.plugin.fts.o) this.f223637f).i(String.format("CREATE INDEX IF NOT EXISTS %s_timestamp ON %s(timestamp);", strQ, strQ));
        }
        this.f223638g = ((com.tencent.mm.plugin.fts.o) this.f223637f).e(String.format("INSERT INTO %s (content) VALUES (?);", strO));
        this.f223639h = ((com.tencent.mm.plugin.fts.o) this.f223637f).e(String.format("INSERT OR REPLACE INTO %s (docid, type, subtype, entity_id, aux_index, timestamp) VALUES (last_insert_rowid(), ?, ?, ?, ?, ?);", strQ));
        this.f223640i = ((com.tencent.mm.plugin.fts.o) this.f223637f).e(String.format("DELETE FROM %s WHERE rowid=?;", strO));
        this.f223641m = ((com.tencent.mm.plugin.fts.o) this.f223637f).e(String.format("DELETE FROM %s WHERE docid=?;", strQ));
        this.f223642n = ((com.tencent.mm.plugin.fts.o) this.f223637f).e(String.format("UPDATE %s SET status=? WHERE docid=?;", strQ));
        this.f223643o = ((com.tencent.mm.plugin.fts.o) this.f223637f).e(String.format("UPDATE %s SET status=? WHERE aux_index=? AND status=?", strQ));
        this.f223644p = ((com.tencent.mm.plugin.fts.o) this.f223637f).e(String.format("UPDATE %s SET timestamp=? WHERE aux_index=?", strQ));
        this.f223645q = ((com.tencent.mm.plugin.fts.o) this.f223637f).e("SELECT mm_last_error();");
        this.f223636e = new rj.l(100);
        B();
        return true;
    }
}
