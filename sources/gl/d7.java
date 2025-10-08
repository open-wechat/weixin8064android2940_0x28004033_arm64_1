package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.LinkedList;
import wq4.fv3;
import wq4.hy;
import wq4.i07;
import wq4.iq4;

/* loaded from: classes8.dex */
public class d7 extends ht4.f0 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final int D;
    public static final int E;
    public static final ht4.e0 F;
    public static final kt4.e G;

    /* renamed from: r */
    public static final lt4.i0 f248933r;

    /* renamed from: s */
    public static final String[] f248934s;

    /* renamed from: t */
    public static final int f248935t;

    /* renamed from: u */
    public static final int f248936u;

    /* renamed from: v */
    public static final int f248937v;

    /* renamed from: w */
    public static final int f248938w;

    /* renamed from: x */
    public static final int f248939x;

    /* renamed from: y */
    public static final int f248940y;

    /* renamed from: z */
    public static final int f248941z;
    public wq4.t1 field_actionsheetInfo;
    public String field_appId;
    public int field_appIdHash;
    public long field_expiredAtTimestampSeconds;
    public i07 field_hostInfo;
    public hy field_jsapiInfo;
    public fv3 field_launchAction;
    public String field_opConfig;
    public String field_openId;
    public iq4 field_operationInfo;
    public boolean field_showThirdBusiTips;

    /* renamed from: d */
    public boolean f248942d = true;

    /* renamed from: e */
    public boolean f248943e = true;

    /* renamed from: f */
    public boolean f248944f = true;

    /* renamed from: g */
    public boolean f248945g = true;

    /* renamed from: h */
    public boolean f248946h = true;

    /* renamed from: i */
    public boolean f248947i = true;

    /* renamed from: m */
    public boolean f248948m = true;

    /* renamed from: n */
    public boolean f248949n = true;

    /* renamed from: o */
    public boolean f248950o = true;

    /* renamed from: p */
    public boolean f248951p = true;

    /* renamed from: q */
    public boolean f248952q = true;

    static {
        lt4.i0 i0Var = new lt4.i0("LaunchWxaAppRespTable");
        f248933r = i0Var;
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
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f248934s = new String[0];
        f248935t = 1197524554;
        f248936u = 93028124;
        f248937v = 583187401;
        f248938w = -557656961;
        f248939x = -300893578;
        f248940y = -2033677001;
        f248941z = 91660981;
        A = -1476341629;
        B = -1033321759;
        C = -1010580219;
        D = -1146722485;
        E = 108705909;
        F = initAutoDBInfo(d7.class);
        G = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[11];
        String[] strArr = new String[12];
        e0Var.f264827c = strArr;
        strArr[0] = "appIdHash";
        e0Var.f264828d.put("appIdHash", "INTEGER PRIMARY KEY ");
        e0Var.f264826b = "appIdHash";
        e0Var.f264827c[1] = "appId";
        e0Var.f264828d.put("appId", "TEXT");
        e0Var.f264827c[2] = "launchAction";
        e0Var.f264828d.put("launchAction", "BLOB");
        e0Var.f264827c[3] = "jsapiInfo";
        e0Var.f264828d.put("jsapiInfo", "BLOB");
        e0Var.f264827c[4] = "hostInfo";
        e0Var.f264828d.put("hostInfo", "BLOB");
        e0Var.f264827c[5] = "actionsheetInfo";
        e0Var.f264828d.put("actionsheetInfo", "BLOB");
        e0Var.f264827c[6] = "operationInfo";
        e0Var.f264828d.put("operationInfo", "BLOB");
        e0Var.f264827c[7] = "opConfig";
        e0Var.f264828d.put("opConfig", "TEXT");
        e0Var.f264827c[8] = "expiredAtTimestampSeconds";
        e0Var.f264828d.put("expiredAtTimestampSeconds", "LONG");
        e0Var.f264827c[9] = "openId";
        e0Var.f264828d.put("openId", "TEXT");
        e0Var.f264827c[10] = "showThirdBusiTips";
        e0Var.f264828d.put("showThirdBusiTips", "INTEGER default 'false' ");
        e0Var.f264827c[11] = "rowid";
        e0Var.f264829e = " appIdHash INTEGER PRIMARY KEY ,  appId TEXT,  launchAction BLOB,  jsapiInfo BLOB,  hostInfo BLOB,  actionsheetInfo BLOB,  operationInfo BLOB,  opConfig TEXT,  expiredAtTimestampSeconds LONG,  openId TEXT,  showThirdBusiTips INTEGER default 'false' ";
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
            if (f248935t == iHashCode) {
                try {
                    this.field_appIdHash = cursor.getInt(i16);
                    this.f248942d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLaunchWxaAppRespTable", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248936u == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLaunchWxaAppRespTable", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248937v == iHashCode) {
                try {
                    byte[] blob = cursor.getBlob(i16);
                    if (blob != null && blob.length > 0) {
                        this.field_launchAction = (fv3) new fv3().parseFrom(blob);
                    }
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLaunchWxaAppRespTable", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248938w == iHashCode) {
                try {
                    byte[] blob2 = cursor.getBlob(i16);
                    if (blob2 != null && blob2.length > 0) {
                        this.field_jsapiInfo = (hy) new hy().parseFrom(blob2);
                    }
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLaunchWxaAppRespTable", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248939x == iHashCode) {
                try {
                    byte[] blob3 = cursor.getBlob(i16);
                    if (blob3 != null && blob3.length > 0) {
                        this.field_hostInfo = (i07) new i07().parseFrom(blob3);
                    }
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLaunchWxaAppRespTable", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248940y == iHashCode) {
                try {
                    byte[] blob4 = cursor.getBlob(i16);
                    if (blob4 != null && blob4.length > 0) {
                        this.field_actionsheetInfo = (wq4.t1) new wq4.t1().parseFrom(blob4);
                    }
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLaunchWxaAppRespTable", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248941z == iHashCode) {
                try {
                    byte[] blob5 = cursor.getBlob(i16);
                    if (blob5 != null && blob5.length > 0) {
                        this.field_operationInfo = (iq4) new iq4().parseFrom(blob5);
                    }
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLaunchWxaAppRespTable", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_opConfig = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLaunchWxaAppRespTable", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_expiredAtTimestampSeconds = cursor.getLong(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLaunchWxaAppRespTable", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_openId = cursor.getString(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLaunchWxaAppRespTable", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_showThirdBusiTips = z16;
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLaunchWxaAppRespTable", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f248942d) {
            contentValues.put("appIdHash", Integer.valueOf(this.field_appIdHash));
        }
        if (this.f248943e) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.f248944f) {
            fv3 fv3Var = this.field_launchAction;
            if (fv3Var != null) {
                try {
                    contentValues.put("launchAction", fv3Var.toByteArray());
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseLaunchWxaAppRespTable", e16.getMessage(), null);
                }
            } else {
                contentValues.put("launchAction", (byte[]) null);
            }
        }
        if (this.f248945g) {
            hy hyVar = this.field_jsapiInfo;
            if (hyVar != null) {
                try {
                    contentValues.put("jsapiInfo", hyVar.toByteArray());
                } catch (IOException e17) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseLaunchWxaAppRespTable", e17.getMessage(), null);
                }
            } else {
                contentValues.put("jsapiInfo", (byte[]) null);
            }
        }
        if (this.f248946h) {
            i07 i07Var = this.field_hostInfo;
            if (i07Var != null) {
                try {
                    contentValues.put("hostInfo", i07Var.toByteArray());
                } catch (IOException e18) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseLaunchWxaAppRespTable", e18.getMessage(), null);
                }
            } else {
                contentValues.put("hostInfo", (byte[]) null);
            }
        }
        if (this.f248947i) {
            wq4.t1 t1Var = this.field_actionsheetInfo;
            if (t1Var != null) {
                try {
                    contentValues.put("actionsheetInfo", t1Var.toByteArray());
                } catch (IOException e19) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseLaunchWxaAppRespTable", e19.getMessage(), null);
                }
            } else {
                contentValues.put("actionsheetInfo", (byte[]) null);
            }
        }
        if (this.f248948m) {
            iq4 iq4Var = this.field_operationInfo;
            if (iq4Var != null) {
                try {
                    contentValues.put("operationInfo", iq4Var.toByteArray());
                } catch (IOException e26) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseLaunchWxaAppRespTable", e26.getMessage(), null);
                }
            } else {
                contentValues.put("operationInfo", (byte[]) null);
            }
        }
        if (this.f248949n) {
            contentValues.put("opConfig", this.field_opConfig);
        }
        if (this.f248950o) {
            contentValues.put("expiredAtTimestampSeconds", Long.valueOf(this.field_expiredAtTimestampSeconds));
        }
        if (this.f248951p) {
            contentValues.put("openId", this.field_openId);
        }
        if (this.f248952q) {
            if (this.field_showThirdBusiTips) {
                contentValues.put("showThirdBusiTips", (Integer) 1);
            } else {
                contentValues.put("showThirdBusiTips", (Integer) 0);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseLaunchWxaAppRespTable", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS LaunchWxaAppRespTable ( ");
        ht4.e0 e0Var = F;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f248934s) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLaunchWxaAppRespTable", "createTableSql %s", str2);
            i0Var.i("LaunchWxaAppRespTable", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "LaunchWxaAppRespTable", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLaunchWxaAppRespTable", "updateTableSql %s", str3);
            i0Var.i("LaunchWxaAppRespTable", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLaunchWxaAppRespTable", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return F;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return G;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Integer.valueOf(this.field_appIdHash);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f248933r;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f248933r.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("appIdHash")) {
            this.field_appIdHash = contentValues.getAsInteger("appIdHash").intValue();
            if (z16) {
                this.f248942d = true;
            }
        }
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f248943e = true;
            }
        }
        if (contentValues.containsKey("launchAction")) {
            try {
                byte[] asByteArray = contentValues.getAsByteArray("launchAction");
                if (asByteArray != null && asByteArray.length > 0) {
                    this.field_launchAction = (fv3) new fv3().parseFrom(asByteArray);
                    if (z16) {
                        this.f248944f = true;
                    }
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseLaunchWxaAppRespTable", e16.getMessage(), null);
            }
        }
        if (contentValues.containsKey("jsapiInfo")) {
            try {
                byte[] asByteArray2 = contentValues.getAsByteArray("jsapiInfo");
                if (asByteArray2 != null && asByteArray2.length > 0) {
                    this.field_jsapiInfo = (hy) new hy().parseFrom(asByteArray2);
                    if (z16) {
                        this.f248945g = true;
                    }
                }
            } catch (IOException e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseLaunchWxaAppRespTable", e17.getMessage(), null);
            }
        }
        if (contentValues.containsKey("hostInfo")) {
            try {
                byte[] asByteArray3 = contentValues.getAsByteArray("hostInfo");
                if (asByteArray3 != null && asByteArray3.length > 0) {
                    this.field_hostInfo = (i07) new i07().parseFrom(asByteArray3);
                    if (z16) {
                        this.f248946h = true;
                    }
                }
            } catch (IOException e18) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseLaunchWxaAppRespTable", e18.getMessage(), null);
            }
        }
        if (contentValues.containsKey("actionsheetInfo")) {
            try {
                byte[] asByteArray4 = contentValues.getAsByteArray("actionsheetInfo");
                if (asByteArray4 != null && asByteArray4.length > 0) {
                    this.field_actionsheetInfo = (wq4.t1) new wq4.t1().parseFrom(asByteArray4);
                    if (z16) {
                        this.f248947i = true;
                    }
                }
            } catch (IOException e19) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseLaunchWxaAppRespTable", e19.getMessage(), null);
            }
        }
        if (contentValues.containsKey("operationInfo")) {
            try {
                byte[] asByteArray5 = contentValues.getAsByteArray("operationInfo");
                if (asByteArray5 != null && asByteArray5.length > 0) {
                    this.field_operationInfo = (iq4) new iq4().parseFrom(asByteArray5);
                    if (z16) {
                        this.f248948m = true;
                    }
                }
            } catch (IOException e26) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseLaunchWxaAppRespTable", e26.getMessage(), null);
            }
        }
        if (contentValues.containsKey("opConfig")) {
            this.field_opConfig = contentValues.getAsString("opConfig");
            if (z16) {
                this.f248949n = true;
            }
        }
        if (contentValues.containsKey("expiredAtTimestampSeconds")) {
            this.field_expiredAtTimestampSeconds = contentValues.getAsLong("expiredAtTimestampSeconds").longValue();
            if (z16) {
                this.f248950o = true;
            }
        }
        if (contentValues.containsKey("openId")) {
            this.field_openId = contentValues.getAsString("openId");
            if (z16) {
                this.f248951p = true;
            }
        }
        if (contentValues.containsKey("showThirdBusiTips")) {
            this.field_showThirdBusiTips = contentValues.getAsInteger("showThirdBusiTips").intValue() != 0;
            if (z16) {
                this.f248952q = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
