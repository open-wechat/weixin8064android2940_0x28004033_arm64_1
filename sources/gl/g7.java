package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.google.android.gms.measurement.AppMeasurement;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class g7 extends ht4.f0 {

    /* renamed from: i */
    public static final lt4.i0 f249667i;

    /* renamed from: m */
    public static final String[] f249668m;

    /* renamed from: n */
    public static final int f249669n;

    /* renamed from: o */
    public static final int f249670o;

    /* renamed from: p */
    public static final int f249671p;

    /* renamed from: q */
    public static final int f249672q;

    /* renamed from: r */
    public static final int f249673r;

    /* renamed from: s */
    public static final int f249674s;

    /* renamed from: t */
    public static final ht4.e0 f249675t;

    /* renamed from: u */
    public static final kt4.e f249676u;
    public int field_action;
    public int field_dayOfWeek;
    public int field_hasDisturbance;
    public int field_hourOfDay;
    public long field_timestamp;

    /* renamed from: d */
    public boolean f249677d = true;

    /* renamed from: e */
    public boolean f249678e = true;

    /* renamed from: f */
    public boolean f249679f = true;

    /* renamed from: g */
    public boolean f249680g = true;

    /* renamed from: h */
    public boolean f249681h = true;

    static {
        lt4.i0 i0Var = new lt4.i0("LiveHomeNoRedDotEvent");
        f249667i = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f249668m = new String[0];
        f249669n = -142210860;
        f249670o = -1422950858;
        f249671p = -730552025;
        f249672q = 985252545;
        f249673r = 55126294;
        f249674s = 108705909;
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[5];
        String[] strArr = new String[6];
        e0Var.f264827c = strArr;
        strArr[0] = "hasDisturbance";
        e0Var.f264828d.put("hasDisturbance", "INTEGER");
        e0Var.f264827c[1] = "action";
        e0Var.f264828d.put("action", "INTEGER");
        e0Var.f264827c[2] = "dayOfWeek";
        e0Var.f264828d.put("dayOfWeek", "INTEGER");
        e0Var.f264827c[3] = "hourOfDay";
        e0Var.f264828d.put("hourOfDay", "INTEGER");
        e0Var.f264827c[4] = AppMeasurement.Param.TIMESTAMP;
        e0Var.f264828d.put(AppMeasurement.Param.TIMESTAMP, "LONG");
        e0Var.f264827c[5] = "rowid";
        e0Var.f264829e = " hasDisturbance INTEGER,  action INTEGER,  dayOfWeek INTEGER,  hourOfDay INTEGER,  timestamp LONG";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        f249675t = e0Var;
        f249676u = new kt4.e();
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
            if (f249669n == iHashCode) {
                try {
                    this.field_hasDisturbance = cursor.getInt(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLiveHomeNoRedDotEvent", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249670o == iHashCode) {
                try {
                    this.field_action = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLiveHomeNoRedDotEvent", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249671p == iHashCode) {
                try {
                    this.field_dayOfWeek = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLiveHomeNoRedDotEvent", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249672q == iHashCode) {
                try {
                    this.field_hourOfDay = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLiveHomeNoRedDotEvent", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249673r == iHashCode) {
                try {
                    this.field_timestamp = cursor.getLong(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLiveHomeNoRedDotEvent", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249674s == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249677d) {
            contentValues.put("hasDisturbance", Integer.valueOf(this.field_hasDisturbance));
        }
        if (this.f249678e) {
            contentValues.put("action", Integer.valueOf(this.field_action));
        }
        if (this.f249679f) {
            contentValues.put("dayOfWeek", Integer.valueOf(this.field_dayOfWeek));
        }
        if (this.f249680g) {
            contentValues.put("hourOfDay", Integer.valueOf(this.field_hourOfDay));
        }
        if (this.f249681h) {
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseLiveHomeNoRedDotEvent", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS LiveHomeNoRedDotEvent ( ");
        ht4.e0 e0Var = f249675t;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249668m) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLiveHomeNoRedDotEvent", "createTableSql %s", str2);
            i0Var.i("LiveHomeNoRedDotEvent", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "LiveHomeNoRedDotEvent", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLiveHomeNoRedDotEvent", "updateTableSql %s", str3);
            i0Var.i("LiveHomeNoRedDotEvent", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLiveHomeNoRedDotEvent", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f249675t;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f249676u;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249667i;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249667i.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("hasDisturbance")) {
            this.field_hasDisturbance = contentValues.getAsInteger("hasDisturbance").intValue();
            if (z16) {
                this.f249677d = true;
            }
        }
        if (contentValues.containsKey("action")) {
            this.field_action = contentValues.getAsInteger("action").intValue();
            if (z16) {
                this.f249678e = true;
            }
        }
        if (contentValues.containsKey("dayOfWeek")) {
            this.field_dayOfWeek = contentValues.getAsInteger("dayOfWeek").intValue();
            if (z16) {
                this.f249679f = true;
            }
        }
        if (contentValues.containsKey("hourOfDay")) {
            this.field_hourOfDay = contentValues.getAsInteger("hourOfDay").intValue();
            if (z16) {
                this.f249680g = true;
            }
        }
        if (contentValues.containsKey(AppMeasurement.Param.TIMESTAMP)) {
            this.field_timestamp = contentValues.getAsLong(AppMeasurement.Param.TIMESTAMP).longValue();
            if (z16) {
                this.f249681h = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
