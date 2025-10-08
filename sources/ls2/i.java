package ls2;

import com.tencent.mm.plugin.fts.o;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.wcdb.database.SQLiteStatement;
import r53.i3;
import rg0.j1;

/* loaded from: classes9.dex */
public class i extends es2.a {

    /* renamed from: r */
    public SQLiteStatement f300252r;

    /* renamed from: s */
    public SQLiteStatement f300253s;

    /* renamed from: t */
    public SQLiteStatement f300254t;

    @Override // es2.a
    public void B() {
        if (y()) {
            ((o) this.f223637f).p(-100L, 6L);
        }
        ((o) this.f223637f).i(String.format("CREATE INDEX IF NOT EXISTS %s_query ON %s(query);", q(), q()));
        ((o) this.f223637f).i(String.format("CREATE INDEX IF NOT EXISTS %s_score ON %s(score);", q(), q()));
        this.f300252r = ((o) this.f223637f).e(String.format("INSERT INTO %s (content) VALUES (?);", o()));
        this.f300253s = ((o) this.f223637f).e(String.format("INSERT OR REPLACE INTO %s (docid, type, subtype, entity_id, aux_index, timestamp, query, score, scene, meta_content) VALUES (last_insert_rowid(), ?, ?, ?, ?, ?, ?, ?, ?, ?);", q()));
        this.f300254t = ((o) this.f223637f).e(String.format("UPDATE %s SET status=? WHERE aux_index=?", q()));
    }

    @Override // es2.a
    public boolean D() {
        super.D();
        this.f300252r.close();
        this.f300253s.close();
        this.f300254t.close();
        return true;
    }

    public boolean J(String str) {
        return ((u1) ((i3) j1.s(i3.class))).Ka().A5(str) < System.currentTimeMillis() - 5184000000L;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int L() {
        /*
            Method dump skipped, instructions count: 582
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ls2.i.L():int");
    }

    @Override // es2.u
    public String getName() {
        return "FTS5TopHitsStorage";
    }

    @Override // es2.u
    public int getPriority() {
        return 768;
    }

    @Override // es2.u
    public int getType() {
        return 1;
    }

    @Override // es2.a
    public String n() {
        return String.format("CREATE TABLE IF NOT EXISTS %s (docid INTEGER PRIMARY KEY, type INT, subtype INT DEFAULT 0, entity_id INTEGER, aux_index TEXT, timestamp INTEGER, status INT DEFAULT 0, query TEXT COLLATE NOCASE, score INT, scene INT, meta_content TEXT);", q());
    }

    @Override // es2.a
    public String p() {
        return "MicroMsg.FTS.FTS5TopHitsStorage";
    }

    @Override // es2.a
    public String r() {
        return "TopHits";
    }

    @Override // es2.a
    public boolean y() {
        return !i(-100, 6);
    }
}
