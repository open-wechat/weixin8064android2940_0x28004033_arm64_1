package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.google.android.gms.measurement.AppMeasurement;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class c3 extends ht4.f0 {
    public static final int A;
    public static final ht4.e0 B;
    public static final kt4.e C;

    /* renamed from: n, reason: collision with root package name */
    public static final lt4.i0 f248663n;

    /* renamed from: o, reason: collision with root package name */
    public static final lt4.a f248664o;

    /* renamed from: p, reason: collision with root package name */
    public static final lt4.a f248665p;

    /* renamed from: q, reason: collision with root package name */
    public static final lt4.a f248666q;

    /* renamed from: r, reason: collision with root package name */
    public static final lt4.a f248667r;

    /* renamed from: s, reason: collision with root package name */
    public static final String[] f248668s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f248669t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f248670u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f248671v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f248672w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f248673x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f248674y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f248675z;
    private String field_auxIndex;
    private int field_docId;
    private long field_entityId;
    private int field_status;
    private int field_subType;
    private long field_timestamp;
    private int field_type;

    /* renamed from: d, reason: collision with root package name */
    public boolean f248676d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f248677e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f248678f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f248679g = false;

    /* renamed from: h, reason: collision with root package name */
    public boolean f248680h = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f248681i = false;

    /* renamed from: m, reason: collision with root package name */
    public boolean f248682m = false;

    static {
        lt4.i0 i0Var = new lt4.i0("FTS5MetaContact");
        f248663n = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f248664o = new lt4.a("type", "int", tableName, "");
        f248665p = new lt4.a("subtype", "int", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f248666q = new lt4.a("aux_index", "string", tableName, "");
        f248667r = new lt4.a(AppMeasurement.Param.TIMESTAMP, "long", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f248668s = new String[0];
        f248669t = 95757395;
        f248670u = 3575610;
        f248671v = -1867567750;
        f248672w = -740565257;
        f248673x = 467329943;
        f248674y = 55126294;
        f248675z = -892481550;
        A = 108705909;
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[7];
        String[] strArr = new String[8];
        e0Var.f264827c = strArr;
        strArr[0] = "docid";
        e0Var.f264828d.put("docid", "INTEGER default '0'  PRIMARY KEY ");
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
        e0Var.f264829e = " docid INTEGER default '0'  PRIMARY KEY ,  type INTEGER default '0' ,  subtype INTEGER default '0' ,  entity_id LONG default '0' ,  aux_index TEXT default '' ,  timestamp LONG default '0' ,  status INTEGER default '0' ";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        B = e0Var;
        C = new kt4.e();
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
            if (f248669t == iHashCode) {
                try {
                    this.field_docId = cursor.getInt(i16);
                    this.f248676d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFTS5MetaContact", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248670u == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFTS5MetaContact", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248671v == iHashCode) {
                try {
                    this.field_subType = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFTS5MetaContact", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248672w == iHashCode) {
                try {
                    this.field_entityId = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFTS5MetaContact", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248673x == iHashCode) {
                try {
                    this.field_auxIndex = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFTS5MetaContact", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248674y == iHashCode) {
                try {
                    this.field_timestamp = cursor.getLong(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFTS5MetaContact", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248675z == iHashCode) {
                try {
                    this.field_status = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFTS5MetaContact", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f248676d) {
            contentValues.put("docid", Integer.valueOf(this.field_docId));
        }
        if (this.f248677e) {
            contentValues.put("type", Integer.valueOf(this.field_type));
        }
        if (this.f248678f) {
            contentValues.put("subtype", Integer.valueOf(this.field_subType));
        }
        if (this.f248679g) {
            contentValues.put("entity_id", Long.valueOf(this.field_entityId));
        }
        if (this.field_auxIndex == null) {
            this.field_auxIndex = "";
        }
        if (this.f248680h) {
            contentValues.put("aux_index", this.field_auxIndex);
        }
        if (this.f248681i) {
            contentValues.put(AppMeasurement.Param.TIMESTAMP, Long.valueOf(this.field_timestamp));
        }
        if (this.f248682m) {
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFTS5MetaContact", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS FTS5MetaContact ( ");
        ht4.e0 e0Var = B;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f248668s) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFTS5MetaContact", "createTableSql %s", str2);
            i0Var.i("FTS5MetaContact", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "FTS5MetaContact", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFTS5MetaContact", "updateTableSql %s", str3);
            i0Var.i("FTS5MetaContact", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFTS5MetaContact", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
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
        return Integer.valueOf(this.field_docId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f248663n;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f248663n.f300486a;
    }

    public String y0() {
        return this.field_auxIndex;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("docid")) {
            this.field_docId = contentValues.getAsInteger("docid").intValue();
            if (z16) {
                this.f248676d = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.f248677e = true;
            }
        }
        if (contentValues.containsKey("subtype")) {
            this.field_subType = contentValues.getAsInteger("subtype").intValue();
            if (z16) {
                this.f248678f = true;
            }
        }
        if (contentValues.containsKey("entity_id")) {
            this.field_entityId = contentValues.getAsLong("entity_id").longValue();
            if (z16) {
                this.f248679g = true;
            }
        }
        if (contentValues.containsKey("aux_index")) {
            this.field_auxIndex = contentValues.getAsString("aux_index");
            if (z16) {
                this.f248680h = true;
            }
        }
        if (contentValues.containsKey(AppMeasurement.Param.TIMESTAMP)) {
            this.field_timestamp = contentValues.getAsLong(AppMeasurement.Param.TIMESTAMP).longValue();
            if (z16) {
                this.f248681i = true;
            }
        }
        if (contentValues.containsKey("status")) {
            this.field_status = contentValues.getAsInteger("status").intValue();
            if (z16) {
                this.f248682m = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
