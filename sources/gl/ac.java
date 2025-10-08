package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ac extends ht4.f0 {

    /* renamed from: f, reason: collision with root package name */
    public static final lt4.i0 f248312f;

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f248313g;

    /* renamed from: h, reason: collision with root package name */
    public static final int f248314h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f248315i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f248316m;

    /* renamed from: n, reason: collision with root package name */
    public static final ht4.e0 f248317n;

    /* renamed from: o, reason: collision with root package name */
    public static final kt4.e f248318o;

    /* renamed from: d, reason: collision with root package name */
    public boolean f248319d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f248320e = true;
    public long field_expireTime;
    public String field_host;

    static {
        lt4.i0 i0Var = new lt4.i0("WebViewHostsFilter");
        f248312f = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f248313g = new String[0];
        f248314h = 3208616;
        f248315i = -834724724;
        f248316m = 108705909;
        f248317n = initAutoDBInfo(ac.class);
        f248318o = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[2];
        String[] strArr = new String[3];
        e0Var.f264827c = strArr;
        strArr[0] = "host";
        e0Var.f264828d.put("host", "TEXT");
        e0Var.f264827c[1] = "expireTime";
        e0Var.f264828d.put("expireTime", "LONG");
        e0Var.f264827c[2] = "rowid";
        e0Var.f264829e = " host TEXT,  expireTime LONG";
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
            if (f248314h == iHashCode) {
                try {
                    this.field_host = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWebViewHostsFilter", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248315i == iHashCode) {
                try {
                    this.field_expireTime = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWebViewHostsFilter", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248316m == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f248319d) {
            contentValues.put("host", this.field_host);
        }
        if (this.f248320e) {
            contentValues.put("expireTime", Long.valueOf(this.field_expireTime));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseWebViewHostsFilter", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS WebViewHostsFilter ( ");
        ht4.e0 e0Var = f248317n;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f248313g) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWebViewHostsFilter", "createTableSql %s", str2);
            i0Var.i("WebViewHostsFilter", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "WebViewHostsFilter", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWebViewHostsFilter", "updateTableSql %s", str3);
            i0Var.i("WebViewHostsFilter", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWebViewHostsFilter", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f248317n;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f248318o;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f248312f;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f248312f.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("host")) {
            this.field_host = contentValues.getAsString("host");
            if (z16) {
                this.f248319d = true;
            }
        }
        if (contentValues.containsKey("expireTime")) {
            this.field_expireTime = contentValues.getAsLong("expireTime").longValue();
            if (z16) {
                this.f248320e = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
