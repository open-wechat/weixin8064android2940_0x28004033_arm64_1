package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.google.android.gms.measurement.AppMeasurement;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class w8 extends ht4.f0 {

    /* renamed from: g, reason: collision with root package name */
    public static final lt4.i0 f253345g;

    /* renamed from: h, reason: collision with root package name */
    public static final String[] f253346h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f253347i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f253348m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f253349n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f253350o;

    /* renamed from: p, reason: collision with root package name */
    public static final ht4.e0 f253351p;

    /* renamed from: q, reason: collision with root package name */
    public static final kt4.e f253352q;

    /* renamed from: d, reason: collision with root package name */
    public boolean f253353d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f253354e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f253355f = true;
    public int field_reportId;
    public long field_timestamp;
    public String field_username;

    static {
        lt4.i0 i0Var = new lt4.i0("PersistentWxaSyncInvalidContactCmd");
        f253345g = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253346h = new String[0];
        f253347i = -265713450;
        f253348m = 55126294;
        f253349n = -427040401;
        f253350o = 108705909;
        f253351p = initAutoDBInfo(w8.class);
        f253352q = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[3];
        String[] strArr = new String[4];
        e0Var.f264827c = strArr;
        strArr[0] = d4.COL_USERNAME;
        e0Var.f264828d.put(d4.COL_USERNAME, "TEXT PRIMARY KEY ");
        e0Var.f264826b = d4.COL_USERNAME;
        e0Var.f264827c[1] = AppMeasurement.Param.TIMESTAMP;
        e0Var.f264828d.put(AppMeasurement.Param.TIMESTAMP, "LONG");
        e0Var.f264827c[2] = "reportId";
        e0Var.f264828d.put("reportId", "INTEGER");
        e0Var.f264827c[3] = "rowid";
        e0Var.f264829e = " username TEXT PRIMARY KEY ,  timestamp LONG,  reportId INTEGER";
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
            if (f253347i == iHashCode) {
                try {
                    this.field_username = cursor.getString(i16);
                    this.f253353d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePersistentWxaSyncInvalidContactCmd", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253348m == iHashCode) {
                try {
                    this.field_timestamp = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePersistentWxaSyncInvalidContactCmd", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253349n == iHashCode) {
                try {
                    this.field_reportId = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePersistentWxaSyncInvalidContactCmd", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253350o == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f253353d) {
            contentValues.put(d4.COL_USERNAME, this.field_username);
        }
        if (this.f253354e) {
            contentValues.put(AppMeasurement.Param.TIMESTAMP, Long.valueOf(this.field_timestamp));
        }
        if (this.f253355f) {
            contentValues.put("reportId", Integer.valueOf(this.field_reportId));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BasePersistentWxaSyncInvalidContactCmd", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS PersistentWxaSyncInvalidContactCmd ( ");
        ht4.e0 e0Var = f253351p;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f253346h) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BasePersistentWxaSyncInvalidContactCmd", "createTableSql %s", str2);
            i0Var.i("PersistentWxaSyncInvalidContactCmd", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "PersistentWxaSyncInvalidContactCmd", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BasePersistentWxaSyncInvalidContactCmd", "updateTableSql %s", str3);
            i0Var.i("PersistentWxaSyncInvalidContactCmd", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BasePersistentWxaSyncInvalidContactCmd", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f253351p;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f253352q;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_username;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253345g;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253345g.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(d4.COL_USERNAME)) {
            this.field_username = contentValues.getAsString(d4.COL_USERNAME);
            if (z16) {
                this.f253353d = true;
            }
        }
        if (contentValues.containsKey(AppMeasurement.Param.TIMESTAMP)) {
            this.field_timestamp = contentValues.getAsLong(AppMeasurement.Param.TIMESTAMP).longValue();
            if (z16) {
                this.f253354e = true;
            }
        }
        if (contentValues.containsKey("reportId")) {
            this.field_reportId = contentValues.getAsInteger("reportId").intValue();
            if (z16) {
                this.f253355f = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
