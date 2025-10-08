package ls2;

import android.database.Cursor;
import com.tencent.mm.plugin.fts.o;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wcdb.core.Database;
import com.tencent.wcdb.database.SQLiteStatement;
import fs2.q;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes9.dex */
public class f extends es2.a {

    /* renamed from: r */
    public SQLiteStatement f300245r;

    /* renamed from: s */
    public SQLiteStatement f300246s;

    @Override // es2.a
    public void B() {
        if (y()) {
            ((o) this.f223637f).p(-105L, 3L);
            ((o) this.f223637f).p(-200L, Database.DictDefaultMatchValue);
        }
        ((o) this.f223637f).i(String.format("CREATE INDEX IF NOT EXISTS %s_timestamp ON %s(timestamp);", q(), q()));
        ((o) this.f223637f).i(String.format("CREATE INDEX IF NOT EXISTS %s_talker ON %s(talker);", q(), q()));
        this.f300245r = ((o) this.f223637f).e(String.format("UPDATE %s SET status = ? WHERE aux_index = ? AND status <> ?", q()));
        this.f300246s = ((o) this.f223637f).e(String.format("INSERT OR REPLACE INTO %s (docid, type, subtype, entity_id, aux_index, timestamp, talker) VALUES (last_insert_rowid(), ?, ?, ?, ?, ?, ?);", q()));
    }

