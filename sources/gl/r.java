package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class r extends ht4.f0 {

    /* renamed from: g, reason: collision with root package name */
    public static final lt4.i0 f252118g;

    /* renamed from: h, reason: collision with root package name */
    public static final String[] f252119h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f252120i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f252121m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f252122n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f252123o;

    /* renamed from: p, reason: collision with root package name */
    public static final ht4.e0 f252124p;

    /* renamed from: q, reason: collision with root package name */
    public static final kt4.e f252125q;

    /* renamed from: d, reason: collision with root package name */
    public boolean f252126d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f252127e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f252128f = true;
    public long field_updateTime;
    public String field_username;
    public int field_usernameHash;

    static {
        lt4.i0 i0Var = new lt4.i0("AppBrandAppLaunchUsernameDuplicateRecord2");
        f252118g = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252119h = new String[]{"CREATE INDEX IF NOT EXISTS AppBrandAppLaunchRecordUpdateTimeIndex ON AppBrandAppLaunchUsernameDuplicateRecord2(updateTime)"};
        f252120i = 1007641348;
        f252121m = -265713450;
        f252122n = -295931082;
        f252123o = 108705909;
        f252124p = initAutoDBInfo(r.class);
        f252125q = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[3];
        String[] strArr = new String[4];
        e0Var.f264827c = strArr;
        strArr[0] = "usernameHash";
        e0Var.f264828d.put("usernameHash", "INTEGER PRIMARY KEY ");
        e0Var.f264826b = "usernameHash";
        e0Var.f264827c[1] = d4.COL_USERNAME;
        e0Var.f264828d.put(d4.COL_USERNAME, "TEXT");
        e0Var.f264827c[2] = d4.COL_UPDATETIME;
        e0Var.f264828d.put(d4.COL_UPDATETIME, "LONG");
        e0Var.f264827c[3] = "rowid";
        e0Var.f264829e = " usernameHash INTEGER PRIMARY KEY ,  username TEXT,  updateTime LONG";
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
            if (f252120i == iHashCode) {
                try {
                    this.field_usernameHash = cursor.getInt(i16);
                    this.f252126d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandAppLaunchUsernameDuplicateRecord2", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252121m == iHashCode) {
                try {
                    this.field_username = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandAppLaunchUsernameDuplicateRecord2", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252122n == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandAppLaunchUsernameDuplicateRecord2", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252123o == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252126d) {
            contentValues.put("usernameHash", Integer.valueOf(this.field_usernameHash));
        }
        if (this.f252127e) {
            contentValues.put(d4.COL_USERNAME, this.field_username);
        }
        if (this.f252128f) {
            contentValues.put(d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseAppBrandAppLaunchUsernameDuplicateRecord2", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS AppBrandAppLaunchUsernameDuplicateRecord2 ( ");
        ht4.e0 e0Var = f252124p;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252119h) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandAppLaunchUsernameDuplicateRecord2", "createTableSql %s", str2);
            i0Var.i("AppBrandAppLaunchUsernameDuplicateRecord2", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "AppBrandAppLaunchUsernameDuplicateRecord2", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandAppLaunchUsernameDuplicateRecord2", "updateTableSql %s", str3);
            i0Var.i("AppBrandAppLaunchUsernameDuplicateRecord2", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandAppLaunchUsernameDuplicateRecord2", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f252124p;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f252125q;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Integer.valueOf(this.field_usernameHash);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252118g;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252118g.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("usernameHash")) {
            this.field_usernameHash = contentValues.getAsInteger("usernameHash").intValue();
            if (z16) {
                this.f252126d = true;
            }
        }
        if (contentValues.containsKey(d4.COL_USERNAME)) {
            this.field_username = contentValues.getAsString(d4.COL_USERNAME);
            if (z16) {
                this.f252127e = true;
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f252128f = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
