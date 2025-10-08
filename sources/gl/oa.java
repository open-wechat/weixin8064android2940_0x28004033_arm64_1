package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class oa extends ht4.f0 {

    /* renamed from: i */
    public static final lt4.i0 f251553i;

    /* renamed from: m */
    public static final String[] f251554m;

    /* renamed from: n */
    public static final int f251555n;

    /* renamed from: o */
    public static final int f251556o;

    /* renamed from: p */
    public static final int f251557p;

    /* renamed from: q */
    public static final int f251558q;

    /* renamed from: r */
    public static final int f251559r;

    /* renamed from: s */
    public static final int f251560s;

    /* renamed from: t */
    public static final ht4.e0 f251561t;

    /* renamed from: u */
    public static final kt4.e f251562u;
    public int field_errorcount;
    public int field_logsize;
    public long field_logtime;
    public int field_offset;
    public byte[] field_value;

    /* renamed from: d */
    public boolean f251563d = true;

    /* renamed from: e */
    public boolean f251564e = true;

    /* renamed from: f */
    public boolean f251565f = true;

    /* renamed from: g */
    public boolean f251566g = true;

    /* renamed from: h */
    public boolean f251567h = true;

    static {
        lt4.i0 i0Var = new lt4.i0("SnsReportKv");
        f251553i = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f251554m = new String[]{"CREATE INDEX IF NOT EXISTS snsreport_kv_logtime ON SnsReportKv(logtime)"};
        f251555n = 342668305;
        f251556o = -1019779949;
        f251557p = 342638917;
        f251558q = 1639744519;
        f251559r = 111972721;
        f251560s = 108705909;
        f251561t = initAutoDBInfo(oa.class);
        f251562u = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[5];
        String[] strArr = new String[6];
        e0Var.f264827c = strArr;
        strArr[0] = "logtime";
        e0Var.f264828d.put("logtime", "LONG");
        e0Var.f264827c[1] = "offset";
        e0Var.f264828d.put("offset", "INTEGER default '0' ");
        e0Var.f264827c[2] = "logsize";
        e0Var.f264828d.put("logsize", "INTEGER");
        e0Var.f264827c[3] = "errorcount";
        e0Var.f264828d.put("errorcount", "INTEGER");
        e0Var.f264827c[4] = "value";
        e0Var.f264828d.put("value", "BLOB");
        e0Var.f264827c[5] = "rowid";
        e0Var.f264829e = " logtime LONG,  offset INTEGER default '0' ,  logsize INTEGER,  errorcount INTEGER,  value BLOB";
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
            if (f251555n == iHashCode) {
                try {
                    this.field_logtime = cursor.getLong(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsReportKv", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251556o == iHashCode) {
                try {
                    this.field_offset = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsReportKv", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251557p == iHashCode) {
                try {
                    this.field_logsize = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsReportKv", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251558q == iHashCode) {
                try {
                    this.field_errorcount = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsReportKv", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251559r == iHashCode) {
                try {
                    this.field_value = cursor.getBlob(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsReportKv", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251560s == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251563d) {
            contentValues.put("logtime", Long.valueOf(this.field_logtime));
        }
        if (this.f251564e) {
            contentValues.put("offset", Integer.valueOf(this.field_offset));
        }
        if (this.f251565f) {
            contentValues.put("logsize", Integer.valueOf(this.field_logsize));
        }
        if (this.f251566g) {
            contentValues.put("errorcount", Integer.valueOf(this.field_errorcount));
        }
        if (this.f251567h) {
            contentValues.put("value", this.field_value);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseSnsReportKv", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS SnsReportKv ( ");
        ht4.e0 e0Var = f251561t;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f251554m) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSnsReportKv", "createTableSql %s", str2);
            i0Var.i("SnsReportKv", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "SnsReportKv", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSnsReportKv", "updateTableSql %s", str3);
            i0Var.i("SnsReportKv", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSnsReportKv", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f251561t;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f251562u;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f251553i;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f251553i.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("logtime")) {
            this.field_logtime = contentValues.getAsLong("logtime").longValue();
            if (z16) {
                this.f251563d = true;
            }
        }
        if (contentValues.containsKey("offset")) {
            this.field_offset = contentValues.getAsInteger("offset").intValue();
            if (z16) {
                this.f251564e = true;
            }
        }
        if (contentValues.containsKey("logsize")) {
            this.field_logsize = contentValues.getAsInteger("logsize").intValue();
            if (z16) {
                this.f251565f = true;
            }
        }
        if (contentValues.containsKey("errorcount")) {
            this.field_errorcount = contentValues.getAsInteger("errorcount").intValue();
            if (z16) {
                this.f251566g = true;
            }
        }
        if (contentValues.containsKey("value")) {
            this.field_value = contentValues.getAsByteArray("value");
            if (z16) {
                this.f251567h = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
