package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class b7 extends ht4.f0 {

    /* renamed from: h, reason: collision with root package name */
    public static final lt4.i0 f248493h;

    /* renamed from: i, reason: collision with root package name */
    public static final String[] f248494i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f248495m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f248496n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f248497o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f248498p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f248499q;

    /* renamed from: r, reason: collision with root package name */
    public static final ht4.e0 f248500r;

    /* renamed from: s, reason: collision with root package name */
    public static final kt4.e f248501s;
    public String field_businessAppInfoKey;
    public long field_duration;
    public long field_lastUpdateTime;
    public byte[] field_respBuff;

    /* renamed from: d, reason: collision with root package name */
    public boolean f248502d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f248503e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f248504f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f248505g = true;

    static {
        lt4.i0 i0Var = new lt4.i0("LaunchBusinessWxaAppInfo");
        f248493h = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f248494i = new String[0];
        f248495m = -103879344;
        f248496n = -341657533;
        f248497o = -1992012396;
        f248498p = -86827412;
        f248499q = 108705909;
        f248500r = initAutoDBInfo(b7.class);
        f248501s = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[4];
        String[] strArr = new String[5];
        e0Var.f264827c = strArr;
        strArr[0] = "businessAppInfoKey";
        e0Var.f264828d.put("businessAppInfoKey", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "businessAppInfoKey";
        e0Var.f264827c[1] = "respBuff";
        e0Var.f264828d.put("respBuff", "BLOB");
        e0Var.f264827c[2] = "duration";
        e0Var.f264828d.put("duration", "LONG");
        e0Var.f264827c[3] = "lastUpdateTime";
        e0Var.f264828d.put("lastUpdateTime", "LONG");
        e0Var.f264827c[4] = "rowid";
        e0Var.f264829e = " businessAppInfoKey TEXT PRIMARY KEY ,  respBuff BLOB,  duration LONG,  lastUpdateTime LONG";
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
            if (f248495m == iHashCode) {
                try {
                    this.field_businessAppInfoKey = cursor.getString(i16);
                    this.f248502d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLaunchBusinessWxaAppInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248496n == iHashCode) {
                try {
                    this.field_respBuff = cursor.getBlob(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLaunchBusinessWxaAppInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248497o == iHashCode) {
                try {
                    this.field_duration = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLaunchBusinessWxaAppInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248498p == iHashCode) {
                try {
                    this.field_lastUpdateTime = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLaunchBusinessWxaAppInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248499q == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f248502d) {
            contentValues.put("businessAppInfoKey", this.field_businessAppInfoKey);
        }
        if (this.f248503e) {
            contentValues.put("respBuff", this.field_respBuff);
        }
        if (this.f248504f) {
            contentValues.put("duration", Long.valueOf(this.field_duration));
        }
        if (this.f248505g) {
            contentValues.put("lastUpdateTime", Long.valueOf(this.field_lastUpdateTime));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseLaunchBusinessWxaAppInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS LaunchBusinessWxaAppInfo ( ");
        ht4.e0 e0Var = f248500r;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f248494i) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLaunchBusinessWxaAppInfo", "createTableSql %s", str2);
            i0Var.i("LaunchBusinessWxaAppInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "LaunchBusinessWxaAppInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLaunchBusinessWxaAppInfo", "updateTableSql %s", str3);
            i0Var.i("LaunchBusinessWxaAppInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLaunchBusinessWxaAppInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f248500r;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f248501s;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_businessAppInfoKey;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f248493h;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f248493h.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("businessAppInfoKey")) {
            this.field_businessAppInfoKey = contentValues.getAsString("businessAppInfoKey");
            if (z16) {
                this.f248502d = true;
            }
        }
        if (contentValues.containsKey("respBuff")) {
            this.field_respBuff = contentValues.getAsByteArray("respBuff");
            if (z16) {
                this.f248503e = true;
            }
        }
        if (contentValues.containsKey("duration")) {
            this.field_duration = contentValues.getAsLong("duration").longValue();
            if (z16) {
                this.f248504f = true;
            }
        }
        if (contentValues.containsKey("lastUpdateTime")) {
            this.field_lastUpdateTime = contentValues.getAsLong("lastUpdateTime").longValue();
            if (z16) {
                this.f248505g = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
