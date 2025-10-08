package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class d extends ht4.f0 {
    public static final int A;
    public static final ht4.e0 B;
    public static final kt4.e C;

    /* renamed from: p */
    public static final lt4.i0 f248813p;

    /* renamed from: q */
    public static final String[] f248814q;

    /* renamed from: r */
    public static final int f248815r;

    /* renamed from: s */
    public static final int f248816s;

    /* renamed from: t */
    public static final int f248817t;

    /* renamed from: u */
    public static final int f248818u;

    /* renamed from: v */
    public static final int f248819v;

    /* renamed from: w */
    public static final int f248820w;

    /* renamed from: x */
    public static final int f248821x;

    /* renamed from: y */
    public static final int f248822y;

    /* renamed from: z */
    public static final int f248823z;
    public String field_business;
    public long field_endTime;
    public String field_expId;
    public String field_layerId;
    public boolean field_needReport;
    public int field_prioritylevel;
    public String field_rawXML;
    public long field_sequence;
    public long field_startTime;

    /* renamed from: d */
    public boolean f248824d = true;

    /* renamed from: e */
    public boolean f248825e = true;

    /* renamed from: f */
    public boolean f248826f = true;

    /* renamed from: g */
    public boolean f248827g = true;

    /* renamed from: h */
    public boolean f248828h = true;

    /* renamed from: i */
    public boolean f248829i = true;

    /* renamed from: m */
    public boolean f248830m = true;

    /* renamed from: n */
    public boolean f248831n = true;

    /* renamed from: o */
    public boolean f248832o = true;

    static {
        lt4.i0 i0Var = new lt4.i0("ABTestItem");
        f248813p = i0Var;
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
        f248814q = new String[0];
        f248815r = -41955764;
        f248816s = -1146830912;
        f248817t = 96960536;
        f248818u = 1349547969;
        f248819v = 852985952;
        f248820w = -2129294769;
        f248821x = -1607243192;
        f248822y = -1375370902;
        f248823z = -938030385;
        A = 108705909;
        B = initAutoDBInfo(d.class);
        C = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[9];
        String[] strArr = new String[10];
        e0Var.f264827c = strArr;
        strArr[0] = "layerId";
        e0Var.f264828d.put("layerId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "layerId";
        e0Var.f264827c[1] = "business";
        e0Var.f264828d.put("business", "TEXT");
        e0Var.f264827c[2] = "expId";
        e0Var.f264828d.put("expId", "TEXT");
        e0Var.f264827c[3] = "sequence";
        e0Var.f264828d.put("sequence", "LONG");
        e0Var.f264827c[4] = "prioritylevel";
        e0Var.f264828d.put("prioritylevel", "INTEGER default '0' ");
        e0Var.f264827c[5] = "startTime";
        e0Var.f264828d.put("startTime", "LONG");
        e0Var.f264827c[6] = "endTime";
        e0Var.f264828d.put("endTime", "LONG");
        e0Var.f264827c[7] = "needReport";
        e0Var.f264828d.put("needReport", "INTEGER");
        e0Var.f264827c[8] = "rawXML";
        e0Var.f264828d.put("rawXML", "TEXT default '' ");
        e0Var.f264827c[9] = "rowid";
        e0Var.f264829e = " layerId TEXT PRIMARY KEY ,  business TEXT,  expId TEXT,  sequence LONG,  prioritylevel INTEGER default '0' ,  startTime LONG,  endTime LONG,  needReport INTEGER,  rawXML TEXT default '' ";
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
            if (f248815r == iHashCode) {
                try {
                    this.field_layerId = cursor.getString(i16);
                    this.f248824d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseABTestItem", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248816s == iHashCode) {
                try {
                    this.field_business = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseABTestItem", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248817t == iHashCode) {
                try {
                    this.field_expId = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseABTestItem", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248818u == iHashCode) {
                try {
                    this.field_sequence = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseABTestItem", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248819v == iHashCode) {
                try {
                    this.field_prioritylevel = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseABTestItem", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248820w == iHashCode) {
                try {
                    this.field_startTime = cursor.getLong(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseABTestItem", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248821x == iHashCode) {
                try {
                    this.field_endTime = cursor.getLong(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseABTestItem", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248822y == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_needReport = z16;
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseABTestItem", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248823z == iHashCode) {
                try {
                    this.field_rawXML = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseABTestItem", th14, "convertFrom %s", columnNames[i16]);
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
        if (this.f248824d) {
            contentValues.put("layerId", this.field_layerId);
        }
        if (this.f248825e) {
            contentValues.put("business", this.field_business);
        }
        if (this.f248826f) {
            contentValues.put("expId", this.field_expId);
        }
        if (this.f248827g) {
            contentValues.put("sequence", Long.valueOf(this.field_sequence));
        }
        if (this.f248828h) {
            contentValues.put("prioritylevel", Integer.valueOf(this.field_prioritylevel));
        }
        if (this.f248829i) {
            contentValues.put("startTime", Long.valueOf(this.field_startTime));
        }
        if (this.f248830m) {
            contentValues.put("endTime", Long.valueOf(this.field_endTime));
        }
        if (this.f248831n) {
            if (this.field_needReport) {
                contentValues.put("needReport", (Integer) 1);
            } else {
                contentValues.put("needReport", (Integer) 0);
            }
        }
        if (this.field_rawXML == null) {
            this.field_rawXML = "";
        }
        if (this.f248832o) {
            contentValues.put("rawXML", this.field_rawXML);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseABTestItem", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS ABTestItem ( ");
        ht4.e0 e0Var = B;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f248814q) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseABTestItem", "createTableSql %s", str2);
            i0Var.i("ABTestItem", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "ABTestItem", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseABTestItem", "updateTableSql %s", str3);
            i0Var.i("ABTestItem", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseABTestItem", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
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
        return this.field_layerId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f248813p;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f248813p.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("layerId")) {
            this.field_layerId = contentValues.getAsString("layerId");
            if (z16) {
                this.f248824d = true;
            }
        }
        if (contentValues.containsKey("business")) {
            this.field_business = contentValues.getAsString("business");
            if (z16) {
                this.f248825e = true;
            }
        }
        if (contentValues.containsKey("expId")) {
            this.field_expId = contentValues.getAsString("expId");
            if (z16) {
                this.f248826f = true;
            }
        }
        if (contentValues.containsKey("sequence")) {
            this.field_sequence = contentValues.getAsLong("sequence").longValue();
            if (z16) {
                this.f248827g = true;
            }
        }
        if (contentValues.containsKey("prioritylevel")) {
            this.field_prioritylevel = contentValues.getAsInteger("prioritylevel").intValue();
            if (z16) {
                this.f248828h = true;
            }
        }
        if (contentValues.containsKey("startTime")) {
            this.field_startTime = contentValues.getAsLong("startTime").longValue();
            if (z16) {
                this.f248829i = true;
            }
        }
        if (contentValues.containsKey("endTime")) {
            this.field_endTime = contentValues.getAsLong("endTime").longValue();
            if (z16) {
                this.f248830m = true;
            }
        }
        if (contentValues.containsKey("needReport")) {
            this.field_needReport = contentValues.getAsInteger("needReport").intValue() != 0;
            if (z16) {
                this.f248831n = true;
            }
        }
        if (contentValues.containsKey("rawXML")) {
            this.field_rawXML = contentValues.getAsString("rawXML");
            if (z16) {
                this.f248832o = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
