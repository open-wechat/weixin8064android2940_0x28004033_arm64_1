package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.google.android.gms.measurement.AppMeasurement;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class ia extends ht4.f0 {
    public static final int A;
    public static final ht4.e0 B;
    public static final kt4.e C;

    /* renamed from: p, reason: collision with root package name */
    public static final lt4.i0 f250156p;

    /* renamed from: q, reason: collision with root package name */
    public static final String[] f250157q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f250158r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f250159s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f250160t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f250161u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f250162v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f250163w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f250164x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f250165y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f250166z;
    public int field_action;
    public String field_city;
    public int field_dayOfWeek;
    public int field_hourOfDay;
    public String field_owner;
    public String field_snsid;
    public long field_timestamp;
    public int field_type;
    public int field_weishang;

    /* renamed from: d, reason: collision with root package name */
    public boolean f250167d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f250168e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f250169f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f250170g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f250171h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f250172i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f250173m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f250174n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f250175o = true;

    static {
        lt4.i0 i0Var = new lt4.i0("SnsFeature");
        f250156p = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250157q = new String[0];
        f250158r = 109595795;
        f250159s = 106164915;
        f250160t = -1422950858;
        f250161u = -730552025;
        f250162v = 985252545;
        f250163w = 3575610;
        f250164x = 3053931;
        f250165y = -499948310;
        f250166z = 55126294;
        A = 108705909;
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[9];
        String[] strArr = new String[10];
        e0Var.f264827c = strArr;
        strArr[0] = "snsid";
        e0Var.f264828d.put("snsid", "TEXT");
        e0Var.f264827c[1] = "owner";
        e0Var.f264828d.put("owner", "TEXT");
        e0Var.f264827c[2] = "action";
        e0Var.f264828d.put("action", "INTEGER");
        e0Var.f264827c[3] = "dayOfWeek";
        e0Var.f264828d.put("dayOfWeek", "INTEGER");
        e0Var.f264827c[4] = "hourOfDay";
        e0Var.f264828d.put("hourOfDay", "INTEGER");
        e0Var.f264827c[5] = "type";
        e0Var.f264828d.put("type", "INTEGER");
        e0Var.f264827c[6] = "city";
        e0Var.f264828d.put("city", "TEXT");
        e0Var.f264827c[7] = "weishang";
        e0Var.f264828d.put("weishang", "INTEGER");
        e0Var.f264827c[8] = AppMeasurement.Param.TIMESTAMP;
        e0Var.f264828d.put(AppMeasurement.Param.TIMESTAMP, "LONG");
        e0Var.f264827c[9] = "rowid";
        e0Var.f264829e = " snsid TEXT,  owner TEXT,  action INTEGER,  dayOfWeek INTEGER,  hourOfDay INTEGER,  type INTEGER,  city TEXT,  weishang INTEGER,  timestamp LONG";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        B = e0Var;
        C = new kt4.e();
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
            if (f250158r == iHashCode) {
                try {
                    this.field_snsid = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsFeature", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250159s == iHashCode) {
                try {
                    this.field_owner = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsFeature", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250160t == iHashCode) {
                try {
                    this.field_action = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsFeature", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250161u == iHashCode) {
                try {
                    this.field_dayOfWeek = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsFeature", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250162v == iHashCode) {
                try {
                    this.field_hourOfDay = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsFeature", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250163w == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsFeature", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250164x == iHashCode) {
                try {
                    this.field_city = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsFeature", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250165y == iHashCode) {
                try {
                    this.field_weishang = cursor.getInt(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsFeature", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250166z == iHashCode) {
                try {
                    this.field_timestamp = cursor.getLong(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsFeature", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250167d) {
            contentValues.put("snsid", this.field_snsid);
        }
        if (this.f250168e) {
            contentValues.put("owner", this.field_owner);
        }
        if (this.f250169f) {
            contentValues.put("action", Integer.valueOf(this.field_action));
        }
        if (this.f250170g) {
            contentValues.put("dayOfWeek", Integer.valueOf(this.field_dayOfWeek));
        }
        if (this.f250171h) {
            contentValues.put("hourOfDay", Integer.valueOf(this.field_hourOfDay));
        }
        if (this.f250172i) {
            contentValues.put("type", Integer.valueOf(this.field_type));
        }
        if (this.f250173m) {
            contentValues.put("city", this.field_city);
        }
        if (this.f250174n) {
            contentValues.put("weishang", Integer.valueOf(this.field_weishang));
        }
        if (this.f250175o) {
            contentValues.put(AppMeasurement.Param.TIMESTAMP, Long.valueOf(this.field_timestamp));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseSnsFeature", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS SnsFeature ( ");
        ht4.e0 e0Var = B;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250157q) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSnsFeature", "createTableSql %s", str2);
            i0Var.i("SnsFeature", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "SnsFeature", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSnsFeature", "updateTableSql %s", str3);
            i0Var.i("SnsFeature", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSnsFeature", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return B;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return C;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250156p;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250156p.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("snsid")) {
            this.field_snsid = contentValues.getAsString("snsid");
            if (z16) {
                this.f250167d = true;
            }
        }
        if (contentValues.containsKey("owner")) {
            this.field_owner = contentValues.getAsString("owner");
            if (z16) {
                this.f250168e = true;
            }
        }
        if (contentValues.containsKey("action")) {
            this.field_action = contentValues.getAsInteger("action").intValue();
            if (z16) {
                this.f250169f = true;
            }
        }
        if (contentValues.containsKey("dayOfWeek")) {
            this.field_dayOfWeek = contentValues.getAsInteger("dayOfWeek").intValue();
            if (z16) {
                this.f250170g = true;
            }
        }
        if (contentValues.containsKey("hourOfDay")) {
            this.field_hourOfDay = contentValues.getAsInteger("hourOfDay").intValue();
            if (z16) {
                this.f250171h = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.f250172i = true;
            }
        }
        if (contentValues.containsKey("city")) {
            this.field_city = contentValues.getAsString("city");
            if (z16) {
                this.f250173m = true;
            }
        }
        if (contentValues.containsKey("weishang")) {
            this.field_weishang = contentValues.getAsInteger("weishang").intValue();
            if (z16) {
                this.f250174n = true;
            }
        }
        if (contentValues.containsKey(AppMeasurement.Param.TIMESTAMP)) {
            this.field_timestamp = contentValues.getAsLong(AppMeasurement.Param.TIMESTAMP).longValue();
            if (z16) {
                this.f250175o = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
