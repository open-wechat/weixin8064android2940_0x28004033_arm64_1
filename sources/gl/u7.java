package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class u7 extends ht4.f0 {

    /* renamed from: n */
    public static final lt4.i0 f252896n;

    /* renamed from: o */
    public static final String[] f252897o;

    /* renamed from: p */
    public static final int f252898p;

    /* renamed from: q */
    public static final int f252899q;

    /* renamed from: r */
    public static final int f252900r;

    /* renamed from: s */
    public static final int f252901s;

    /* renamed from: t */
    public static final int f252902t;

    /* renamed from: u */
    public static final int f252903u;

    /* renamed from: v */
    public static final int f252904v;

    /* renamed from: w */
    public static final int f252905w;

    /* renamed from: x */
    public static final ht4.e0 f252906x;

    /* renamed from: y */
    public static final kt4.e f252907y;
    public String field_appId;
    public String field_bluetoothDeviceId;
    public String field_entryPackage;
    public boolean field_isBlocked;
    public long field_updateTime;
    public int field_versionType;
    public String field_wechatToken;

    /* renamed from: d */
    public boolean f252908d = true;

    /* renamed from: e */
    public boolean f252909e = true;

    /* renamed from: f */
    public boolean f252910f = true;

    /* renamed from: g */
    public boolean f252911g = true;

    /* renamed from: h */
    public boolean f252912h = true;

    /* renamed from: i */
    public boolean f252913i = true;

    /* renamed from: m */
    public boolean f252914m = true;

    static {
        lt4.i0 i0Var = new lt4.i0("MonitoredBluetoothDeviceInfoV2");
        f252896n = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252897o = new String[0];
        f252898p = 93028124;
        f252899q = 1676903135;
        f252900r = -147044749;
        f252901s = 689108018;
        f252902t = 128434036;
        f252903u = -295931082;
        f252904v = -601216670;
        f252905w = 108705909;
        f252906x = initAutoDBInfo(u7.class);
        f252907y = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[7];
        String[] strArr = new String[8];
        e0Var.f264827c = strArr;
        strArr[0] = "appId";
        e0Var.f264828d.put("appId", "TEXT");
        e0Var.f264827c[1] = "bluetoothDeviceId";
        e0Var.f264828d.put("bluetoothDeviceId", "TEXT");
        e0Var.f264827c[2] = "wechatToken";
        e0Var.f264828d.put("wechatToken", "TEXT");
        e0Var.f264827c[3] = "versionType";
        e0Var.f264828d.put("versionType", "INTEGER");
        e0Var.f264827c[4] = "entryPackage";
        e0Var.f264828d.put("entryPackage", "TEXT");
        e0Var.f264827c[5] = d4.COL_UPDATETIME;
        e0Var.f264828d.put(d4.COL_UPDATETIME, "LONG");
        e0Var.f264827c[6] = "isBlocked";
        e0Var.f264828d.put("isBlocked", "INTEGER default 'false' ");
        e0Var.f264827c[7] = "rowid";
        e0Var.f264829e = " appId TEXT,  bluetoothDeviceId TEXT,  wechatToken TEXT,  versionType INTEGER,  entryPackage TEXT,  updateTime LONG,  isBlocked INTEGER default 'false' ";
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
            if (f252898p == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMonitoredBluetoothDeviceInfoV2", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252899q == iHashCode) {
                try {
                    this.field_bluetoothDeviceId = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMonitoredBluetoothDeviceInfoV2", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252900r == iHashCode) {
                try {
                    this.field_wechatToken = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMonitoredBluetoothDeviceInfoV2", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252901s == iHashCode) {
                try {
                    this.field_versionType = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMonitoredBluetoothDeviceInfoV2", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252902t == iHashCode) {
                try {
                    this.field_entryPackage = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMonitoredBluetoothDeviceInfoV2", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252903u == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMonitoredBluetoothDeviceInfoV2", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252904v == iHashCode) {
                try {
                    this.field_isBlocked = cursor.getInt(i16) != 0;
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMonitoredBluetoothDeviceInfoV2", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252905w == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252908d) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.f252909e) {
            contentValues.put("bluetoothDeviceId", this.field_bluetoothDeviceId);
        }
        if (this.f252910f) {
            contentValues.put("wechatToken", this.field_wechatToken);
        }
        if (this.f252911g) {
            contentValues.put("versionType", Integer.valueOf(this.field_versionType));
        }
        if (this.f252912h) {
            contentValues.put("entryPackage", this.field_entryPackage);
        }
        if (this.f252913i) {
            contentValues.put(d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
        }
        if (this.f252914m) {
            if (this.field_isBlocked) {
                contentValues.put("isBlocked", (Integer) 1);
            } else {
                contentValues.put("isBlocked", (Integer) 0);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseMonitoredBluetoothDeviceInfoV2", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS MonitoredBluetoothDeviceInfoV2 ( ");
        ht4.e0 e0Var = f252906x;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252897o) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseMonitoredBluetoothDeviceInfoV2", "createTableSql %s", str2);
            i0Var.i("MonitoredBluetoothDeviceInfoV2", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "MonitoredBluetoothDeviceInfoV2", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseMonitoredBluetoothDeviceInfoV2", "updateTableSql %s", str3);
            i0Var.i("MonitoredBluetoothDeviceInfoV2", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseMonitoredBluetoothDeviceInfoV2", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f252906x;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f252907y;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252896n;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252896n.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f252908d = true;
            }
        }
        if (contentValues.containsKey("bluetoothDeviceId")) {
            this.field_bluetoothDeviceId = contentValues.getAsString("bluetoothDeviceId");
            if (z16) {
                this.f252909e = true;
            }
        }
        if (contentValues.containsKey("wechatToken")) {
            this.field_wechatToken = contentValues.getAsString("wechatToken");
            if (z16) {
                this.f252910f = true;
            }
        }
        if (contentValues.containsKey("versionType")) {
            this.field_versionType = contentValues.getAsInteger("versionType").intValue();
            if (z16) {
                this.f252911g = true;
            }
        }
        if (contentValues.containsKey("entryPackage")) {
            this.field_entryPackage = contentValues.getAsString("entryPackage");
            if (z16) {
                this.f252912h = true;
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f252913i = true;
            }
        }
        if (contentValues.containsKey("isBlocked")) {
            this.field_isBlocked = contentValues.getAsInteger("isBlocked").intValue() != 0;
            if (z16) {
                this.f252914m = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
