package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class w4 extends ht4.f0 {

    /* renamed from: f */
    public static final lt4.i0 f253299f;

    /* renamed from: g */
    public static final String[] f253300g;

    /* renamed from: h */
    public static final int f253301h;

    /* renamed from: i */
    public static final int f253302i;

    /* renamed from: m */
    public static final int f253303m;

    /* renamed from: n */
    public static final ht4.e0 f253304n;

    /* renamed from: o */
    public static final kt4.e f253305o;

    /* renamed from: d */
    public boolean f253306d = true;

    /* renamed from: e */
    public boolean f253307e = true;
    public long field_shareTime;
    public String field_username;

    static {
        lt4.i0 i0Var = new lt4.i0("FinderShareInfo");
        f253299f = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253300g = new String[]{"CREATE INDEX IF NOT EXISTS Finder_ShareInfo_username ON FinderShareInfo(username)"};
        f253301h = -265713450;
        f253302i = -1582035124;
        f253303m = 108705909;
        f253304n = initAutoDBInfo(w4.class);
        f253305o = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[2];
        String[] strArr = new String[3];
        e0Var.f264827c = strArr;
        strArr[0] = d4.COL_USERNAME;
        e0Var.f264828d.put(d4.COL_USERNAME, "TEXT");
        e0Var.f264827c[1] = "shareTime";
        e0Var.f264828d.put("shareTime", "LONG");
        e0Var.f264827c[2] = "rowid";
        e0Var.f264829e = " username TEXT,  shareTime LONG";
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
            if (f253301h == iHashCode) {
                try {
                    this.field_username = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderShareInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253302i == iHashCode) {
                try {
                    this.field_shareTime = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderShareInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253303m == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f253306d) {
            contentValues.put(d4.COL_USERNAME, this.field_username);
        }
        if (this.f253307e) {
            contentValues.put("shareTime", Long.valueOf(this.field_shareTime));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderShareInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS FinderShareInfo ( ");
        ht4.e0 e0Var = f253304n;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f253300g) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderShareInfo", "createTableSql %s", str2);
            i0Var.i("FinderShareInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "FinderShareInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderShareInfo", "updateTableSql %s", str3);
            i0Var.i("FinderShareInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderShareInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f253304n;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f253305o;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253299f;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253299f.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(d4.COL_USERNAME)) {
            this.field_username = contentValues.getAsString(d4.COL_USERNAME);
            if (z16) {
                this.f253306d = true;
            }
        }
        if (contentValues.containsKey("shareTime")) {
            this.field_shareTime = contentValues.getAsLong("shareTime").longValue();
            if (z16) {
                this.f253307e = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
