package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class tc extends ht4.f0 {

    /* renamed from: h, reason: collision with root package name */
    public static final lt4.i0 f252730h;

    /* renamed from: i, reason: collision with root package name */
    public static final String[] f252731i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f252732m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f252733n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f252734o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f252735p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f252736q;

    /* renamed from: r, reason: collision with root package name */
    public static final ht4.e0 f252737r;

    /* renamed from: s, reason: collision with root package name */
    public static final kt4.e f252738s;
    public String field_appId;
    public String field_exptInfo;
    public long field_issueTimestampMs;
    public int field_source;

    /* renamed from: d, reason: collision with root package name */
    public boolean f252739d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f252740e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f252741f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f252742g = true;

    static {
        lt4.i0 i0Var = new lt4.i0("WxaWeDataExptInfo");
        f252730h = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252731i = new String[0];
        f252732m = 93028124;
        f252733n = 487289539;
        f252734o = -1922646203;
        f252735p = -896505829;
        f252736q = 108705909;
        f252737r = initAutoDBInfo(tc.class);
        f252738s = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[4];
        String[] strArr = new String[5];
        e0Var.f264827c = strArr;
        strArr[0] = "appId";
        e0Var.f264828d.put("appId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "appId";
        e0Var.f264827c[1] = "issueTimestampMs";
        e0Var.f264828d.put("issueTimestampMs", "LONG");
        e0Var.f264827c[2] = "exptInfo";
        e0Var.f264828d.put("exptInfo", "TEXT");
        e0Var.f264827c[3] = oa.b.SOURCE;
        e0Var.f264828d.put(oa.b.SOURCE, "INTEGER default '0' ");
        e0Var.f264827c[4] = "rowid";
        e0Var.f264829e = " appId TEXT PRIMARY KEY ,  issueTimestampMs LONG,  exptInfo TEXT,  source INTEGER default '0' ";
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
            if (f252732m == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                    this.f252739d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaWeDataExptInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252733n == iHashCode) {
                try {
                    this.field_issueTimestampMs = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaWeDataExptInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252734o == iHashCode) {
                try {
                    this.field_exptInfo = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaWeDataExptInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252735p == iHashCode) {
                try {
                    this.field_source = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaWeDataExptInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252736q == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252739d) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.f252740e) {
            contentValues.put("issueTimestampMs", Long.valueOf(this.field_issueTimestampMs));
        }
        if (this.f252741f) {
            contentValues.put("exptInfo", this.field_exptInfo);
        }
        if (this.f252742g) {
            contentValues.put(oa.b.SOURCE, Integer.valueOf(this.field_source));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseWxaWeDataExptInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS WxaWeDataExptInfo ( ");
        ht4.e0 e0Var = f252737r;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252731i) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxaWeDataExptInfo", "createTableSql %s", str2);
            i0Var.i("WxaWeDataExptInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "WxaWeDataExptInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxaWeDataExptInfo", "updateTableSql %s", str3);
            i0Var.i("WxaWeDataExptInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxaWeDataExptInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f252737r;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f252738s;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_appId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252730h;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252730h.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f252739d = true;
            }
        }
        if (contentValues.containsKey("issueTimestampMs")) {
            this.field_issueTimestampMs = contentValues.getAsLong("issueTimestampMs").longValue();
            if (z16) {
                this.f252740e = true;
            }
        }
        if (contentValues.containsKey("exptInfo")) {
            this.field_exptInfo = contentValues.getAsString("exptInfo");
            if (z16) {
                this.f252741f = true;
            }
        }
        if (contentValues.containsKey(oa.b.SOURCE)) {
            this.field_source = contentValues.getAsInteger(oa.b.SOURCE).intValue();
            if (z16) {
                this.f252742g = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
