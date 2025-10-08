package b02;

import com.tencent.mm.plugin.fts.o;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wcdb.database.SQLiteException;
import com.tencent.wcdb.database.SQLiteStatement;
import es2.n;

/* loaded from: classes9.dex */
public class a extends es2.a {

    /* renamed from: r, reason: collision with root package name */
    public SQLiteStatement f10536r;

    @Override // es2.a
    public void B() {
        if (y()) {
            ((o) this.f223637f).p(-106L, 4L);
        }
        this.f10536r = ((o) this.f223637f).e(String.format("INSERT INTO %s (docid, type, subtype, entity_id, aux_index, timestamp, fav_type) VALUES (last_insert_rowid(), ?, ?, ?, ?, ?, ?);", q()));
    }

    public void J(int i16, int i17, long j16, String str, long j17, String str2, int i18) {
        String strA = n.a(str2);
        if (x8.K0(strA)) {
            return;
        }
        boolean zM = ((o) this.f223637f).m();
        if (!zM) {
            ((o) this.f223637f).a();
        }
        try {
            this.f223638g.bindString(1, strA);
            this.f223638g.execute();
            this.f10536r.bindLong(1, i16);
            this.f10536r.bindLong(2, i17);
            this.f10536r.bindLong(3, j16);
            this.f10536r.bindString(4, str);
            this.f10536r.bindLong(5, j17);
            this.f10536r.bindLong(6, i18);
            this.f10536r.execute();
            if (zM) {
                return;
            }
            ((o) this.f223637f).d();
        } catch (SQLiteException e16) {
            m2.e("MicroMsg.FTS.FTS5FavoriteStorage", String.format("Failed inserting index: 0x%x, %d, %d, %s, %d", Integer.valueOf(i16), Integer.valueOf(i17), Long.valueOf(j16), str, Long.valueOf(j17)), null);
            String strSimpleQueryForString = this.f223645q.simpleQueryForString();
            if (strSimpleQueryForString != null && strSimpleQueryForString.length() > 0) {
                m2.e("MicroMsg.FTS.FTS5FavoriteStorage", ">> ".concat(strSimpleQueryForString), null);
            }
            throw e16;
        }
    }

    @Override // es2.u
    public String getName() {
        return "FTS5FavoriteStorage";
    }

    @Override // es2.u
    public int getPriority() {
        return 256;
    }

    @Override // es2.u
    public int getType() {
        return 256;
    }

    @Override // es2.a
    public String n() {
        return String.format("CREATE TABLE IF NOT EXISTS %s (docid INTEGER PRIMARY KEY, type INT, subtype INT DEFAULT 0, entity_id INTEGER, aux_index TEXT, timestamp INTEGER, status INT DEFAULT 0, fav_type INT DEFAULT 0);", q());
    }

    @Override // es2.a
    public String r() {
        return "Favorite";
    }

    @Override // es2.a
    public boolean y() {
        return !i(-106, 4);
    }
}
