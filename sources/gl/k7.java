package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class k7 extends ht4.f0 {

    /* renamed from: f, reason: collision with root package name */
    public static final lt4.i0 f250570f;

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f250571g;

    /* renamed from: h, reason: collision with root package name */
    public static final int f250572h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f250573i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f250574m;

    /* renamed from: n, reason: collision with root package name */
    public static final ht4.e0 f250575n;

    /* renamed from: o, reason: collision with root package name */
    public static final kt4.e f250576o;

    /* renamed from: d, reason: collision with root package name */
    public boolean f250577d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f250578e = true;
    public long field_lastReportTimeStamp;
    public String field_pkgName;

    static {
        lt4.i0 i0Var = new lt4.i0("LocalGameReport");
        f250570f = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250571g = new String[0];
        f250572h = -517940617;
        f250573i = -1110932308;
        f250574m = 108705909;
        f250575n = initAutoDBInfo(k7.class);
        f250576o = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[2];
        String[] strArr = new String[3];
        e0Var.f264827c = strArr;
        strArr[0] = "pkgName";
        e0Var.f264828d.put("pkgName", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "pkgName";
        e0Var.f264827c[1] = "lastReportTimeStamp";
        e0Var.f264828d.put("lastReportTimeStamp", "LONG");
        e0Var.f264827c[2] = "rowid";
        e0Var.f264829e = " pkgName TEXT PRIMARY KEY ,  lastReportTimeStamp LONG";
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
            if (f250572h == iHashCode) {
                try {
                    this.field_pkgName = cursor.getString(i16);
                    this.f250577d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalGameReport", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250573i == iHashCode) {
                try {
                    this.field_lastReportTimeStamp = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalGameReport", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250574m == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250577d) {
            contentValues.put("pkgName", this.field_pkgName);
        }
        if (this.f250578e) {
            contentValues.put("lastReportTimeStamp", Long.valueOf(this.field_lastReportTimeStamp));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseLocalGameReport", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS LocalGameReport ( ");
        ht4.e0 e0Var = f250575n;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250571g) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLocalGameReport", "createTableSql %s", str2);
            i0Var.i("LocalGameReport", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "LocalGameReport", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLocalGameReport", "updateTableSql %s", str3);
            i0Var.i("LocalGameReport", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLocalGameReport", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f250575n;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f250576o;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_pkgName;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250570f;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250570f.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("pkgName")) {
            this.field_pkgName = contentValues.getAsString("pkgName");
            if (z16) {
                this.f250577d = true;
            }
        }
        if (contentValues.containsKey("lastReportTimeStamp")) {
            this.field_lastReportTimeStamp = contentValues.getAsLong("lastReportTimeStamp").longValue();
            if (z16) {
                this.f250578e = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
