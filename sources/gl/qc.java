package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class qc extends ht4.f0 {

    /* renamed from: h, reason: collision with root package name */
    public static final lt4.i0 f252105h;

    /* renamed from: i, reason: collision with root package name */
    public static final String[] f252106i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f252107m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f252108n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f252109o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f252110p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f252111q;

    /* renamed from: r, reason: collision with root package name */
    public static final ht4.e0 f252112r;

    /* renamed from: s, reason: collision with root package name */
    public static final kt4.e f252113s;
    public String field_appid;
    public String field_token;
    public int field_uin;
    public String field_username;

    /* renamed from: d, reason: collision with root package name */
    public boolean f252114d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f252115e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f252116f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f252117g = true;

    static {
        lt4.i0 i0Var = new lt4.i0("WxaTokenInfo");
        f252105h = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252106i = new String[0];
        f252107m = 110541305;
        f252108n = -265713450;
        f252109o = 115802;
        f252110p = 93029116;
        f252111q = 108705909;
        f252112r = initAutoDBInfo(qc.class);
        f252113s = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[4];
        String[] strArr = new String[5];
        e0Var.f264827c = strArr;
        strArr[0] = "token";
        e0Var.f264828d.put("token", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "token";
        e0Var.f264827c[1] = d4.COL_USERNAME;
        e0Var.f264828d.put(d4.COL_USERNAME, "TEXT");
        e0Var.f264827c[2] = "uin";
        e0Var.f264828d.put("uin", "INTEGER");
        e0Var.f264827c[3] = "appid";
        e0Var.f264828d.put("appid", "TEXT");
        e0Var.f264827c[4] = "rowid";
        e0Var.f264829e = " token TEXT PRIMARY KEY ,  username TEXT,  uin INTEGER,  appid TEXT";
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
            if (f252107m == iHashCode) {
                try {
                    this.field_token = cursor.getString(i16);
                    this.f252114d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaTokenInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252108n == iHashCode) {
                try {
                    this.field_username = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaTokenInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252109o == iHashCode) {
                try {
                    this.field_uin = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaTokenInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252110p == iHashCode) {
                try {
                    this.field_appid = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaTokenInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252111q == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252114d) {
            contentValues.put("token", this.field_token);
        }
        if (this.f252115e) {
            contentValues.put(d4.COL_USERNAME, this.field_username);
        }
        if (this.f252116f) {
            contentValues.put("uin", Integer.valueOf(this.field_uin));
        }
        if (this.f252117g) {
            contentValues.put("appid", this.field_appid);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseWxaTokenInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS WxaTokenInfo ( ");
        ht4.e0 e0Var = f252112r;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252106i) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxaTokenInfo", "createTableSql %s", str2);
            i0Var.i("WxaTokenInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "WxaTokenInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxaTokenInfo", "updateTableSql %s", str3);
            i0Var.i("WxaTokenInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxaTokenInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f252112r;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f252113s;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_token;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252105h;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252105h.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("token")) {
            this.field_token = contentValues.getAsString("token");
            if (z16) {
                this.f252114d = true;
            }
        }
        if (contentValues.containsKey(d4.COL_USERNAME)) {
            this.field_username = contentValues.getAsString(d4.COL_USERNAME);
            if (z16) {
                this.f252115e = true;
            }
        }
        if (contentValues.containsKey("uin")) {
            this.field_uin = contentValues.getAsInteger("uin").intValue();
            if (z16) {
                this.f252116f = true;
            }
        }
        if (contentValues.containsKey("appid")) {
            this.field_appid = contentValues.getAsString("appid");
            if (z16) {
                this.f252117g = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
