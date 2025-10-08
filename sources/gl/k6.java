package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class k6 extends ht4.f0 {

    /* renamed from: g, reason: collision with root package name */
    public static final lt4.i0 f250559g;

    /* renamed from: h, reason: collision with root package name */
    public static final String[] f250560h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f250561i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f250562m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f250563n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f250564o;

    /* renamed from: p, reason: collision with root package name */
    public static final ht4.e0 f250565p;

    /* renamed from: q, reason: collision with root package name */
    public static final kt4.e f250566q;

    /* renamed from: d, reason: collision with root package name */
    public boolean f250567d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f250568e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f250569f = true;
    public long field_callTimeCount;
    public int field_countryCode;
    public long field_lastCallTime;

    static {
        lt4.i0 i0Var = new lt4.i0("IPCallPopularCountry");
        f250559g = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250560h = new String[0];
        f250561i = -1477067101;
        f250562m = 2122790276;
        f250563n = -1893080319;
        f250564o = 108705909;
        f250565p = initAutoDBInfo(k6.class);
        f250566q = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[3];
        String[] strArr = new String[4];
        e0Var.f264827c = strArr;
        strArr[0] = "countryCode";
        e0Var.f264828d.put("countryCode", "INTEGER PRIMARY KEY ");
        e0Var.f264826b = "countryCode";
        e0Var.f264827c[1] = "callTimeCount";
        e0Var.f264828d.put("callTimeCount", "LONG");
        e0Var.f264827c[2] = "lastCallTime";
        e0Var.f264828d.put("lastCallTime", "LONG");
        e0Var.f264827c[3] = "rowid";
        e0Var.f264829e = " countryCode INTEGER PRIMARY KEY ,  callTimeCount LONG,  lastCallTime LONG";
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
            if (f250561i == iHashCode) {
                try {
                    this.field_countryCode = cursor.getInt(i16);
                    this.f250567d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseIPCallPopularCountry", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250562m == iHashCode) {
                try {
                    this.field_callTimeCount = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseIPCallPopularCountry", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250563n == iHashCode) {
                try {
                    this.field_lastCallTime = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseIPCallPopularCountry", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250564o == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250567d) {
            contentValues.put("countryCode", Integer.valueOf(this.field_countryCode));
        }
        if (this.f250568e) {
            contentValues.put("callTimeCount", Long.valueOf(this.field_callTimeCount));
        }
        if (this.f250569f) {
            contentValues.put("lastCallTime", Long.valueOf(this.field_lastCallTime));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseIPCallPopularCountry", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS IPCallPopularCountry ( ");
        ht4.e0 e0Var = f250565p;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250560h) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseIPCallPopularCountry", "createTableSql %s", str2);
            i0Var.i("IPCallPopularCountry", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "IPCallPopularCountry", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseIPCallPopularCountry", "updateTableSql %s", str3);
            i0Var.i("IPCallPopularCountry", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseIPCallPopularCountry", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f250565p;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f250566q;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Integer.valueOf(this.field_countryCode);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250559g;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250559g.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("countryCode")) {
            this.field_countryCode = contentValues.getAsInteger("countryCode").intValue();
            if (z16) {
                this.f250567d = true;
            }
        }
        if (contentValues.containsKey("callTimeCount")) {
            this.field_callTimeCount = contentValues.getAsLong("callTimeCount").longValue();
            if (z16) {
                this.f250568e = true;
            }
        }
        if (contentValues.containsKey("lastCallTime")) {
            this.field_lastCallTime = contentValues.getAsLong("lastCallTime").longValue();
            if (z16) {
                this.f250569f = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
