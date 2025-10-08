package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class gb extends ht4.f0 {

    /* renamed from: g, reason: collision with root package name */
    public static final lt4.i0 f249731g;

    /* renamed from: h, reason: collision with root package name */
    public static final String[] f249732h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f249733i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f249734m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f249735n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f249736o;

    /* renamed from: p, reason: collision with root package name */
    public static final ht4.e0 f249737p;

    /* renamed from: q, reason: collision with root package name */
    public static final kt4.e f249738q;

    /* renamed from: d, reason: collision with root package name */
    public boolean f249739d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f249740e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f249741f = true;
    public String field_appId;
    public String field_openId;
    public String field_username;

    static {
        lt4.i0 i0Var = new lt4.i0("UserOpenIdInApp");
        f249731g = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f249732h = new String[0];
        f249733i = -1010580219;
        f249734m = 93028124;
        f249735n = -265713450;
        f249736o = 108705909;
        f249737p = initAutoDBInfo(gb.class);
        f249738q = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[3];
        String[] strArr = new String[4];
        e0Var.f264827c = strArr;
        strArr[0] = "openId";
        e0Var.f264828d.put("openId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "openId";
        e0Var.f264827c[1] = "appId";
        e0Var.f264828d.put("appId", "TEXT");
        e0Var.f264827c[2] = d4.COL_USERNAME;
        e0Var.f264828d.put(d4.COL_USERNAME, "TEXT");
        e0Var.f264827c[3] = "rowid";
        e0Var.f264829e = " openId TEXT PRIMARY KEY ,  appId TEXT,  username TEXT";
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
            if (f249733i == iHashCode) {
                try {
                    this.field_openId = cursor.getString(i16);
                    this.f249739d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseUserOpenIdInApp", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249734m == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseUserOpenIdInApp", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249735n == iHashCode) {
                try {
                    this.field_username = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseUserOpenIdInApp", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249736o == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249739d) {
            contentValues.put("openId", this.field_openId);
        }
        if (this.f249740e) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.f249741f) {
            contentValues.put(d4.COL_USERNAME, this.field_username);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseUserOpenIdInApp", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS UserOpenIdInApp ( ");
        ht4.e0 e0Var = f249737p;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249732h) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseUserOpenIdInApp", "createTableSql %s", str2);
            i0Var.i("UserOpenIdInApp", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "UserOpenIdInApp", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseUserOpenIdInApp", "updateTableSql %s", str3);
            i0Var.i("UserOpenIdInApp", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseUserOpenIdInApp", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f249737p;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f249738q;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_openId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249731g;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249731g.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("openId")) {
            this.field_openId = contentValues.getAsString("openId");
            if (z16) {
                this.f249739d = true;
            }
        }
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f249740e = true;
            }
        }
        if (contentValues.containsKey(d4.COL_USERNAME)) {
            this.field_username = contentValues.getAsString(d4.COL_USERNAME);
            if (z16) {
                this.f249741f = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
