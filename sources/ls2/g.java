package ls2;

import bv4.n0;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.plugin.fts.o;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.database.SQLiteStatement;
import es2.t;
import es2.u;
import es2.z;
import org.chromium.net.NetError;

/* loaded from: classes9.dex */
public class g implements u {

    /* renamed from: d, reason: collision with root package name */
    public boolean f300247d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f300248e;

    /* renamed from: f, reason: collision with root package name */
    public SQLiteStatement f300249f;

    /* renamed from: g, reason: collision with root package name */
    public t f300250g;

    public g() {
        m2.j("MicroMsg.FTS.FTS5SOSHistoryStorage", "Create %s", "FTS5SOSHistoryStorage");
    }

    @Override // es2.u
    public void A(int[] iArr, long j16) {
    }

    @Override // es2.u
    public String C(String str, int i16) {
        return null;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return 0;
    }

    @Override // es2.u
    public void create() {
        boolean z16;
        m2.j("MicroMsg.FTS.FTS5SOSHistoryStorage", "OnCreate %s | isCreated =%b", "FTS5SOSHistoryStorage", Boolean.valueOf(this.f300247d));
        if (this.f300247d) {
            return;
        }
        if (((d0) ((z) n0.c(z.class))).Ra()) {
            this.f300250g = ((d0) ((z) n0.c(z.class))).f129185f;
            m2.j("MicroMsg.FTS.FTS5SOSHistoryStorage", "Create Success!", null);
            if (((o) this.f300250g).n("FTS5MetaSOSHistory") && ((o) this.f300250g).b(NetError.ERR_ADDRESS_UNREACHABLE, 2)) {
                m2.j("MicroMsg.FTS.FTS5SOSHistoryStorage", "Table Exist, Not Need To Create", null);
            } else {
                m2.j("MicroMsg.FTS.FTS5SOSHistoryStorage", "Table Not Exist, Need To Create", null);
                ((o) this.f300250g).i(String.format("DROP TABLE IF EXISTS %s;", "FTS5MetaSOSHistory"));
                ((o) this.f300250g).i(String.format("CREATE TABLE IF NOT EXISTS %s (key TEXT PRIMARY KEY, timestamp INTEGER, content TEXT);", "FTS5MetaSOSHistory"));
                ((o) this.f300250g).i(String.format("CREATE INDEX IF NOT EXISTS SOSHistory_timestamp ON %s(timestamp);", "FTS5MetaSOSHistory"));
                ((o) this.f300250g).p(-109L, 2L);
            }
            this.f300249f = ((o) this.f300250g).e(String.format("INSERT OR REPLACE INTO %s (key, timestamp, content) VALUES (?, ?, ?);", "FTS5MetaSOSHistory"));
            z16 = true;
        } else {
            m2.j("MicroMsg.FTS.FTS5SOSHistoryStorage", "Create Fail!", null);
            z16 = false;
        }
        if (z16) {
            m2.j("MicroMsg.FTS.FTS5SOSHistoryStorage", "SetCreated", null);
            this.f300247d = true;
        }
    }

    @Override // es2.u
    public void destroy() {
        m2.j("MicroMsg.FTS.FTS5SOSHistoryStorage", "OnDestroy %s | isDestroyed %b | isCreated %b", "FTS5SOSHistoryStorage", Boolean.valueOf(this.f300248e), Boolean.valueOf(this.f300247d));
        if (this.f300248e || !this.f300247d) {
            return;
        }
        this.f300249f.close();
        m2.j("MicroMsg.FTS.FTS5SOSHistoryStorage", "SetDestroyed", null);
        this.f300248e = true;
    }

    @Override // es2.u
    public void e0(int[] iArr, String str) {
    }

    @Override // es2.u
    public String getName() {
        return "FTS5SOSHistoryStorage";
    }

    @Override // es2.u
    public int getPriority() {
        return 1024;
    }

    @Override // es2.u
    public int getType() {
        return 1024;
    }
}
