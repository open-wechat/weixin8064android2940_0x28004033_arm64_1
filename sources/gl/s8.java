package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class s8 extends ht4.f0 {

    /* renamed from: n, reason: collision with root package name */
    public static final lt4.i0 f252454n;

    /* renamed from: o, reason: collision with root package name */
    public static final String[] f252455o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f252456p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f252457q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f252458r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f252459s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f252460t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f252461u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f252462v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f252463w;

    /* renamed from: x, reason: collision with root package name */
    public static final ht4.e0 f252464x;

    /* renamed from: y, reason: collision with root package name */
    public static final kt4.e f252465y;
    public int field_appVersion;
    public String field_appid;
    public String field_iconUrl;
    public String field_nickname;
    public String field_token;
    public String field_username;
    public int field_versionType;

    /* renamed from: d, reason: collision with root package name */
    public boolean f252466d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f252467e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f252468f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f252469g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f252470h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f252471i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f252472m = true;

    static {
        lt4.i0 i0Var = new lt4.i0("OuterWidgetAppInfo");
        f252454n = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252455o = new String[0];
        f252456p = 110541305;
        f252457q = -265713450;
        f252458r = 689108018;
        f252459s = 1484112759;
        f252460t = 93029116;
        f252461u = 70690926;
        f252462v = 1638765110;
        f252463w = 108705909;
        f252464x = initAutoDBInfo(s8.class);
        f252465y = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[7];
        String[] strArr = new String[8];
        e0Var.f264827c = strArr;
        strArr[0] = "token";
        e0Var.f264828d.put("token", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "token";
        e0Var.f264827c[1] = d4.COL_USERNAME;
        e0Var.f264828d.put(d4.COL_USERNAME, "TEXT");
        e0Var.f264827c[2] = "versionType";
        e0Var.f264828d.put("versionType", "INTEGER");
        e0Var.f264827c[3] = "appVersion";
        e0Var.f264828d.put("appVersion", "INTEGER");
        e0Var.f264827c[4] = "appid";
        e0Var.f264828d.put("appid", "TEXT");
        e0Var.f264827c[5] = "nickname";
        e0Var.f264828d.put("nickname", "TEXT");
        e0Var.f264827c[6] = "iconUrl";
        e0Var.f264828d.put("iconUrl", "TEXT");
        e0Var.f264827c[7] = "rowid";
        e0Var.f264829e = " token TEXT PRIMARY KEY ,  username TEXT,  versionType INTEGER,  appVersion INTEGER,  appid TEXT,  nickname TEXT,  iconUrl TEXT";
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
            if (f252456p == iHashCode) {
                try {
                    this.field_token = cursor.getString(i16);
                    this.f252466d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOuterWidgetAppInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252457q == iHashCode) {
                try {
                    this.field_username = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOuterWidgetAppInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252458r == iHashCode) {
                try {
                    this.field_versionType = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOuterWidgetAppInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252459s == iHashCode) {
                try {
                    this.field_appVersion = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOuterWidgetAppInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252460t == iHashCode) {
                try {
                    this.field_appid = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOuterWidgetAppInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252461u == iHashCode) {
                try {
                    this.field_nickname = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOuterWidgetAppInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252462v == iHashCode) {
                try {
                    this.field_iconUrl = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOuterWidgetAppInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252463w == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252466d) {
            contentValues.put("token", this.field_token);
        }
        if (this.f252467e) {
            contentValues.put(d4.COL_USERNAME, this.field_username);
        }
        if (this.f252468f) {
            contentValues.put("versionType", Integer.valueOf(this.field_versionType));
        }
        if (this.f252469g) {
            contentValues.put("appVersion", Integer.valueOf(this.field_appVersion));
        }
        if (this.f252470h) {
            contentValues.put("appid", this.field_appid);
        }
        if (this.f252471i) {
            contentValues.put("nickname", this.field_nickname);
        }
        if (this.f252472m) {
            contentValues.put("iconUrl", this.field_iconUrl);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseOuterWidgetAppInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS OuterWidgetAppInfo ( ");
        ht4.e0 e0Var = f252464x;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252455o) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseOuterWidgetAppInfo", "createTableSql %s", str2);
            i0Var.i("OuterWidgetAppInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "OuterWidgetAppInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseOuterWidgetAppInfo", "updateTableSql %s", str3);
            i0Var.i("OuterWidgetAppInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseOuterWidgetAppInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f252464x;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f252465y;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_token;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252454n;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252454n.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("token")) {
            this.field_token = contentValues.getAsString("token");
            if (z16) {
                this.f252466d = true;
            }
        }
        if (contentValues.containsKey(d4.COL_USERNAME)) {
            this.field_username = contentValues.getAsString(d4.COL_USERNAME);
            if (z16) {
                this.f252467e = true;
            }
        }
        if (contentValues.containsKey("versionType")) {
            this.field_versionType = contentValues.getAsInteger("versionType").intValue();
            if (z16) {
                this.f252468f = true;
            }
        }
        if (contentValues.containsKey("appVersion")) {
            this.field_appVersion = contentValues.getAsInteger("appVersion").intValue();
            if (z16) {
                this.f252469g = true;
            }
        }
        if (contentValues.containsKey("appid")) {
            this.field_appid = contentValues.getAsString("appid");
            if (z16) {
                this.f252470h = true;
            }
        }
        if (contentValues.containsKey("nickname")) {
            this.field_nickname = contentValues.getAsString("nickname");
            if (z16) {
                this.f252471i = true;
            }
        }
        if (contentValues.containsKey("iconUrl")) {
            this.field_iconUrl = contentValues.getAsString("iconUrl");
            if (z16) {
                this.f252472m = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
