package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.google.android.gms.measurement.AppMeasurement;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class y1 extends ht4.f0 {
    public static final kt4.e A;

    /* renamed from: o, reason: collision with root package name */
    public static final lt4.i0 f253699o;

    /* renamed from: p, reason: collision with root package name */
    public static final String[] f253700p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f253701q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f253702r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f253703s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f253704t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f253705u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f253706v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f253707w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f253708x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f253709y;

    /* renamed from: z, reason: collision with root package name */
    public static final ht4.e0 f253710z;
    public int field_action;
    public int field_dayOfWeek;
    public int field_hourOfDay;
    public int field_isfrom;
    public long field_msgid;
    public String field_talker;
    public long field_timestamp;
    public int field_type;

    /* renamed from: d, reason: collision with root package name */
    public boolean f253711d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f253712e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f253713f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f253714g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f253715h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f253716i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f253717m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f253718n = true;

    static {
        lt4.i0 i0Var = new lt4.i0("ChattingEvent");
        f253699o = i0Var;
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
        f253700p = new String[0];
        f253701q = -881080743;
        f253702r = 104192092;
        f253703s = -1179549740;
        f253704t = -1422950858;
        f253705u = -730552025;
        f253706v = 985252545;
        f253707w = 3575610;
        f253708x = 55126294;
        f253709y = 108705909;
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[8];
        String[] strArr = new String[9];
        e0Var.f264827c = strArr;
        strArr[0] = "talker";
        e0Var.f264828d.put("talker", "TEXT");
        e0Var.f264827c[1] = "msgid";
        e0Var.f264828d.put("msgid", "LONG");
        e0Var.f264827c[2] = "isfrom";
        e0Var.f264828d.put("isfrom", "INTEGER");
        e0Var.f264827c[3] = "action";
        e0Var.f264828d.put("action", "INTEGER");
        e0Var.f264827c[4] = "dayOfWeek";
        e0Var.f264828d.put("dayOfWeek", "INTEGER");
        e0Var.f264827c[5] = "hourOfDay";
        e0Var.f264828d.put("hourOfDay", "INTEGER");
        e0Var.f264827c[6] = "type";
        e0Var.f264828d.put("type", "INTEGER");
        e0Var.f264827c[7] = AppMeasurement.Param.TIMESTAMP;
        e0Var.f264828d.put(AppMeasurement.Param.TIMESTAMP, "LONG");
        e0Var.f264827c[8] = "rowid";
        e0Var.f264829e = " talker TEXT,  msgid LONG,  isfrom INTEGER,  action INTEGER,  dayOfWeek INTEGER,  hourOfDay INTEGER,  type INTEGER,  timestamp LONG";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        f253710z = e0Var;
        A = new kt4.e();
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
            if (f253701q == iHashCode) {
                try {
                    this.field_talker = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChattingEvent", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253702r == iHashCode) {
                try {
                    this.field_msgid = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChattingEvent", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253703s == iHashCode) {
                try {
                    this.field_isfrom = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChattingEvent", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253704t == iHashCode) {
                try {
                    this.field_action = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChattingEvent", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253705u == iHashCode) {
                try {
                    this.field_dayOfWeek = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChattingEvent", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253706v == iHashCode) {
                try {
                    this.field_hourOfDay = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChattingEvent", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253707w == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChattingEvent", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253708x == iHashCode) {
                try {
                    this.field_timestamp = cursor.getLong(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChattingEvent", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253709y == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f253711d) {
            contentValues.put("talker", this.field_talker);
        }
        if (this.f253712e) {
            contentValues.put("msgid", Long.valueOf(this.field_msgid));
        }
        if (this.f253713f) {
            contentValues.put("isfrom", Integer.valueOf(this.field_isfrom));
        }
        if (this.f253714g) {
            contentValues.put("action", Integer.valueOf(this.field_action));
        }
        if (this.f253715h) {
            contentValues.put("dayOfWeek", Integer.valueOf(this.field_dayOfWeek));
        }
        if (this.f253716i) {
            contentValues.put("hourOfDay", Integer.valueOf(this.field_hourOfDay));
        }
        if (this.f253717m) {
            contentValues.put("type", Integer.valueOf(this.field_type));
        }
        if (this.f253718n) {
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseChattingEvent", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS ChattingEvent ( ");
        ht4.e0 e0Var = f253710z;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f253700p) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseChattingEvent", "createTableSql %s", str2);
            i0Var.i("ChattingEvent", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "ChattingEvent", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseChattingEvent", "updateTableSql %s", str3);
            i0Var.i("ChattingEvent", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseChattingEvent", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f253710z;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return A;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253699o;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253699o.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("talker")) {
            this.field_talker = contentValues.getAsString("talker");
            if (z16) {
                this.f253711d = true;
            }
        }
        if (contentValues.containsKey("msgid")) {
            this.field_msgid = contentValues.getAsLong("msgid").longValue();
            if (z16) {
                this.f253712e = true;
            }
        }
        if (contentValues.containsKey("isfrom")) {
            this.field_isfrom = contentValues.getAsInteger("isfrom").intValue();
            if (z16) {
                this.f253713f = true;
            }
        }
        if (contentValues.containsKey("action")) {
            this.field_action = contentValues.getAsInteger("action").intValue();
            if (z16) {
                this.f253714g = true;
            }
        }
        if (contentValues.containsKey("dayOfWeek")) {
            this.field_dayOfWeek = contentValues.getAsInteger("dayOfWeek").intValue();
            if (z16) {
                this.f253715h = true;
            }
        }
        if (contentValues.containsKey("hourOfDay")) {
            this.field_hourOfDay = contentValues.getAsInteger("hourOfDay").intValue();
            if (z16) {
                this.f253716i = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.f253717m = true;
            }
        }
        if (contentValues.containsKey(AppMeasurement.Param.TIMESTAMP)) {
            this.field_timestamp = contentValues.getAsLong(AppMeasurement.Param.TIMESTAMP).longValue();
            if (z16) {
                this.f253718n = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
