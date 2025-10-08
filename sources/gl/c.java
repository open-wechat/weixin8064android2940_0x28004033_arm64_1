package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class c extends ht4.f0 {
    public static final kt4.e A;

    /* renamed from: o */
    public static final lt4.i0 f248602o;

    /* renamed from: p */
    public static final String[] f248603p;

    /* renamed from: q */
    public static final int f248604q;

    /* renamed from: r */
    public static final int f248605r;

    /* renamed from: s */
    public static final int f248606s;

    /* renamed from: t */
    public static final int f248607t;

    /* renamed from: u */
    public static final int f248608u;

    /* renamed from: v */
    public static final int f248609v;

    /* renamed from: w */
    public static final int f248610w;

    /* renamed from: x */
    public static final int f248611x;

    /* renamed from: y */
    public static final int f248612y;

    /* renamed from: z */
    public static final ht4.e0 f248613z;
    public String field_abtestkey;
    public long field_endTime;
    public String field_expId;
    public boolean field_noReport;
    public int field_prioritylevel;
    public long field_sequence;
    public long field_startTime;
    public String field_value;

    /* renamed from: d */
    public boolean f248614d = true;

    /* renamed from: e */
    public boolean f248615e = true;

    /* renamed from: f */
    public boolean f248616f = true;

    /* renamed from: g */
    public boolean f248617g = true;

    /* renamed from: h */
    public boolean f248618h = true;

    /* renamed from: i */
    public boolean f248619i = true;

    /* renamed from: m */
    public boolean f248620m = true;

    /* renamed from: n */
    public boolean f248621n = true;

    static {
        lt4.i0 i0Var = new lt4.i0("ABTestInfo");
        f248602o = i0Var;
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
        f248603p = new String[0];
        f248604q = -1655147188;
        f248605r = 111972721;
        f248606s = 96960536;
        f248607t = 1349547969;
        f248608u = 852985952;
        f248609v = -2129294769;
        f248610w = -1607243192;
        f248611x = 608582229;
        f248612y = 108705909;
        f248613z = initAutoDBInfo(c.class);
        A = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[8];
        String[] strArr = new String[9];
        e0Var.f264827c = strArr;
        strArr[0] = "abtestkey";
        e0Var.f264828d.put("abtestkey", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "abtestkey";
        e0Var.f264827c[1] = "value";
        e0Var.f264828d.put("value", "TEXT");
        e0Var.f264827c[2] = "expId";
        e0Var.f264828d.put("expId", "TEXT");
        e0Var.f264827c[3] = "sequence";
        e0Var.f264828d.put("sequence", "LONG");
        e0Var.f264827c[4] = "prioritylevel";
        e0Var.f264828d.put("prioritylevel", "INTEGER");
        e0Var.f264827c[5] = "startTime";
        e0Var.f264828d.put("startTime", "LONG");
        e0Var.f264827c[6] = "endTime";
        e0Var.f264828d.put("endTime", "LONG");
        e0Var.f264827c[7] = "noReport";
        e0Var.f264828d.put("noReport", "INTEGER");
        e0Var.f264827c[8] = "rowid";
        e0Var.f264829e = " abtestkey TEXT PRIMARY KEY ,  value TEXT,  expId TEXT,  sequence LONG,  prioritylevel INTEGER,  startTime LONG,  endTime LONG,  noReport INTEGER";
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
            if (f248604q == iHashCode) {
                try {
                    this.field_abtestkey = cursor.getString(i16);
                    this.f248614d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseABTestInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248605r == iHashCode) {
                try {
                    this.field_value = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseABTestInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248606s == iHashCode) {
                try {
                    this.field_expId = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseABTestInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248607t == iHashCode) {
                try {
                    this.field_sequence = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseABTestInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248608u == iHashCode) {
                try {
                    this.field_prioritylevel = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseABTestInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248609v == iHashCode) {
                try {
                    this.field_startTime = cursor.getLong(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseABTestInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248610w == iHashCode) {
                try {
                    this.field_endTime = cursor.getLong(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseABTestInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248611x == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_noReport = z16;
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseABTestInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248612y == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f248614d) {
            contentValues.put("abtestkey", this.field_abtestkey);
        }
        if (this.f248615e) {
            contentValues.put("value", this.field_value);
        }
        if (this.f248616f) {
            contentValues.put("expId", this.field_expId);
        }
        if (this.f248617g) {
            contentValues.put("sequence", Long.valueOf(this.field_sequence));
        }
        if (this.f248618h) {
            contentValues.put("prioritylevel", Integer.valueOf(this.field_prioritylevel));
        }
        if (this.f248619i) {
            contentValues.put("startTime", Long.valueOf(this.field_startTime));
        }
        if (this.f248620m) {
            contentValues.put("endTime", Long.valueOf(this.field_endTime));
        }
        if (this.f248621n) {
            if (this.field_noReport) {
                contentValues.put("noReport", (Integer) 1);
            } else {
                contentValues.put("noReport", (Integer) 0);
            }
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseABTestInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS ABTestInfo ( ");
        ht4.e0 e0Var = f248613z;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f248603p) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseABTestInfo", "createTableSql %s", str2);
            i0Var.i("ABTestInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "ABTestInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseABTestInfo", "updateTableSql %s", str3);
            i0Var.i("ABTestInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseABTestInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f248613z;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return A;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_abtestkey;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f248602o;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f248602o.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("abtestkey")) {
            this.field_abtestkey = contentValues.getAsString("abtestkey");
            if (z16) {
                this.f248614d = true;
            }
        }
        if (contentValues.containsKey("value")) {
            this.field_value = contentValues.getAsString("value");
            if (z16) {
                this.f248615e = true;
            }
        }
        if (contentValues.containsKey("expId")) {
            this.field_expId = contentValues.getAsString("expId");
            if (z16) {
                this.f248616f = true;
            }
        }
        if (contentValues.containsKey("sequence")) {
            this.field_sequence = contentValues.getAsLong("sequence").longValue();
            if (z16) {
                this.f248617g = true;
            }
        }
        if (contentValues.containsKey("prioritylevel")) {
            this.field_prioritylevel = contentValues.getAsInteger("prioritylevel").intValue();
            if (z16) {
                this.f248618h = true;
            }
        }
        if (contentValues.containsKey("startTime")) {
            this.field_startTime = contentValues.getAsLong("startTime").longValue();
            if (z16) {
                this.f248619i = true;
            }
        }
        if (contentValues.containsKey("endTime")) {
            this.field_endTime = contentValues.getAsLong("endTime").longValue();
            if (z16) {
                this.f248620m = true;
            }
        }
        if (contentValues.containsKey("noReport")) {
            this.field_noReport = contentValues.getAsInteger("noReport").intValue() != 0;
            if (z16) {
                this.f248621n = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
