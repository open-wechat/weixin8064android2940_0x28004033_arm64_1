package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class g6 extends ht4.f0 {

    /* renamed from: m */
    public static final lt4.i0 f249650m;

    /* renamed from: n */
    public static final String[] f249651n;

    /* renamed from: o */
    public static final int f249652o;

    /* renamed from: p */
    public static final int f249653p;

    /* renamed from: q */
    public static final int f249654q;

    /* renamed from: r */
    public static final int f249655r;

    /* renamed from: s */
    public static final int f249656s;

    /* renamed from: t */
    public static final int f249657t;

    /* renamed from: u */
    public static final int f249658u;

    /* renamed from: v */
    public static final ht4.e0 f249659v;

    /* renamed from: w */
    public static final kt4.e f249660w;
    public String field_deviceId;
    public int field_deviceType;
    public String field_iconUrl;
    public String field_nickName;
    public int field_productType;
    public String field_supportMsgTypeList;

    /* renamed from: d */
    public boolean f249661d = true;

    /* renamed from: e */
    public boolean f249662e = true;

    /* renamed from: f */
    public boolean f249663f = true;

    /* renamed from: g */
    public boolean f249664g = true;

    /* renamed from: h */
    public boolean f249665h = true;

    /* renamed from: i */
    public boolean f249666i = true;

    static {
        lt4.i0 i0Var = new lt4.i0("HardIotDeviceInfo");
        f249650m = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f249651n = new String[0];
        f249652o = 1109191185;
        f249653p = 781190832;
        f249654q = 69737614;
        f249655r = 1638765110;
        f249656s = -707526070;
        f249657t = -1491615543;
        f249658u = 108705909;
        f249659v = initAutoDBInfo(g6.class);
        f249660w = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[6];
        String[] strArr = new String[7];
        e0Var.f264827c = strArr;
        strArr[0] = "deviceId";
        e0Var.f264828d.put("deviceId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "deviceId";
        e0Var.f264827c[1] = "deviceType";
        e0Var.f264828d.put("deviceType", "INTEGER");
        e0Var.f264827c[2] = "nickName";
        e0Var.f264828d.put("nickName", "TEXT");
        e0Var.f264827c[3] = "iconUrl";
        e0Var.f264828d.put("iconUrl", "TEXT");
        e0Var.f264827c[4] = "supportMsgTypeList";
        e0Var.f264828d.put("supportMsgTypeList", "TEXT");
        e0Var.f264827c[5] = "productType";
        e0Var.f264828d.put("productType", "INTEGER");
        e0Var.f264827c[6] = "rowid";
        e0Var.f264829e = " deviceId TEXT PRIMARY KEY ,  deviceType INTEGER,  nickName TEXT,  iconUrl TEXT,  supportMsgTypeList TEXT,  productType INTEGER";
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
            if (f249652o == iHashCode) {
                try {
                    this.field_deviceId = cursor.getString(i16);
                    this.f249661d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardIotDeviceInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249653p == iHashCode) {
                try {
                    this.field_deviceType = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardIotDeviceInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249654q == iHashCode) {
                try {
                    this.field_nickName = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardIotDeviceInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249655r == iHashCode) {
                try {
                    this.field_iconUrl = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardIotDeviceInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249656s == iHashCode) {
                try {
                    this.field_supportMsgTypeList = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardIotDeviceInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249657t == iHashCode) {
                try {
                    this.field_productType = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardIotDeviceInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249658u == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249661d) {
            contentValues.put("deviceId", this.field_deviceId);
        }
        if (this.f249662e) {
            contentValues.put("deviceType", Integer.valueOf(this.field_deviceType));
        }
        if (this.f249663f) {
            contentValues.put("nickName", this.field_nickName);
        }
        if (this.f249664g) {
            contentValues.put("iconUrl", this.field_iconUrl);
        }
        if (this.f249665h) {
            contentValues.put("supportMsgTypeList", this.field_supportMsgTypeList);
        }
        if (this.f249666i) {
            contentValues.put("productType", Integer.valueOf(this.field_productType));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseHardIotDeviceInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS HardIotDeviceInfo ( ");
        ht4.e0 e0Var = f249659v;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249651n) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseHardIotDeviceInfo", "createTableSql %s", str2);
            i0Var.i("HardIotDeviceInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "HardIotDeviceInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseHardIotDeviceInfo", "updateTableSql %s", str3);
            i0Var.i("HardIotDeviceInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseHardIotDeviceInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f249659v;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f249660w;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_deviceId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249650m;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249650m.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("deviceId")) {
            this.field_deviceId = contentValues.getAsString("deviceId");
            if (z16) {
                this.f249661d = true;
            }
        }
        if (contentValues.containsKey("deviceType")) {
            this.field_deviceType = contentValues.getAsInteger("deviceType").intValue();
            if (z16) {
                this.f249662e = true;
            }
        }
        if (contentValues.containsKey("nickName")) {
            this.field_nickName = contentValues.getAsString("nickName");
            if (z16) {
                this.f249663f = true;
            }
        }
        if (contentValues.containsKey("iconUrl")) {
            this.field_iconUrl = contentValues.getAsString("iconUrl");
            if (z16) {
                this.f249664g = true;
            }
        }
        if (contentValues.containsKey("supportMsgTypeList")) {
            this.field_supportMsgTypeList = contentValues.getAsString("supportMsgTypeList");
            if (z16) {
                this.f249665h = true;
            }
        }
        if (contentValues.containsKey("productType")) {
            this.field_productType = contentValues.getAsInteger("productType").intValue();
            if (z16) {
                this.f249666i = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
