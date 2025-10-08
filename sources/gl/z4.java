package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class z4 extends ht4.f0 {
    public static final int A;
    public static final ht4.e0 B;
    public static final kt4.e C;

    /* renamed from: p, reason: collision with root package name */
    public static final lt4.i0 f253950p;

    /* renamed from: q, reason: collision with root package name */
    public static final String[] f253951q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f253952r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f253953s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f253954t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f253955u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f253956v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f253957w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f253958x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f253959y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f253960z;
    public long field_CreateTime;
    public String field_Description;
    public long field_ExpiredTime;
    public String field_ExtInfo;
    public String field_ForcePushId;
    public int field_Status;
    public int field_Type;
    public String field_UserIcon;
    public String field_UserName;

    /* renamed from: d, reason: collision with root package name */
    public boolean f253961d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f253962e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f253963f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f253964g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f253965h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f253966i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f253967m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f253968n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f253969o = true;

    static {
        lt4.i0 i0Var = new lt4.i0("ForceNotifyData");
        f253950p = i0Var;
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
        f253951q = new String[0];
        f253952r = 1122917504;
        f253953s = -932289015;
        f253954t = 1575353202;
        f253955u = -56677412;
        f253956v = -202169596;
        f253957w = -202022634;
        f253958x = 358154831;
        f253959y = -1808614382;
        f253960z = 2622298;
        A = 108705909;
        B = initAutoDBInfo(z4.class);
        C = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[9];
        String[] strArr = new String[10];
        e0Var.f264827c = strArr;
        strArr[0] = "ForcePushId";
        e0Var.f264828d.put("ForcePushId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "ForcePushId";
        e0Var.f264827c[1] = "CreateTime";
        e0Var.f264828d.put("CreateTime", "LONG");
        e0Var.f264827c[2] = "ExpiredTime";
        e0Var.f264828d.put("ExpiredTime", "LONG");
        e0Var.f264827c[3] = "Description";
        e0Var.f264828d.put("Description", "TEXT");
        e0Var.f264827c[4] = "UserIcon";
        e0Var.f264828d.put("UserIcon", "TEXT");
        e0Var.f264827c[5] = "UserName";
        e0Var.f264828d.put("UserName", "TEXT");
        e0Var.f264827c[6] = "ExtInfo";
        e0Var.f264828d.put("ExtInfo", "TEXT");
        e0Var.f264827c[7] = "Status";
        e0Var.f264828d.put("Status", "INTEGER default '0' ");
        e0Var.f264827c[8] = "Type";
        e0Var.f264828d.put("Type", "INTEGER default '0' ");
        e0Var.f264827c[9] = "rowid";
        e0Var.f264829e = " ForcePushId TEXT PRIMARY KEY ,  CreateTime LONG,  ExpiredTime LONG,  Description TEXT,  UserIcon TEXT,  UserName TEXT,  ExtInfo TEXT,  Status INTEGER default '0' ,  Type INTEGER default '0' ";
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
            if (f253952r == iHashCode) {
                try {
                    this.field_ForcePushId = cursor.getString(i16);
                    this.f253961d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseForceNotifyData", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253953s == iHashCode) {
                try {
                    this.field_CreateTime = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseForceNotifyData", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253954t == iHashCode) {
                try {
                    this.field_ExpiredTime = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseForceNotifyData", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253955u == iHashCode) {
                try {
                    this.field_Description = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseForceNotifyData", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253956v == iHashCode) {
                try {
                    this.field_UserIcon = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseForceNotifyData", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253957w == iHashCode) {
                try {
                    this.field_UserName = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseForceNotifyData", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253958x == iHashCode) {
                try {
                    this.field_ExtInfo = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseForceNotifyData", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253959y == iHashCode) {
                try {
                    this.field_Status = cursor.getInt(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseForceNotifyData", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253960z == iHashCode) {
                try {
                    this.field_Type = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseForceNotifyData", th14, "convertFrom %s", columnNames[i16]);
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
        if (this.f253961d) {
            contentValues.put("ForcePushId", this.field_ForcePushId);
        }
        if (this.f253962e) {
            contentValues.put("CreateTime", Long.valueOf(this.field_CreateTime));
        }
        if (this.f253963f) {
            contentValues.put("ExpiredTime", Long.valueOf(this.field_ExpiredTime));
        }
        if (this.f253964g) {
            contentValues.put("Description", this.field_Description);
        }
        if (this.f253965h) {
            contentValues.put("UserIcon", this.field_UserIcon);
        }
        if (this.f253966i) {
            contentValues.put("UserName", this.field_UserName);
        }
        if (this.f253967m) {
            contentValues.put("ExtInfo", this.field_ExtInfo);
        }
        if (this.f253968n) {
            contentValues.put("Status", Integer.valueOf(this.field_Status));
        }
        if (this.f253969o) {
            contentValues.put("Type", Integer.valueOf(this.field_Type));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseForceNotifyData", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS ForceNotifyData ( ");
        ht4.e0 e0Var = B;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f253951q) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseForceNotifyData", "createTableSql %s", str2);
            i0Var.i("ForceNotifyData", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "ForceNotifyData", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseForceNotifyData", "updateTableSql %s", str3);
            i0Var.i("ForceNotifyData", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseForceNotifyData", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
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
        return this.field_ForcePushId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253950p;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253950p.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("ForcePushId")) {
            this.field_ForcePushId = contentValues.getAsString("ForcePushId");
            if (z16) {
                this.f253961d = true;
            }
        }
        if (contentValues.containsKey("CreateTime")) {
            this.field_CreateTime = contentValues.getAsLong("CreateTime").longValue();
            if (z16) {
                this.f253962e = true;
            }
        }
        if (contentValues.containsKey("ExpiredTime")) {
            this.field_ExpiredTime = contentValues.getAsLong("ExpiredTime").longValue();
            if (z16) {
                this.f253963f = true;
            }
        }
        if (contentValues.containsKey("Description")) {
            this.field_Description = contentValues.getAsString("Description");
            if (z16) {
                this.f253964g = true;
            }
        }
        if (contentValues.containsKey("UserIcon")) {
            this.field_UserIcon = contentValues.getAsString("UserIcon");
            if (z16) {
                this.f253965h = true;
            }
        }
        if (contentValues.containsKey("UserName")) {
            this.field_UserName = contentValues.getAsString("UserName");
            if (z16) {
                this.f253966i = true;
            }
        }
        if (contentValues.containsKey("ExtInfo")) {
            this.field_ExtInfo = contentValues.getAsString("ExtInfo");
            if (z16) {
                this.f253967m = true;
            }
        }
        if (contentValues.containsKey("Status")) {
            this.field_Status = contentValues.getAsInteger("Status").intValue();
            if (z16) {
                this.f253968n = true;
            }
        }
        if (contentValues.containsKey("Type")) {
            this.field_Type = contentValues.getAsInteger("Type").intValue();
            if (z16) {
                this.f253969o = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
