package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class yb extends ht4.f0 {
    public static final kt4.e A;

    /* renamed from: o, reason: collision with root package name */
    public static final lt4.i0 f253862o;

    /* renamed from: p, reason: collision with root package name */
    public static final String[] f253863p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f253864q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f253865r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f253866s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f253867t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f253868u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f253869v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f253870w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f253871x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f253872y;

    /* renamed from: z, reason: collision with root package name */
    public static final ht4.e0 f253873z;
    public String field_appId;
    public String field_appIdKey;
    public long field_expireTime;
    public String field_localFile;
    public long field_size;
    public long field_timeStamp;
    public String field_value;
    public String field_weight;

    /* renamed from: d, reason: collision with root package name */
    public boolean f253874d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f253875e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f253876f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f253877g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f253878h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f253879i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f253880m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f253881n = true;

    static {
        lt4.i0 i0Var = new lt4.i0("WebViewData");
        f253862o = i0Var;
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
        f253863p = new String[0];
        f253864q = 93028124;
        f253865r = 1147011491;
        f253866s = 111972721;
        f253867t = -791592328;
        f253868u = -834724724;
        f253869v = 25573622;
        f253870w = 3530753;
        f253871x = -1205625977;
        f253872y = 108705909;
        f253873z = initAutoDBInfo(yb.class);
        A = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[8];
        String[] strArr = new String[9];
        e0Var.f264827c = strArr;
        strArr[0] = "appId";
        e0Var.f264828d.put("appId", "TEXT");
        e0Var.f264827c[1] = "appIdKey";
        e0Var.f264828d.put("appIdKey", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "appIdKey";
        e0Var.f264827c[2] = "value";
        e0Var.f264828d.put("value", "TEXT");
        e0Var.f264827c[3] = "weight";
        e0Var.f264828d.put("weight", "TEXT");
        e0Var.f264827c[4] = "expireTime";
        e0Var.f264828d.put("expireTime", "LONG");
        e0Var.f264827c[5] = "timeStamp";
        e0Var.f264828d.put("timeStamp", "LONG");
        e0Var.f264827c[6] = "size";
        e0Var.f264828d.put("size", "LONG");
        e0Var.f264827c[7] = "localFile";
        e0Var.f264828d.put("localFile", "TEXT");
        e0Var.f264827c[8] = "rowid";
        e0Var.f264829e = " appId TEXT,  appIdKey TEXT PRIMARY KEY ,  value TEXT,  weight TEXT,  expireTime LONG,  timeStamp LONG,  size LONG,  localFile TEXT";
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
            if (f253864q == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWebViewData", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253865r == iHashCode) {
                try {
                    this.field_appIdKey = cursor.getString(i16);
                    this.f253875e = true;
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWebViewData", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253866s == iHashCode) {
                try {
                    this.field_value = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWebViewData", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253867t == iHashCode) {
                try {
                    this.field_weight = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWebViewData", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253868u == iHashCode) {
                try {
                    this.field_expireTime = cursor.getLong(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWebViewData", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253869v == iHashCode) {
                try {
                    this.field_timeStamp = cursor.getLong(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWebViewData", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253870w == iHashCode) {
                try {
                    this.field_size = cursor.getLong(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWebViewData", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253871x == iHashCode) {
                try {
                    this.field_localFile = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWebViewData", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253872y == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f253874d) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.f253875e) {
            contentValues.put("appIdKey", this.field_appIdKey);
        }
        if (this.f253876f) {
            contentValues.put("value", this.field_value);
        }
        if (this.f253877g) {
            contentValues.put("weight", this.field_weight);
        }
        if (this.f253878h) {
            contentValues.put("expireTime", Long.valueOf(this.field_expireTime));
        }
        if (this.f253879i) {
            contentValues.put("timeStamp", Long.valueOf(this.field_timeStamp));
        }
        if (this.f253880m) {
            contentValues.put("size", Long.valueOf(this.field_size));
        }
        if (this.f253881n) {
            contentValues.put("localFile", this.field_localFile);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseWebViewData", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS WebViewData ( ");
        ht4.e0 e0Var = f253873z;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f253863p) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWebViewData", "createTableSql %s", str2);
            i0Var.i("WebViewData", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "WebViewData", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWebViewData", "updateTableSql %s", str3);
            i0Var.i("WebViewData", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWebViewData", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f253873z;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return A;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_appIdKey;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253862o;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253862o.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f253874d = true;
            }
        }
        if (contentValues.containsKey("appIdKey")) {
            this.field_appIdKey = contentValues.getAsString("appIdKey");
            if (z16) {
                this.f253875e = true;
            }
        }
        if (contentValues.containsKey("value")) {
            this.field_value = contentValues.getAsString("value");
            if (z16) {
                this.f253876f = true;
            }
        }
        if (contentValues.containsKey("weight")) {
            this.field_weight = contentValues.getAsString("weight");
            if (z16) {
                this.f253877g = true;
            }
        }
        if (contentValues.containsKey("expireTime")) {
            this.field_expireTime = contentValues.getAsLong("expireTime").longValue();
            if (z16) {
                this.f253878h = true;
            }
        }
        if (contentValues.containsKey("timeStamp")) {
            this.field_timeStamp = contentValues.getAsLong("timeStamp").longValue();
            if (z16) {
                this.f253879i = true;
            }
        }
        if (contentValues.containsKey("size")) {
            this.field_size = contentValues.getAsLong("size").longValue();
            if (z16) {
                this.f253880m = true;
            }
        }
        if (contentValues.containsKey("localFile")) {
            this.field_localFile = contentValues.getAsString("localFile");
            if (z16) {
                this.f253881n = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
