package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class t9 extends ht4.f0 {
    public static final ht4.e0 A;
    public static final kt4.e B;

    /* renamed from: o, reason: collision with root package name */
    public static final lt4.i0 f252673o;

    /* renamed from: p, reason: collision with root package name */
    public static final lt4.a f252674p;

    /* renamed from: q, reason: collision with root package name */
    public static final String[] f252675q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f252676r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f252677s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f252678t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f252679u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f252680v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f252681w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f252682x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f252683y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f252684z;
    public long field_createTime;
    public byte[] field_data;
    public long field_expireTime;
    public String field_id;
    public String field_indexData;
    public String field_originId;
    public int field_type;
    public long field_updateTime;

    /* renamed from: d, reason: collision with root package name */
    public boolean f252685d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f252686e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f252687f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f252688g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f252689h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f252690i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f252691m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f252692n = true;

    static {
        lt4.i0 i0Var = new lt4.i0("SecReportDataInfo");
        f252673o = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252674p = new lt4.a("expireTime", "long", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252675q = new String[0];
        f252676r = 3355;
        f252677s = 1379043041;
        f252678t = 1369213417;
        f252679u = -295931082;
        f252680v = -834724724;
        f252681w = 3575610;
        f252682x = 3076010;
        f252683y = -808004708;
        f252684z = 108705909;
        A = initAutoDBInfo(t9.class);
        B = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[8];
        String[] strArr = new String[9];
        e0Var.f264827c = strArr;
        strArr[0] = d4.COL_ID;
        e0Var.f264828d.put(d4.COL_ID, "TEXT PRIMARY KEY ");
        e0Var.f264826b = d4.COL_ID;
        e0Var.f264827c[1] = "originId";
        e0Var.f264828d.put("originId", "TEXT default '' ");
        e0Var.f264827c[2] = "createTime";
        e0Var.f264828d.put("createTime", "LONG default '0' ");
        e0Var.f264827c[3] = d4.COL_UPDATETIME;
        e0Var.f264828d.put(d4.COL_UPDATETIME, "LONG default '0' ");
        e0Var.f264827c[4] = "expireTime";
        e0Var.f264828d.put("expireTime", "LONG default '0' ");
        e0Var.f264827c[5] = "type";
        e0Var.f264828d.put("type", "INTEGER default '0' ");
        e0Var.f264827c[6] = "data";
        e0Var.f264828d.put("data", "BLOB");
        e0Var.f264827c[7] = "indexData";
        e0Var.f264828d.put("indexData", "TEXT default '' ");
        e0Var.f264827c[8] = "rowid";
        e0Var.f264829e = " id TEXT PRIMARY KEY ,  originId TEXT default '' ,  createTime LONG default '0' ,  updateTime LONG default '0' ,  expireTime LONG default '0' ,  type INTEGER default '0' ,  data BLOB,  indexData TEXT default '' ";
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
            if (f252676r == iHashCode) {
                try {
                    this.field_id = cursor.getString(i16);
                    this.f252685d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSecReportDataInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252677s == iHashCode) {
                try {
                    this.field_originId = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSecReportDataInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252678t == iHashCode) {
                try {
                    this.field_createTime = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSecReportDataInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252679u == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSecReportDataInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252680v == iHashCode) {
                try {
                    this.field_expireTime = cursor.getLong(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSecReportDataInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252681w == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSecReportDataInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252682x == iHashCode) {
                try {
                    this.field_data = cursor.getBlob(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSecReportDataInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252683y == iHashCode) {
                try {
                    this.field_indexData = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSecReportDataInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252684z == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252685d) {
            contentValues.put(d4.COL_ID, this.field_id);
        }
        if (this.field_originId == null) {
            this.field_originId = "";
        }
        if (this.f252686e) {
            contentValues.put("originId", this.field_originId);
        }
        if (this.f252687f) {
            contentValues.put("createTime", Long.valueOf(this.field_createTime));
        }
        if (this.f252688g) {
            contentValues.put(d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
        }
        if (this.f252689h) {
            contentValues.put("expireTime", Long.valueOf(this.field_expireTime));
        }
        if (this.f252690i) {
            contentValues.put("type", Integer.valueOf(this.field_type));
        }
        if (this.f252691m) {
            contentValues.put("data", this.field_data);
        }
        if (this.field_indexData == null) {
            this.field_indexData = "";
        }
        if (this.f252692n) {
            contentValues.put("indexData", this.field_indexData);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseSecReportDataInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS SecReportDataInfo ( ");
        ht4.e0 e0Var = A;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252675q) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSecReportDataInfo", "createTableSql %s", str2);
            i0Var.i("SecReportDataInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "SecReportDataInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSecReportDataInfo", "updateTableSql %s", str3);
            i0Var.i("SecReportDataInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSecReportDataInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return A;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return B;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_id;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252673o;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252673o.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(d4.COL_ID)) {
            this.field_id = contentValues.getAsString(d4.COL_ID);
            if (z16) {
                this.f252685d = true;
            }
        }
        if (contentValues.containsKey("originId")) {
            this.field_originId = contentValues.getAsString("originId");
            if (z16) {
                this.f252686e = true;
            }
        }
        if (contentValues.containsKey("createTime")) {
            this.field_createTime = contentValues.getAsLong("createTime").longValue();
            if (z16) {
                this.f252687f = true;
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f252688g = true;
            }
        }
        if (contentValues.containsKey("expireTime")) {
            this.field_expireTime = contentValues.getAsLong("expireTime").longValue();
            if (z16) {
                this.f252689h = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.f252690i = true;
            }
        }
        if (contentValues.containsKey("data")) {
            this.field_data = contentValues.getAsByteArray("data");
            if (z16) {
                this.f252691m = true;
            }
        }
        if (contentValues.containsKey("indexData")) {
            this.field_indexData = contentValues.getAsString("indexData");
            if (z16) {
                this.f252692n = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
