package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.google.android.gms.measurement.AppMeasurement;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class d3 extends ht4.f0 {
    public static final ht4.e0 A;
    public static final kt4.e B;

    /* renamed from: n, reason: collision with root package name */
    public static final lt4.i0 f248877n;

    /* renamed from: o, reason: collision with root package name */
    public static final lt4.a f248878o;

    /* renamed from: p, reason: collision with root package name */
    public static final lt4.a f248879p;

    /* renamed from: q, reason: collision with root package name */
    public static final lt4.a f248880q;

    /* renamed from: r, reason: collision with root package name */
    public static final String[] f248881r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f248882s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f248883t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f248884u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f248885v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f248886w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f248887x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f248888y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f248889z;
    private String field_auxIndex;
    private long field_docId;
    private long field_entityId;
    private int field_status;
    private int field_subType;
    private long field_timestamp;
    private int field_type;

    /* renamed from: d, reason: collision with root package name */
    public boolean f248890d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f248891e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f248892f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f248893g = false;

    /* renamed from: h, reason: collision with root package name */
    public boolean f248894h = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f248895i = false;

    /* renamed from: m, reason: collision with root package name */
    public boolean f248896m = false;

    static {
        lt4.i0 i0Var = new lt4.i0("FTS5MetaMessage");
        f248877n = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f248878o = new lt4.a("entity_id", "long", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f248879p = new lt4.a(AppMeasurement.Param.TIMESTAMP, "long", tableName, "");
        f248880q = new lt4.a("status", "int", tableName, "");
        f248881r = new String[0];
        f248882s = 95757395;
        f248883t = 3575610;
        f248884u = -1867567750;
        f248885v = -740565257;
        f248886w = 467329943;
        f248887x = 55126294;
        f248888y = -892481550;
        f248889z = 108705909;
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[7];
        String[] strArr = new String[8];
        e0Var.f264827c = strArr;
        strArr[0] = "docid";
        e0Var.f264828d.put("docid", "LONG default '0'  PRIMARY KEY ");
        e0Var.f264826b = "docid";
        e0Var.f264827c[1] = "type";
        e0Var.f264828d.put("type", "INTEGER default '0' ");
        e0Var.f264827c[2] = "subtype";
        e0Var.f264828d.put("subtype", "INTEGER default '0' ");
        e0Var.f264827c[3] = "entity_id";
        e0Var.f264828d.put("entity_id", "LONG default '0' ");
        e0Var.f264827c[4] = "aux_index";
        e0Var.f264828d.put("aux_index", "TEXT default '' ");
        e0Var.f264827c[5] = AppMeasurement.Param.TIMESTAMP;
        e0Var.f264828d.put(AppMeasurement.Param.TIMESTAMP, "LONG default '0' ");
        e0Var.f264827c[6] = "status";
        e0Var.f264828d.put("status", "INTEGER default '0' ");
        e0Var.f264827c[7] = "rowid";
        e0Var.f264829e = " docid LONG default '0'  PRIMARY KEY ,  type INTEGER default '0' ,  subtype INTEGER default '0' ,  entity_id LONG default '0' ,  aux_index TEXT default '' ,  timestamp LONG default '0' ,  status INTEGER default '0' ";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        A = e0Var;
        B = new kt4.e();
    }

    public long D0() {
        return this.field_timestamp;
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
            if (f248882s == iHashCode) {
                try {
                    this.field_docId = cursor.getLong(i16);
                    this.f248890d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFTS5MetaMessage", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248883t == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFTS5MetaMessage", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248884u == iHashCode) {
                try {
                    this.field_subType = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFTS5MetaMessage", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248885v == iHashCode) {
                try {
                    this.field_entityId = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFTS5MetaMessage", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248886w == iHashCode) {
                try {
                    this.field_auxIndex = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFTS5MetaMessage", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248887x == iHashCode) {
                try {
                    this.field_timestamp = cursor.getLong(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFTS5MetaMessage", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248888y == iHashCode) {
                try {
                    this.field_status = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFTS5MetaMessage", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248889z == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f248890d) {
            contentValues.put("docid", Long.valueOf(this.field_docId));
        }
        if (this.f248891e) {
            contentValues.put("type", Integer.valueOf(this.field_type));
        }
        if (this.f248892f) {
            contentValues.put("subtype", Integer.valueOf(this.field_subType));
        }
        if (this.f248893g) {
            contentValues.put("entity_id", Long.valueOf(this.field_entityId));
        }
        if (this.field_auxIndex == null) {
            this.field_auxIndex = "";
        }
        if (this.f248894h) {
            contentValues.put("aux_index", this.field_auxIndex);
        }
        if (this.f248895i) {
            contentValues.put(AppMeasurement.Param.TIMESTAMP, Long.valueOf(this.field_timestamp));
        }
        if (this.f248896m) {
            contentValues.put("status", Integer.valueOf(this.field_status));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFTS5MetaMessage", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS FTS5MetaMessage ( ");
        ht4.e0 e0Var = A;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f248881r) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFTS5MetaMessage", "createTableSql %s", str2);
            i0Var.i("FTS5MetaMessage", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "FTS5MetaMessage", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFTS5MetaMessage", "updateTableSql %s", str3);
            i0Var.i("FTS5MetaMessage", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFTS5MetaMessage", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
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
        return Long.valueOf(this.field_docId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f248877n;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f248877n.f300486a;
    }

    public long y0() {
        return this.field_entityId;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("docid")) {
            this.field_docId = contentValues.getAsLong("docid").longValue();
            if (z16) {
                this.f248890d = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.f248891e = true;
            }
        }
        if (contentValues.containsKey("subtype")) {
            this.field_subType = contentValues.getAsInteger("subtype").intValue();
            if (z16) {
                this.f248892f = true;
            }
        }
        if (contentValues.containsKey("entity_id")) {
            this.field_entityId = contentValues.getAsLong("entity_id").longValue();
            if (z16) {
                this.f248893g = true;
            }
        }
        if (contentValues.containsKey("aux_index")) {
            this.field_auxIndex = contentValues.getAsString("aux_index");
            if (z16) {
                this.f248894h = true;
            }
        }
        if (contentValues.containsKey(AppMeasurement.Param.TIMESTAMP)) {
            this.field_timestamp = contentValues.getAsLong(AppMeasurement.Param.TIMESTAMP).longValue();
            if (z16) {
                this.f248895i = true;
            }
        }
        if (contentValues.containsKey("status")) {
            this.field_status = contentValues.getAsInteger("status").intValue();
            if (z16) {
                this.f248896m = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
