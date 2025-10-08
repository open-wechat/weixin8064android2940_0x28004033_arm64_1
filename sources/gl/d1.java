package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class d1 extends ht4.f0 {

    /* renamed from: i, reason: collision with root package name */
    public static final lt4.i0 f248842i;

    /* renamed from: m, reason: collision with root package name */
    public static final String[] f248843m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f248844n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f248845o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f248846p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f248847q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f248848r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f248849s;

    /* renamed from: t, reason: collision with root package name */
    public static final ht4.e0 f248850t;

    /* renamed from: u, reason: collision with root package name */
    public static final kt4.e f248851u;
    public String field_senderUserName;
    public String field_sessionId;
    public String field_talker;
    public int field_type;
    public long field_updateTime;

    /* renamed from: d, reason: collision with root package name */
    public boolean f248852d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f248853e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f248854f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f248855g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f248856h = true;

    static {
        lt4.i0 i0Var = new lt4.i0("BizFansSessionInfo");
        f248842i = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f248843m = new String[]{"CREATE INDEX IF NOT EXISTS BizFansSessionInfo_sessionId_index ON BizFansSessionInfo(sessionId)", "CREATE INDEX IF NOT EXISTS BizFansSessionInfo_talker_index ON BizFansSessionInfo(talker)", "CREATE INDEX IF NOT EXISTS BizFansSessionInfo_type_index ON BizFansSessionInfo(type)", "CREATE INDEX IF NOT EXISTS BizFansSessionInfo_senderUserName_index ON BizFansSessionInfo(senderUserName)"};
        f248844n = 607796817;
        f248845o = -881080743;
        f248846p = -295931082;
        f248847q = 3575610;
        f248848r = 1667659339;
        f248849s = 108705909;
        f248850t = initAutoDBInfo(d1.class);
        f248851u = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[5];
        String[] strArr = new String[6];
        e0Var.f264827c = strArr;
        strArr[0] = "sessionId";
        e0Var.f264828d.put("sessionId", "TEXT default ''  PRIMARY KEY ");
        e0Var.f264826b = "sessionId";
        e0Var.f264827c[1] = "talker";
        e0Var.f264828d.put("talker", "TEXT default '' ");
        e0Var.f264827c[2] = d4.COL_UPDATETIME;
        e0Var.f264828d.put(d4.COL_UPDATETIME, "LONG default '0' ");
        e0Var.f264827c[3] = "type";
        e0Var.f264828d.put("type", "INTEGER");
        e0Var.f264827c[4] = "senderUserName";
        e0Var.f264828d.put("senderUserName", "TEXT default '' ");
        e0Var.f264827c[5] = "rowid";
        e0Var.f264829e = " sessionId TEXT default ''  PRIMARY KEY ,  talker TEXT default '' ,  updateTime LONG default '0' ,  type INTEGER,  senderUserName TEXT default '' ";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        return e0Var;
    }

    @Override // ht4.f0
    public void convertFrom(Cursor cursor) {
        String[] columnNames = cursor.getColumnNames();
        if (columnNames == null) {
            return;
        }
        int length = columnNames.length;
        for (int i16 = 0; i16 < length; i16++) {
            int iHashCode = columnNames[i16].hashCode();
            if (f248844n == iHashCode) {
                try {
                    this.field_sessionId = cursor.getString(i16);
                    this.f248852d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizFansSessionInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248845o == iHashCode) {
                try {
                    this.field_talker = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizFansSessionInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248846p == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizFansSessionInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248847q == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizFansSessionInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248848r == iHashCode) {
                try {
                    this.field_senderUserName = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizFansSessionInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248849s == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.field_sessionId == null) {
            this.field_sessionId = "";
        }
        if (this.f248852d) {
            contentValues.put("sessionId", this.field_sessionId);
        }
        if (this.field_talker == null) {
            this.field_talker = "";
        }
        if (this.f248853e) {
            contentValues.put("talker", this.field_talker);
        }
        if (this.f248854f) {
            contentValues.put(d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
        }
        if (this.f248855g) {
            contentValues.put("type", Integer.valueOf(this.field_type));
        }
        if (this.field_senderUserName == null) {
            this.field_senderUserName = "";
        }
        if (this.f248856h) {
            contentValues.put("senderUserName", this.field_senderUserName);
        }
        long j16 = this.systemRowid;
        if (j16 > 0) {
            contentValues.put("rowid", Long.valueOf(j16));
        }
        return contentValues;
    }

    @Override // ht4.f0
    public void createMyTable(ht4.i0 i0Var) {
        if (i0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseBizFansSessionInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS BizFansSessionInfo ( ");
        ht4.e0 e0Var = f248850t;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f248843m) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizFansSessionInfo", "createTableSql %s", str2);
            i0Var.i("BizFansSessionInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "BizFansSessionInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizFansSessionInfo", "updateTableSql %s", str3);
            i0Var.i("BizFansSessionInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizFansSessionInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f248850t;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f248851u;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_sessionId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f248842i;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f248842i.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("sessionId")) {
            this.field_sessionId = contentValues.getAsString("sessionId");
            if (z16) {
                this.f248852d = true;
            }
        }
        if (contentValues.containsKey("talker")) {
            this.field_talker = contentValues.getAsString("talker");
            if (z16) {
                this.f248853e = true;
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f248854f = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.f248855g = true;
            }
        }
        if (contentValues.containsKey("senderUserName")) {
            this.field_senderUserName = contentValues.getAsString("senderUserName");
            if (z16) {
                this.f248856h = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
