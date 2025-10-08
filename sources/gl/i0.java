package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class i0 extends ht4.f0 {

    /* renamed from: g */
    public static final lt4.i0 f249977g;

    /* renamed from: h */
    public static final String[] f249978h;

    /* renamed from: i */
    public static final int f249979i;

    /* renamed from: m */
    public static final int f249980m;

    /* renamed from: n */
    public static final int f249981n;

    /* renamed from: o */
    public static final int f249982o;

    /* renamed from: p */
    public static final ht4.e0 f249983p;

    /* renamed from: q */
    public static final kt4.e f249984q;

    /* renamed from: d */
    public boolean f249985d = true;

    /* renamed from: e */
    public boolean f249986e = true;

    /* renamed from: f */
    public boolean f249987f = true;
    public String field_appId;
    public String field_versionMd5;
    public int field_versionType;

    static {
        lt4.i0 i0Var = new lt4.i0("AppBrandTestCodeVersionMarkTable");
        f249977g = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f249978h = new String[0];
        f249979i = 93028124;
        f249980m = 689108018;
        f249981n = -670514810;
        f249982o = 108705909;
        f249983p = initAutoDBInfo(i0.class);
        f249984q = new kt4.e();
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
        e0Var.f264827c[2] = "versionMd5";
        e0Var.f264828d.put("versionMd5", "TEXT");
        e0Var.f264827c[3] = "rowid";
        e0Var.f264829e = " appId TEXT,  versionType INTEGER,  versionMd5 TEXT";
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
            if (f249979i == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandTestCodeVersionMarkTable", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249980m == iHashCode) {
                try {
                    this.field_versionType = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandTestCodeVersionMarkTable", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249981n == iHashCode) {
                try {
                    this.field_versionMd5 = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandTestCodeVersionMarkTable", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249982o == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249985d) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.f249986e) {
            contentValues.put("versionType", Integer.valueOf(this.field_versionType));
        }
        if (this.f249987f) {
            contentValues.put("versionMd5", this.field_versionMd5);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseAppBrandTestCodeVersionMarkTable", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS AppBrandTestCodeVersionMarkTable ( ");
        ht4.e0 e0Var = f249983p;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249978h) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandTestCodeVersionMarkTable", "createTableSql %s", str2);
            i0Var.i("AppBrandTestCodeVersionMarkTable", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "AppBrandTestCodeVersionMarkTable", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandTestCodeVersionMarkTable", "updateTableSql %s", str3);
            i0Var.i("AppBrandTestCodeVersionMarkTable", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandTestCodeVersionMarkTable", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f249983p;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f249984q;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249977g;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249977g.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f249985d = true;
            }
        }
        if (contentValues.containsKey("versionType")) {
            this.field_versionType = contentValues.getAsInteger("versionType").intValue();
            if (z16) {
                this.f249986e = true;
            }
        }
        if (contentValues.containsKey("versionMd5")) {
            this.field_versionMd5 = contentValues.getAsString("versionMd5");
            if (z16) {
                this.f249987f = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
