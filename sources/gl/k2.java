package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class k2 extends ht4.f0 {
    public static final int A;
    public static final ht4.e0 B;
    public static final kt4.e C;

    /* renamed from: n, reason: collision with root package name */
    public static final lt4.i0 f250501n;

    /* renamed from: o, reason: collision with root package name */
    public static final lt4.a f250502o;

    /* renamed from: p, reason: collision with root package name */
    public static final lt4.a f250503p;

    /* renamed from: q, reason: collision with root package name */
    public static final lt4.a f250504q;

    /* renamed from: r, reason: collision with root package name */
    public static final lt4.a f250505r;

    /* renamed from: s, reason: collision with root package name */
    public static final String[] f250506s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f250507t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f250508u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f250509v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f250510w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f250511x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f250512y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f250513z;
    private long field_bizType;
    private byte[] field_extData;
    private String field_id;
    private String field_md5;
    private String field_path;
    private long field_size;
    private long field_updateTime;

    /* renamed from: d, reason: collision with root package name */
    public boolean f250514d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f250515e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f250516f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f250517g = false;

    /* renamed from: h, reason: collision with root package name */
    public boolean f250518h = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f250519i = false;

    /* renamed from: m, reason: collision with root package name */
    public boolean f250520m = false;

    static {
        lt4.i0 i0Var = new lt4.i0("DupCheckInfo");
        f250501n = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250502o = new lt4.a(d4.COL_ID, "string", tableName, "");
        f250503p = new lt4.a("md5", "string", tableName, "");
        f250504q = new lt4.a("size", "long", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250505r = new lt4.a(d4.COL_UPDATETIME, "long", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250506s = new String[]{"CREATE INDEX IF NOT EXISTS md5Index ON DupCheckInfo(md5)"};
        f250507t = 3355;
        f250508u = 107902;
        f250509v = 3530753;
        f250510w = 3433509;
        f250511x = -97599763;
        f250512y = -295931082;
        f250513z = -1306659477;
        A = 108705909;
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[7];
        String[] strArr = new String[8];
        e0Var.f264827c = strArr;
        strArr[0] = d4.COL_ID;
        e0Var.f264828d.put(d4.COL_ID, "TEXT PRIMARY KEY ");
        e0Var.f264826b = d4.COL_ID;
        e0Var.f264827c[1] = "md5";
        e0Var.f264828d.put("md5", "TEXT");
        e0Var.f264827c[2] = "size";
        e0Var.f264828d.put("size", "LONG default '0' ");
        e0Var.f264827c[3] = ConstantsKinda.INTENT_LITEAPP_PATH;
        e0Var.f264828d.put(ConstantsKinda.INTENT_LITEAPP_PATH, "TEXT default '' ");
        e0Var.f264827c[4] = "bizType";
        e0Var.f264828d.put("bizType", "LONG default '0' ");
        e0Var.f264827c[5] = d4.COL_UPDATETIME;
        e0Var.f264828d.put(d4.COL_UPDATETIME, "LONG default '0' ");
        e0Var.f264827c[6] = "extData";
        e0Var.f264828d.put("extData", "BLOB");
        e0Var.f264827c[7] = "rowid";
        e0Var.f264829e = " id TEXT PRIMARY KEY ,  md5 TEXT,  size LONG default '0' ,  path TEXT default '' ,  bizType LONG default '0' ,  updateTime LONG default '0' ,  extData BLOB";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        B = e0Var;
        C = new kt4.e();
    }

    public static final lt4.g0 I0(String str) {
        lt4.d0 d0VarI = f250501n.i();
        d0VarI.f300465d = f250502o.j(str);
        d0VarI.f300464c = "MicroMsg.SDK.BaseDupCheckInfo";
        return d0VarI.a();
    }

    public static final it4.b y0(k2 k2Var, boolean z16) {
        if (!z16) {
            return new it4.b(k2Var, null, null, "MicroMsg.SDK.BaseDupCheckInfo");
        }
        k2Var.getClass();
        kt4.c cVar = new kt4.c(kt4.b.f294022e, String.valueOf(k2Var.field_id), "MicroMsg.SDK.BaseDupCheckInfo");
        cVar.f294028d = k2Var;
        return new it4.b(k2Var, cVar, C, "MicroMsg.SDK.BaseDupCheckInfo");
    }

    public long D0() {
        return this.field_bizType;
    }

    public byte[] E0() {
        return this.field_extData;
    }

    public String F0() {
        return this.field_id;
    }

    public long G0() {
        return this.field_size;
    }

    public void J0(long j16) {
        this.field_bizType = j16;
        this.f250518h = true;
    }

    public void K0(byte[] bArr) {
        this.field_extData = bArr;
        this.f250520m = true;
    }

    public void L0(String str) {
        this.field_id = str;
        this.f250514d = true;
    }

    public void O0(String str) {
        this.field_md5 = str;
        this.f250515e = true;
    }

    public void P0(String str) {
        this.field_path = str;
        this.f250517g = true;
    }

    public void Q0(long j16) {
        this.field_size = j16;
        this.f250516f = true;
    }

    public void R0(long j16) {
        this.field_updateTime = j16;
        this.f250519i = true;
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
            if (f250507t == iHashCode) {
                try {
                    this.field_id = cursor.getString(i16);
                    this.f250514d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseDupCheckInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250508u == iHashCode) {
                try {
                    this.field_md5 = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseDupCheckInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250509v == iHashCode) {
                try {
                    this.field_size = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseDupCheckInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250510w == iHashCode) {
                try {
                    this.field_path = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseDupCheckInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250511x == iHashCode) {
                try {
                    this.field_bizType = cursor.getLong(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseDupCheckInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250512y == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseDupCheckInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250513z == iHashCode) {
                try {
                    this.field_extData = cursor.getBlob(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseDupCheckInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250514d) {
            contentValues.put(d4.COL_ID, this.field_id);
        }
        if (this.f250515e) {
            contentValues.put("md5", this.field_md5);
        }
        if (this.f250516f) {
            contentValues.put("size", Long.valueOf(this.field_size));
        }
        if (this.field_path == null) {
            this.field_path = "";
        }
        if (this.f250517g) {
            contentValues.put(ConstantsKinda.INTENT_LITEAPP_PATH, this.field_path);
        }
        if (this.f250518h) {
            contentValues.put("bizType", Long.valueOf(this.field_bizType));
        }
        if (this.f250519i) {
            contentValues.put(d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
        }
        if (this.f250520m) {
            contentValues.put("extData", this.field_extData);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseDupCheckInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS DupCheckInfo ( ");
        ht4.e0 e0Var = B;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250506s) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseDupCheckInfo", "createTableSql %s", str2);
            i0Var.i("DupCheckInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "DupCheckInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseDupCheckInfo", "updateTableSql %s", str3);
            i0Var.i("DupCheckInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseDupCheckInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return B;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return C;
    }

    public String getPath() {
        return this.field_path;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_id;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250501n;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250501n.f300486a;
    }

    public long replaceToDB(ht4.i0 i0Var, boolean z16) {
        it4.d dVar;
        if (z16) {
            kt4.c cVar = new kt4.c(kt4.b.f294021d, String.valueOf(this.field_id), "MicroMsg.SDK.BaseDupCheckInfo");
            cVar.f294028d = this;
            dVar = new it4.d(this, cVar, C, "MicroMsg.SDK.BaseDupCheckInfo");
        } else {
            dVar = new it4.d(this, null, null, "MicroMsg.SDK.BaseDupCheckInfo");
        }
        return dVar.a(i0Var);
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(d4.COL_ID)) {
            this.field_id = contentValues.getAsString(d4.COL_ID);
            if (z16) {
                this.f250514d = true;
            }
        }
        if (contentValues.containsKey("md5")) {
            this.field_md5 = contentValues.getAsString("md5");
            if (z16) {
                this.f250515e = true;
            }
        }
        if (contentValues.containsKey("size")) {
            this.field_size = contentValues.getAsLong("size").longValue();
            if (z16) {
                this.f250516f = true;
            }
        }
        if (contentValues.containsKey(ConstantsKinda.INTENT_LITEAPP_PATH)) {
            this.field_path = contentValues.getAsString(ConstantsKinda.INTENT_LITEAPP_PATH);
            if (z16) {
                this.f250517g = true;
            }
        }
        if (contentValues.containsKey("bizType")) {
            this.field_bizType = contentValues.getAsLong("bizType").longValue();
            if (z16) {
                this.f250518h = true;
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f250519i = true;
            }
        }
        if (contentValues.containsKey("extData")) {
            this.field_extData = contentValues.getAsByteArray("extData");
            if (z16) {
                this.f250520m = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
