package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class uc extends ht4.f0 {
    public static final int A;
    public static final ht4.e0 B;
    public static final kt4.e C;

    /* renamed from: p, reason: collision with root package name */
    public static final lt4.i0 f252974p;

    /* renamed from: q, reason: collision with root package name */
    public static final String[] f252975q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f252976r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f252977s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f252978t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f252979u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f252980v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f252981w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f252982x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f252983y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f252984z;
    public String field_AppId;
    public String field_AppName;
    public String field_BriefIntro;
    public String field_IconUrl;
    public String field_RecordId;
    public String field_UserName;
    public long field_createTime;
    public int field_debugType;
    public boolean field_isSync;

    /* renamed from: d, reason: collision with root package name */
    public boolean f252985d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f252986e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f252987f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f252988g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f252989h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f252990i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f252991m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f252992n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f252993o = true;

    static {
        lt4.i0 i0Var = new lt4.i0("WxagGameInfo");
        f252974p = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252975q = new String[0];
        f252976r = -734590612;
        f252977s = 63475452;
        f252978t = 870516780;
        f252979u = -202022634;
        f252980v = -991548906;
        f252981w = 769664562;
        f252982x = -1180109083;
        f252983y = -198232019;
        f252984z = 1369213417;
        A = 108705909;
        B = initAutoDBInfo(uc.class);
        C = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[9];
        String[] strArr = new String[10];
        e0Var.f264827c = strArr;
        strArr[0] = "RecordId";
        e0Var.f264828d.put("RecordId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "RecordId";
        e0Var.f264827c[1] = "AppId";
        e0Var.f264828d.put("AppId", "TEXT");
        e0Var.f264827c[2] = "AppName";
        e0Var.f264828d.put("AppName", "TEXT");
        e0Var.f264827c[3] = "UserName";
        e0Var.f264828d.put("UserName", "TEXT");
        e0Var.f264827c[4] = "IconUrl";
        e0Var.f264828d.put("IconUrl", "TEXT");
        e0Var.f264827c[5] = "BriefIntro";
        e0Var.f264828d.put("BriefIntro", "TEXT");
        e0Var.f264827c[6] = "isSync";
        e0Var.f264828d.put("isSync", "INTEGER default 'false' ");
        e0Var.f264827c[7] = "debugType";
        e0Var.f264828d.put("debugType", "INTEGER");
        e0Var.f264827c[8] = "createTime";
        e0Var.f264828d.put("createTime", "LONG");
        e0Var.f264827c[9] = "rowid";
        e0Var.f264829e = " RecordId TEXT PRIMARY KEY ,  AppId TEXT,  AppName TEXT,  UserName TEXT,  IconUrl TEXT,  BriefIntro TEXT,  isSync INTEGER default 'false' ,  debugType INTEGER,  createTime LONG";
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
            boolean z16 = true;
            if (f252976r == iHashCode) {
                try {
                    this.field_RecordId = cursor.getString(i16);
                    this.f252985d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxagGameInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252977s == iHashCode) {
                try {
                    this.field_AppId = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxagGameInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252978t == iHashCode) {
                try {
                    this.field_AppName = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxagGameInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252979u == iHashCode) {
                try {
                    this.field_UserName = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxagGameInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252980v == iHashCode) {
                try {
                    this.field_IconUrl = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxagGameInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252981w == iHashCode) {
                try {
                    this.field_BriefIntro = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxagGameInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252982x == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_isSync = z16;
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxagGameInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252983y == iHashCode) {
                try {
                    this.field_debugType = cursor.getInt(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxagGameInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252984z == iHashCode) {
                try {
                    this.field_createTime = cursor.getLong(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxagGameInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252985d) {
            contentValues.put("RecordId", this.field_RecordId);
        }
        if (this.f252986e) {
            contentValues.put("AppId", this.field_AppId);
        }
        if (this.f252987f) {
            contentValues.put("AppName", this.field_AppName);
        }
        if (this.f252988g) {
            contentValues.put("UserName", this.field_UserName);
        }
        if (this.f252989h) {
            contentValues.put("IconUrl", this.field_IconUrl);
        }
        if (this.f252990i) {
            contentValues.put("BriefIntro", this.field_BriefIntro);
        }
        if (this.f252991m) {
            if (this.field_isSync) {
                contentValues.put("isSync", (Integer) 1);
            } else {
                contentValues.put("isSync", (Integer) 0);
            }
        }
        if (this.f252992n) {
            contentValues.put("debugType", Integer.valueOf(this.field_debugType));
        }
        if (this.f252993o) {
            contentValues.put("createTime", Long.valueOf(this.field_createTime));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseWxagGameInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS WxagGameInfo ( ");
        ht4.e0 e0Var = B;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252975q) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxagGameInfo", "createTableSql %s", str2);
            i0Var.i("WxagGameInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "WxagGameInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxagGameInfo", "updateTableSql %s", str3);
            i0Var.i("WxagGameInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxagGameInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return B;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return C;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_RecordId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252974p;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252974p.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("RecordId")) {
            this.field_RecordId = contentValues.getAsString("RecordId");
            if (z16) {
                this.f252985d = true;
            }
        }
        if (contentValues.containsKey("AppId")) {
            this.field_AppId = contentValues.getAsString("AppId");
            if (z16) {
                this.f252986e = true;
            }
        }
        if (contentValues.containsKey("AppName")) {
            this.field_AppName = contentValues.getAsString("AppName");
            if (z16) {
                this.f252987f = true;
            }
        }
        if (contentValues.containsKey("UserName")) {
            this.field_UserName = contentValues.getAsString("UserName");
            if (z16) {
                this.f252988g = true;
            }
        }
        if (contentValues.containsKey("IconUrl")) {
            this.field_IconUrl = contentValues.getAsString("IconUrl");
            if (z16) {
                this.f252989h = true;
            }
        }
        if (contentValues.containsKey("BriefIntro")) {
            this.field_BriefIntro = contentValues.getAsString("BriefIntro");
            if (z16) {
                this.f252990i = true;
            }
        }
        if (contentValues.containsKey("isSync")) {
            this.field_isSync = contentValues.getAsInteger("isSync").intValue() != 0;
            if (z16) {
                this.f252991m = true;
            }
        }
        if (contentValues.containsKey("debugType")) {
            this.field_debugType = contentValues.getAsInteger("debugType").intValue();
            if (z16) {
                this.f252992n = true;
            }
        }
        if (contentValues.containsKey("createTime")) {
            this.field_createTime = contentValues.getAsLong("createTime").longValue();
            if (z16) {
                this.f252993o = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
