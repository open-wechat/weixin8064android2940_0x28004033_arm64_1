package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class kc extends ht4.f0 {

    /* renamed from: g, reason: collision with root package name */
    public static final lt4.i0 f250638g;

    /* renamed from: h, reason: collision with root package name */
    public static final String[] f250639h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f250640i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f250641m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f250642n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f250643o;

    /* renamed from: p, reason: collision with root package name */
    public static final ht4.e0 f250644p;

    /* renamed from: q, reason: collision with root package name */
    public static final kt4.e f250645q;

    /* renamed from: d, reason: collision with root package name */
    public boolean f250646d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f250647e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f250648f = true;
    public String field_appId;
    public boolean field_permissionDemo;
    public long field_versiontime;

    static {
        lt4.i0 i0Var = new lt4.i0("WxaCheckDemoInfo");
        f250638g = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250639h = new String[0];
        f250640i = 93028124;
        f250641m = -1438599086;
        f250642n = 690045861;
        f250643o = 108705909;
        f250644p = initAutoDBInfo(kc.class);
        f250645q = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[3];
        String[] strArr = new String[4];
        e0Var.f264827c = strArr;
        strArr[0] = "appId";
        e0Var.f264828d.put("appId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "appId";
        e0Var.f264827c[1] = "permissionDemo";
        e0Var.f264828d.put("permissionDemo", "INTEGER default 'false' ");
        e0Var.f264827c[2] = "versiontime";
        e0Var.f264828d.put("versiontime", "LONG");
        e0Var.f264827c[3] = "rowid";
        e0Var.f264829e = " appId TEXT PRIMARY KEY ,  permissionDemo INTEGER default 'false' ,  versiontime LONG";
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
            if (f250640i == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                    this.f250646d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaCheckDemoInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250641m == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_permissionDemo = z16;
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaCheckDemoInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250642n == iHashCode) {
                try {
                    this.field_versiontime = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaCheckDemoInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250643o == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250646d) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.f250647e) {
            if (this.field_permissionDemo) {
                contentValues.put("permissionDemo", (Integer) 1);
            } else {
                contentValues.put("permissionDemo", (Integer) 0);
            }
        }
        if (this.f250648f) {
            contentValues.put("versiontime", Long.valueOf(this.field_versiontime));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseWxaCheckDemoInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS WxaCheckDemoInfo ( ");
        ht4.e0 e0Var = f250644p;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250639h) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxaCheckDemoInfo", "createTableSql %s", str2);
            i0Var.i("WxaCheckDemoInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "WxaCheckDemoInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxaCheckDemoInfo", "updateTableSql %s", str3);
            i0Var.i("WxaCheckDemoInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxaCheckDemoInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f250644p;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f250645q;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_appId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250638g;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250638g.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f250646d = true;
            }
        }
        if (contentValues.containsKey("permissionDemo")) {
            this.field_permissionDemo = contentValues.getAsInteger("permissionDemo").intValue() != 0;
            if (z16) {
                this.f250647e = true;
            }
        }
        if (contentValues.containsKey("versiontime")) {
            this.field_versiontime = contentValues.getAsLong("versiontime").longValue();
            if (z16) {
                this.f250648f = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
