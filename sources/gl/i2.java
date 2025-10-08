package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class i2 extends ht4.f0 {

    /* renamed from: g, reason: collision with root package name */
    public static final lt4.i0 f250008g;

    /* renamed from: h, reason: collision with root package name */
    public static final String[] f250009h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f250010i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f250011m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f250012n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f250013o;

    /* renamed from: p, reason: collision with root package name */
    public static final ht4.e0 f250014p;

    /* renamed from: q, reason: collision with root package name */
    public static final kt4.e f250015q;

    /* renamed from: d, reason: collision with root package name */
    public boolean f250016d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f250017e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f250018f = true;
    public String field_appId;
    public String field_extJson;
    public int field_versionType;

    static {
        lt4.i0 i0Var = new lt4.i0("DevPkgLaunchExtInfo");
        f250008g = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250009h = new String[0];
        f250010i = 93028124;
        f250011m = 689108018;
        f250012n = -1306463575;
        f250013o = 108705909;
        f250014p = initAutoDBInfo(i2.class);
        f250015q = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[3];
        String[] strArr = new String[4];
        e0Var.f264827c = strArr;
        strArr[0] = "appId";
        e0Var.f264828d.put("appId", "TEXT");
        e0Var.f264827c[1] = "versionType";
        e0Var.f264828d.put("versionType", "INTEGER");
        e0Var.f264827c[2] = "extJson";
        e0Var.f264828d.put("extJson", "TEXT");
        e0Var.f264827c[3] = "rowid";
        e0Var.f264829e = " appId TEXT,  versionType INTEGER,  extJson TEXT";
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
            if (f250010i == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseDevPkgLaunchExtInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250011m == iHashCode) {
                try {
                    this.field_versionType = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseDevPkgLaunchExtInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250012n == iHashCode) {
                try {
                    this.field_extJson = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseDevPkgLaunchExtInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250013o == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250016d) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.f250017e) {
            contentValues.put("versionType", Integer.valueOf(this.field_versionType));
        }
        if (this.f250018f) {
            contentValues.put("extJson", this.field_extJson);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseDevPkgLaunchExtInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS DevPkgLaunchExtInfo ( ");
        ht4.e0 e0Var = f250014p;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250009h) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseDevPkgLaunchExtInfo", "createTableSql %s", str2);
            i0Var.i("DevPkgLaunchExtInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "DevPkgLaunchExtInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseDevPkgLaunchExtInfo", "updateTableSql %s", str3);
            i0Var.i("DevPkgLaunchExtInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseDevPkgLaunchExtInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f250014p;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f250015q;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250008g;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250008g.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f250016d = true;
            }
        }
        if (contentValues.containsKey("versionType")) {
            this.field_versionType = contentValues.getAsInteger("versionType").intValue();
            if (z16) {
                this.f250017e = true;
            }
        }
        if (contentValues.containsKey("extJson")) {
            this.field_extJson = contentValues.getAsString("extJson");
            if (z16) {
                this.f250018f = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
