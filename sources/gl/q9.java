package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class q9 extends ht4.f0 {

    /* renamed from: i */
    public static final lt4.i0 f252060i;

    /* renamed from: m */
    public static final String[] f252061m;

    /* renamed from: n */
    public static final int f252062n;

    /* renamed from: o */
    public static final int f252063o;

    /* renamed from: p */
    public static final int f252064p;

    /* renamed from: q */
    public static final int f252065q;

    /* renamed from: r */
    public static final int f252066r;

    /* renamed from: s */
    public static final int f252067s;

    /* renamed from: t */
    public static final ht4.e0 f252068t;

    /* renamed from: u */
    public static final kt4.e f252069u;
    public long field_createtime;
    public String field_devicetype;
    public String field_name;
    public boolean field_online;
    public String field_uid;

    /* renamed from: d */
    public boolean f252070d = true;

    /* renamed from: e */
    public boolean f252071e = true;

    /* renamed from: f */
    public boolean f252072f = true;

    /* renamed from: g */
    public boolean f252073g = true;

    /* renamed from: h */
    public boolean f252074h = true;

    static {
        lt4.i0 i0Var = new lt4.i0("SafeDeviceInfo");
        f252060i = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252061m = new String[0];
        f252062n = 115792;
        f252063o = 3373707;
        f252064p = 782144144;
        f252065q = 1370166729;
        f252066r = -1012222381;
        f252067s = 108705909;
        f252068t = initAutoDBInfo(q9.class);
        f252069u = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[5];
        String[] strArr = new String[6];
        e0Var.f264827c = strArr;
        strArr[0] = "uid";
        e0Var.f264828d.put("uid", "TEXT default ''  PRIMARY KEY ");
        e0Var.f264826b = "uid";
        e0Var.f264827c[1] = TPReportKeys.PlayerStep.PLAYER_TRACK_NAME;
        e0Var.f264828d.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "TEXT default '' ");
        e0Var.f264827c[2] = "devicetype";
        e0Var.f264828d.put("devicetype", "TEXT default '' ");
        e0Var.f264827c[3] = "createtime";
        e0Var.f264828d.put("createtime", "LONG default '0' ");
        e0Var.f264827c[4] = TPReportKeys.Common.COMMON_ONLINE;
        e0Var.f264828d.put(TPReportKeys.Common.COMMON_ONLINE, "INTEGER default 'false' ");
        e0Var.f264827c[5] = "rowid";
        e0Var.f264829e = " uid TEXT default ''  PRIMARY KEY ,  name TEXT default '' ,  devicetype TEXT default '' ,  createtime LONG default '0' ,  online INTEGER default 'false' ";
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
            if (f252062n == iHashCode) {
                try {
                    this.field_uid = cursor.getString(i16);
                    this.f252070d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSafeDeviceInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252063o == iHashCode) {
                try {
                    this.field_name = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSafeDeviceInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252064p == iHashCode) {
                try {
                    this.field_devicetype = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSafeDeviceInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252065q == iHashCode) {
                try {
                    this.field_createtime = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSafeDeviceInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252066r == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_online = z16;
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSafeDeviceInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252067s == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.field_uid == null) {
            this.field_uid = "";
        }
        if (this.f252070d) {
            contentValues.put("uid", this.field_uid);
        }
        if (this.field_name == null) {
            this.field_name = "";
        }
        if (this.f252071e) {
            contentValues.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, this.field_name);
        }
        if (this.field_devicetype == null) {
            this.field_devicetype = "";
        }
        if (this.f252072f) {
            contentValues.put("devicetype", this.field_devicetype);
        }
        if (this.f252073g) {
            contentValues.put("createtime", Long.valueOf(this.field_createtime));
        }
        if (this.f252074h) {
            if (this.field_online) {
                contentValues.put(TPReportKeys.Common.COMMON_ONLINE, (Integer) 1);
            } else {
                contentValues.put(TPReportKeys.Common.COMMON_ONLINE, (Integer) 0);
            }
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseSafeDeviceInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS SafeDeviceInfo ( ");
        ht4.e0 e0Var = f252068t;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252061m) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSafeDeviceInfo", "createTableSql %s", str2);
            i0Var.i("SafeDeviceInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "SafeDeviceInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSafeDeviceInfo", "updateTableSql %s", str3);
            i0Var.i("SafeDeviceInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSafeDeviceInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f252068t;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f252069u;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_uid;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252060i;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252060i.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("uid")) {
            this.field_uid = contentValues.getAsString("uid");
            if (z16) {
                this.f252070d = true;
            }
        }
        if (contentValues.containsKey(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME)) {
            this.field_name = contentValues.getAsString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
            if (z16) {
                this.f252071e = true;
            }
        }
        if (contentValues.containsKey("devicetype")) {
            this.field_devicetype = contentValues.getAsString("devicetype");
            if (z16) {
                this.f252072f = true;
            }
        }
        if (contentValues.containsKey("createtime")) {
            this.field_createtime = contentValues.getAsLong("createtime").longValue();
            if (z16) {
                this.f252073g = true;
            }
        }
        if (contentValues.containsKey(TPReportKeys.Common.COMMON_ONLINE)) {
            this.field_online = contentValues.getAsInteger(TPReportKeys.Common.COMMON_ONLINE).intValue() != 0;
            if (z16) {
                this.f252074h = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
