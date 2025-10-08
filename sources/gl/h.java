package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class h extends ht4.f0 {
    public static final kt4.e A;

    /* renamed from: o, reason: collision with root package name */
    public static final lt4.i0 f249761o;

    /* renamed from: p, reason: collision with root package name */
    public static final String[] f249762p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f249763q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f249764r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f249765s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f249766t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f249767u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f249768v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f249769w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f249770x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f249771y;

    /* renamed from: z, reason: collision with root package name */
    public static final ht4.e0 f249772z;
    public String field_aid;
    public String field_ext;
    public int field_isAsync;
    public int field_isSelected;
    public String field_sessionKey;
    public String field_snsid;
    public long field_storeTime;
    public String field_traceid;

    /* renamed from: d, reason: collision with root package name */
    public boolean f249773d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f249774e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f249775f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f249776g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f249777h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f249778i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f249779m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f249780n = true;

    static {
        lt4.i0 i0Var = new lt4.i0("AdPullRecordsInfo");
        f249761o = i0Var;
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
        f249762p = new String[0];
        f249763q = -1067400928;
        f249764r = 96572;
        f249765s = 109595795;
        f249766t = 1691969358;
        f249767u = 2054532978;
        f249768v = 398301669;
        f249769w = 1661834217;
        f249770x = 100897;
        f249771y = 108705909;
        f249772z = initAutoDBInfo(h.class);
        A = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[8];
        String[] strArr = new String[9];
        e0Var.f264827c = strArr;
        strArr[0] = "traceid";
        e0Var.f264828d.put("traceid", "TEXT");
        e0Var.f264827c[1] = "aid";
        e0Var.f264828d.put("aid", "TEXT");
        e0Var.f264827c[2] = "snsid";
        e0Var.f264828d.put("snsid", "TEXT");
        e0Var.f264827c[3] = "storeTime";
        e0Var.f264828d.put("storeTime", "LONG");
        e0Var.f264827c[4] = "isAsync";
        e0Var.f264828d.put("isAsync", "INTEGER default '0' ");
        e0Var.f264827c[5] = "isSelected";
        e0Var.f264828d.put("isSelected", "INTEGER default '1' ");
        e0Var.f264827c[6] = "sessionKey";
        e0Var.f264828d.put("sessionKey", "TEXT");
        e0Var.f264827c[7] = "ext";
        e0Var.f264828d.put("ext", "TEXT");
        e0Var.f264827c[8] = "rowid";
        e0Var.f264829e = " traceid TEXT,  aid TEXT,  snsid TEXT,  storeTime LONG,  isAsync INTEGER default '0' ,  isSelected INTEGER default '1' ,  sessionKey TEXT,  ext TEXT";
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
            if (f249763q == iHashCode) {
                try {
                    this.field_traceid = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAdPullRecordsInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249764r == iHashCode) {
                try {
                    this.field_aid = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAdPullRecordsInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249765s == iHashCode) {
                try {
                    this.field_snsid = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAdPullRecordsInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249766t == iHashCode) {
                try {
                    this.field_storeTime = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAdPullRecordsInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249767u == iHashCode) {
                try {
                    this.field_isAsync = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAdPullRecordsInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249768v == iHashCode) {
                try {
                    this.field_isSelected = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAdPullRecordsInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249769w == iHashCode) {
                try {
                    this.field_sessionKey = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAdPullRecordsInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249770x == iHashCode) {
                try {
                    this.field_ext = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAdPullRecordsInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249771y == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249773d) {
            contentValues.put("traceid", this.field_traceid);
        }
        if (this.f249774e) {
            contentValues.put("aid", this.field_aid);
        }
        if (this.f249775f) {
            contentValues.put("snsid", this.field_snsid);
        }
        if (this.f249776g) {
            contentValues.put("storeTime", Long.valueOf(this.field_storeTime));
        }
        if (this.f249777h) {
            contentValues.put("isAsync", Integer.valueOf(this.field_isAsync));
        }
        if (this.f249778i) {
            contentValues.put("isSelected", Integer.valueOf(this.field_isSelected));
        }
        if (this.f249779m) {
            contentValues.put("sessionKey", this.field_sessionKey);
        }
        if (this.f249780n) {
            contentValues.put("ext", this.field_ext);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseAdPullRecordsInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS AdPullRecordsInfo ( ");
        ht4.e0 e0Var = f249772z;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249762p) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAdPullRecordsInfo", "createTableSql %s", str2);
            i0Var.i("AdPullRecordsInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "AdPullRecordsInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAdPullRecordsInfo", "updateTableSql %s", str3);
            i0Var.i("AdPullRecordsInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAdPullRecordsInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f249772z;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return A;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249761o;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249761o.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("traceid")) {
            this.field_traceid = contentValues.getAsString("traceid");
            if (z16) {
                this.f249773d = true;
            }
        }
        if (contentValues.containsKey("aid")) {
            this.field_aid = contentValues.getAsString("aid");
            if (z16) {
                this.f249774e = true;
            }
        }
        if (contentValues.containsKey("snsid")) {
            this.field_snsid = contentValues.getAsString("snsid");
            if (z16) {
                this.f249775f = true;
            }
        }
        if (contentValues.containsKey("storeTime")) {
            this.field_storeTime = contentValues.getAsLong("storeTime").longValue();
            if (z16) {
                this.f249776g = true;
            }
        }
        if (contentValues.containsKey("isAsync")) {
            this.field_isAsync = contentValues.getAsInteger("isAsync").intValue();
            if (z16) {
                this.f249777h = true;
            }
        }
        if (contentValues.containsKey("isSelected")) {
            this.field_isSelected = contentValues.getAsInteger("isSelected").intValue();
            if (z16) {
                this.f249778i = true;
            }
        }
        if (contentValues.containsKey("sessionKey")) {
            this.field_sessionKey = contentValues.getAsString("sessionKey");
            if (z16) {
                this.f249779m = true;
            }
        }
        if (contentValues.containsKey("ext")) {
            this.field_ext = contentValues.getAsString("ext");
            if (z16) {
                this.f249780n = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