    @Override // es2.a
    public boolean D() {
        this.f300245r.close();
        this.f300246s.close();
        super.D();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void J(int r12, int r13, long r14, java.lang.String r16, long r17, java.lang.String r19, java.lang.String r20) {
        /*
            r11 = this;
            r1 = r11
            r9 = r16
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r19)
            if (r0 == 0) goto La
            return
        La:
            java.lang.Class<es2.z> r0 = es2.z.class
            bv4.m r0 = bv4.n0.c(r0)
            es2.z r0 = (es2.z) r0
            r2 = r0
            com.tencent.mm.plugin.fts.d0 r2 = (com.tencent.mm.plugin.fts.d0) r2
            r3 = r12
            r4 = r13
            r5 = r14
            r7 = r16
            r8 = r19
            r2.sb(r3, r4, r5, r7, r8)
            com.tencent.wcdb.database.SQLiteStatement r0 = r1.f223638g     // Catch: com.tencent.wcdb.database.SQLiteException -> L6b
            r2 = 1
            r3 = r19
            r0.bindString(r2, r3)     // Catch: com.tencent.wcdb.database.SQLiteException -> L6b
            com.tencent.wcdb.database.SQLiteStatement r0 = r1.f223638g     // Catch: com.tencent.wcdb.database.SQLiteException -> L6b
            r0.execute()     // Catch: com.tencent.wcdb.database.SQLiteException -> L6b
            com.tencent.wcdb.database.SQLiteStatement r0 = r1.f300246s     // Catch: com.tencent.wcdb.database.SQLiteException -> L6b
            r3 = r12
            long r4 = (long) r3
            r0.bindLong(r2, r4)     // Catch: com.tencent.wcdb.database.SQLiteException -> L69
            com.tencent.wcdb.database.SQLiteStatement r0 = r1.f300246s     // Catch: com.tencent.wcdb.database.SQLiteException -> L69
            r2 = 2
            r4 = r13
            long r5 = (long) r4
            r0.bindLong(r2, r5)     // Catch: com.tencent.wcdb.database.SQLiteException -> L67
            com.tencent.wcdb.database.SQLiteStatement r0 = r1.f300246s     // Catch: com.tencent.wcdb.database.SQLiteException -> L67
            r2 = 3
            r5 = r14
            r0.bindLong(r2, r14)     // Catch: com.tencent.wcdb.database.SQLiteException -> L65
            com.tencent.wcdb.database.SQLiteStatement r0 = r1.f300246s     // Catch: com.tencent.wcdb.database.SQLiteException -> L65
            r2 = 4
            r0.bindString(r2, r9)     // Catch: com.tencent.wcdb.database.SQLiteException -> L65
            com.tencent.wcdb.database.SQLiteStatement r0 = r1.f300246s     // Catch: com.tencent.wcdb.database.SQLiteException -> L65
            r2 = 5
            r7 = r17
            r0.bindLong(r2, r7)     // Catch: com.tencent.wcdb.database.SQLiteException -> L63
            com.tencent.wcdb.database.SQLiteStatement r0 = r1.f300246s     // Catch: com.tencent.wcdb.database.SQLiteException -> L63
            java.lang.String r2 = ""
            if (r20 != 0) goto L57
            goto L59
        L57:
            r2 = r20
        L59:
            r10 = 6
            r0.bindString(r10, r2)     // Catch: com.tencent.wcdb.database.SQLiteException -> L63
            com.tencent.wcdb.database.SQLiteStatement r0 = r1.f300246s     // Catch: com.tencent.wcdb.database.SQLiteException -> L63
            r0.execute()     // Catch: com.tencent.wcdb.database.SQLiteException -> L63
            return
        L63:
            r0 = move-exception
            goto L71
        L65:
            r0 = move-exception
            goto L6f
        L67:
            r0 = move-exception
            goto L6e
        L69:
            r0 = move-exception
            goto L6d
        L6b:
            r0 = move-exception
            r3 = r12
        L6d:
            r4 = r13
        L6e:
            r5 = r14
        L6f:
            r7 = r17
        L71:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r12)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r13)
            java.lang.Long r4 = java.lang.Long.valueOf(r14)
            java.lang.Long r5 = java.lang.Long.valueOf(r17)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3, r4, r9, r5}
            java.lang.String r3 = "Failed inserting index: 0x%x, %d, %d, %s, %d"
            java.lang.String r2 = java.lang.String.format(r3, r2)
            java.lang.String r3 = "MicroMsg.FTS.FTS5MessageStorage"
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.e(r3, r2, r4)
            com.tencent.wcdb.database.SQLiteStatement r2 = r1.f223645q
            java.lang.String r2 = r2.simpleQueryForString()
            if (r2 == 0) goto La8
            int r5 = r2.length()
            if (r5 <= 0) goto La8
            java.lang.String r5 = ">> "
            java.lang.String r2 = r5.concat(r2)
            com.tencent.mm.sdk.platformtools.m2.e(r3, r2, r4)
        La8:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ls2.f.J(int, int, long, java.lang.String, long, java.lang.String, java.lang.String):void");
    }

    public Cursor L(q qVar, String str, Set set) {
        String strF = qVar.f();
        String str2 = "";
        String str3 = !x8.K0(str) ? String.format(" AND aux_index = '%s'", str) : "";
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str4 = (String) it.next();
            stringBuffer.append("'");
            stringBuffer.append(str4);
            stringBuffer.append("',");
        }
        if (stringBuffer.length() > 0) {
            str2 = " AND talker IN (" + stringBuffer.substring(0, stringBuffer.length() - 1) + ")";
        }
        return ((o) this.f223637f).o(String.format("SELECT %s.docid, type, subtype, entity_id, aux_index, timestamp, talker FROM %s JOIN %s ON (%s.docid = %s.rowid) WHERE %s MATCH '%s'" + str2 + str3 + " AND status >= 0;", q(), q(), o(), q(), o(), o(), strF), null);
    }

    @Override // es2.u
    public String getName() {
        return "FTS5MessageStorage";
    }

    @Override // es2.u
    public int getPriority() {
        return 4;
    }

    @Override // es2.u
    public int getType() {
        return 4;
    }

    @Override // es2.a
    public String n() {
        return String.format("CREATE TABLE IF NOT EXISTS %s (docid INTEGER PRIMARY KEY, type INT, subtype INT DEFAULT 0, entity_id INTEGER, aux_index TEXT, timestamp INTEGER, status INT DEFAULT 0, talker TEXT);", q());
    }

    @Override // es2.a
    public String p() {
        return "MicroMsg.FTS.FTS5MessageStorage";
    }

    @Override // es2.a
    public String r() {
        return "Message";
    }

    @Override // es2.a
    public boolean y() {
        return !i(-105, 3);
    }
}
