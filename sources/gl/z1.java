package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class z1 extends ht4.f0 {

    /* renamed from: n, reason: collision with root package name */
    public static final lt4.i0 f253922n;

    /* renamed from: o, reason: collision with root package name */
    public static final String[] f253923o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f253924p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f253925q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f253926r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f253927s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f253928t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f253929u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f253930v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f253931w;

    /* renamed from: x, reason: collision with root package name */
    public static final ht4.e0 f253932x;

    /* renamed from: y, reason: collision with root package name */
    public static final kt4.e f253933y;
    public long field_createTime;
    public long field_deleteTime;
    public long field_flags;
    public String field_id;
    public long field_modifyTime;
    public long field_saveTime;
    public long field_size;

    /* renamed from: d, reason: collision with root package name */
    public boolean f253934d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f253935e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f253936f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f253937g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f253938h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f253939i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f253940m = true;

    static {
        lt4.i0 i0Var = new lt4.i0("CleanDeleteItem");
        f253922n = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253923o = new String[0];
        f253924p = 1369213417;
        f253925q = 1211388583;
        f253926r = 1764589336;
        f253927s = 3355;
        f253928t = -2072608278;
        f253929u = 3530753;
        f253930v = 97513095;
        f253931w = 108705909;
        f253932x = initAutoDBInfo(z1.class);
        f253933y = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[7];
        String[] strArr = new String[8];
        e0Var.f264827c = strArr;
        strArr[0] = "createTime";
        e0Var.f264828d.put("createTime", "LONG default '0' ");
        e0Var.f264827c[1] = "modifyTime";
        e0Var.f264828d.put("modifyTime", "LONG default '0' ");
        e0Var.f264827c[2] = "deleteTime";
        e0Var.f264828d.put("deleteTime", "LONG default '0' ");
        e0Var.f264827c[3] = d4.COL_ID;
        e0Var.f264828d.put(d4.COL_ID, "TEXT default '' ");
        e0Var.f264827c[4] = "saveTime";
        e0Var.f264828d.put("saveTime", "LONG default '0' ");
        e0Var.f264827c[5] = "size";
        e0Var.f264828d.put("size", "LONG default '0' ");
        e0Var.f264827c[6] = "flags";
        e0Var.f264828d.put("flags", "LONG default '0' ");
        e0Var.f264827c[7] = "rowid";
        e0Var.f264829e = " createTime LONG default '0' ,  modifyTime LONG default '0' ,  deleteTime LONG default '0' ,  id TEXT default '' ,  saveTime LONG default '0' ,  size LONG default '0' ,  flags LONG default '0' ";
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
            if (f253924p == iHashCode) {
                try {
                    this.field_createTime = cursor.getLong(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCleanDeleteItem", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253925q == iHashCode) {
                try {
                    this.field_modifyTime = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCleanDeleteItem", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253926r == iHashCode) {
                try {
                    this.field_deleteTime = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCleanDeleteItem", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253927s == iHashCode) {
                try {
                    this.field_id = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCleanDeleteItem", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253928t == iHashCode) {
                try {
                    this.field_saveTime = cursor.getLong(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCleanDeleteItem", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253929u == iHashCode) {
                try {
                    this.field_size = cursor.getLong(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCleanDeleteItem", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253930v == iHashCode) {
                try {
                    this.field_flags = cursor.getLong(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCleanDeleteItem", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253931w == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f253934d) {
            contentValues.put("createTime", Long.valueOf(this.field_createTime));
        }
        if (this.f253935e) {
            contentValues.put("modifyTime", Long.valueOf(this.field_modifyTime));
        }
        if (this.f253936f) {
            contentValues.put("deleteTime", Long.valueOf(this.field_deleteTime));
        }
        if (this.field_id == null) {
            this.field_id = "";
        }
        if (this.f253937g) {
            contentValues.put(d4.COL_ID, this.field_id);
        }
        if (this.f253938h) {
            contentValues.put("saveTime", Long.valueOf(this.field_saveTime));
        }
        if (this.f253939i) {
            contentValues.put("size", Long.valueOf(this.field_size));
        }
        if (this.f253940m) {
            contentValues.put("flags", Long.valueOf(this.field_flags));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseCleanDeleteItem", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS CleanDeleteItem ( ");
        ht4.e0 e0Var = f253932x;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f253923o) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseCleanDeleteItem", "createTableSql %s", str2);
            i0Var.i("CleanDeleteItem", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "CleanDeleteItem", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseCleanDeleteItem", "updateTableSql %s", str3);
            i0Var.i("CleanDeleteItem", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseCleanDeleteItem", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f253932x;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f253933y;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253922n;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253922n.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("createTime")) {
            this.field_createTime = contentValues.getAsLong("createTime").longValue();
            if (z16) {
                this.f253934d = true;
            }
        }
        if (contentValues.containsKey("modifyTime")) {
            this.field_modifyTime = contentValues.getAsLong("modifyTime").longValue();
            if (z16) {
                this.f253935e = true;
            }
        }
        if (contentValues.containsKey("deleteTime")) {
            this.field_deleteTime = contentValues.getAsLong("deleteTime").longValue();
            if (z16) {
                this.f253936f = true;
            }
        }
        if (contentValues.containsKey(d4.COL_ID)) {
            this.field_id = contentValues.getAsString(d4.COL_ID);
            if (z16) {
                this.f253937g = true;
            }
        }
        if (contentValues.containsKey("saveTime")) {
            this.field_saveTime = contentValues.getAsLong("saveTime").longValue();
            if (z16) {
                this.f253938h = true;
            }
        }
        if (contentValues.containsKey("size")) {
            this.field_size = contentValues.getAsLong("size").longValue();
            if (z16) {
                this.f253939i = true;
            }
        }
        if (contentValues.containsKey("flags")) {
            this.field_flags = contentValues.getAsLong("flags").longValue();
            if (z16) {
                this.f253940m = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
