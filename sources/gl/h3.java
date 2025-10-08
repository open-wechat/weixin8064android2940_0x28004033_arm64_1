package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class h3 extends ht4.f0 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final ht4.e0 D;
    public static final kt4.e E;

    /* renamed from: p, reason: collision with root package name */
    public static final lt4.i0 f249816p;

    /* renamed from: q, reason: collision with root package name */
    public static final lt4.a f249817q;

    /* renamed from: r, reason: collision with root package name */
    public static final lt4.a f249818r;

    /* renamed from: s, reason: collision with root package name */
    public static final String[] f249819s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f249820t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f249821u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f249822v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f249823w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f249824x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f249825y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f249826z;
    private String field_clientVersion;
    private int field_delFlag;
    private String field_delSource;
    private long field_delTime;
    private int field_delType;
    private int field_favId;
    private int field_itemType;
    private String field_oriXml;
    private long field_updateTime;

    /* renamed from: d, reason: collision with root package name */
    public boolean f249827d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f249828e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f249829f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f249830g = false;

    /* renamed from: h, reason: collision with root package name */
    public boolean f249831h = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f249832i = false;

    /* renamed from: m, reason: collision with root package name */
    public boolean f249833m = false;

    /* renamed from: n, reason: collision with root package name */
    public boolean f249834n = false;

    /* renamed from: o, reason: collision with root package name */
    public boolean f249835o = false;

    static {
        lt4.i0 i0Var = new lt4.i0("FavDelInfo");
        f249816p = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f249817q = new lt4.a("favId", "int", tableName, "");
        f249818r = new lt4.a("delTime", "long", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f249819s = new String[0];
        f249820t = 97204630;
        f249821u = 1549946232;
        f249822v = -878156794;
        f249823w = -1008634031;
        f249824x = 771880589;
        f249825y = 1549961701;
        f249826z = 1177533677;
        A = -295931082;
        B = 1549531671;
        C = 108705909;
        D = initAutoDBInfo(h3.class);
        E = new kt4.e();
    }

    public static void createTable(ht4.i0 i0Var) {
        if (i0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFavDelInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS FavDelInfo ( ");
        ht4.e0 e0Var = D;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249819s) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFavDelInfo", "createTableSql %s", str2);
            i0Var.i("FavDelInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "FavDelInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFavDelInfo", "updateTableSql %s", str3);
            i0Var.i("FavDelInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFavDelInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[9];
        String[] strArr = new String[10];
        e0Var.f264827c = strArr;
        strArr[0] = "favId";
        e0Var.f264828d.put("favId", "INTEGER PRIMARY KEY ");
        e0Var.f264826b = "favId";
        e0Var.f264827c[1] = "delTime";
        e0Var.f264828d.put("delTime", "LONG default '0' ");
        e0Var.f264827c[2] = "delSource";
        e0Var.f264828d.put("delSource", "TEXT default '' ");
        e0Var.f264827c[3] = "oriXml";
        e0Var.f264828d.put("oriXml", "TEXT default '' ");
        e0Var.f264827c[4] = "clientVersion";
        e0Var.f264828d.put("clientVersion", "TEXT default '' ");
        e0Var.f264827c[5] = "delType";
        e0Var.f264828d.put("delType", "INTEGER default '0' ");
        e0Var.f264827c[6] = "itemType";
        e0Var.f264828d.put("itemType", "INTEGER default '0' ");
        e0Var.f264827c[7] = d4.COL_UPDATETIME;
        e0Var.f264828d.put(d4.COL_UPDATETIME, "LONG default '0' ");
        e0Var.f264827c[8] = "delFlag";
        e0Var.f264828d.put("delFlag", "INTEGER default '0' ");
        e0Var.f264827c[9] = "rowid";
        e0Var.f264829e = " favId INTEGER PRIMARY KEY ,  delTime LONG default '0' ,  delSource TEXT default '' ,  oriXml TEXT default '' ,  clientVersion TEXT default '' ,  delType INTEGER default '0' ,  itemType INTEGER default '0' ,  updateTime LONG default '0' ,  delFlag INTEGER default '0' ";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        return e0Var;
    }

    public long D0() {
        return this.field_delTime;
    }

    public long E0() {
        return this.field_updateTime;
    }

    public void F0(String str) {
        this.field_clientVersion = str;
        this.f249831h = true;
    }

    public void G0(int i16) {
        this.field_delFlag = i16;
        this.f249835o = true;
    }

    public void I0(long j16) {
        this.field_delTime = j16;
        this.f249828e = true;
    }

    public void J0(int i16) {
        this.field_delType = i16;
        this.f249832i = true;
    }

    public void K0(int i16) {
        this.field_favId = i16;
        this.f249827d = true;
    }

    public void L0(int i16) {
        this.field_itemType = i16;
        this.f249833m = true;
    }

    public void O0(long j16) {
        this.field_updateTime = j16;
        this.f249834n = true;
    }

    @Override // ht4.f0
    /* renamed from: P0, reason: merged with bridge method [inline-methods] */
    public JSONObject toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            oy0.f.b(jSONObject, "favId", Integer.valueOf(this.field_favId));
            oy0.f.b(jSONObject, "delTime", Long.valueOf(this.field_delTime));
            oy0.f.b(jSONObject, "delSource", this.field_delSource);
            oy0.f.b(jSONObject, "oriXml", this.field_oriXml);
            oy0.f.b(jSONObject, "clientVersion", this.field_clientVersion);
            oy0.f.b(jSONObject, "delType", Integer.valueOf(this.field_delType));
            oy0.f.b(jSONObject, "itemType", Integer.valueOf(this.field_itemType));
            oy0.f.b(jSONObject, d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
            oy0.f.b(jSONObject, "delFlag", Integer.valueOf(this.field_delFlag));
        } catch (Exception unused) {
        }
        return jSONObject;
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
            if (f249820t == iHashCode) {
                try {
                    this.field_favId = cursor.getInt(i16);
                    this.f249827d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavDelInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249821u == iHashCode) {
                try {
                    this.field_delTime = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavDelInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249822v == iHashCode) {
                try {
                    this.field_delSource = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavDelInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249823w == iHashCode) {
                try {
                    this.field_oriXml = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavDelInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249824x == iHashCode) {
                try {
                    this.field_clientVersion = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavDelInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249825y == iHashCode) {
                try {
                    this.field_delType = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavDelInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249826z == iHashCode) {
                try {
                    this.field_itemType = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavDelInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavDelInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_delFlag = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavDelInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249827d) {
            contentValues.put("favId", Integer.valueOf(this.field_favId));
        }
        if (this.f249828e) {
            contentValues.put("delTime", Long.valueOf(this.field_delTime));
        }
        if (this.field_delSource == null) {
            this.field_delSource = "";
        }
        if (this.f249829f) {
            contentValues.put("delSource", this.field_delSource);
        }
        if (this.field_oriXml == null) {
            this.field_oriXml = "";
        }
        if (this.f249830g) {
            contentValues.put("oriXml", this.field_oriXml);
        }
        if (this.field_clientVersion == null) {
            this.field_clientVersion = "";
        }
        if (this.f249831h) {
            contentValues.put("clientVersion", this.field_clientVersion);
        }
        if (this.f249832i) {
            contentValues.put("delType", Integer.valueOf(this.field_delType));
        }
        if (this.f249833m) {
            contentValues.put("itemType", Integer.valueOf(this.field_itemType));
        }
        if (this.f249834n) {
            contentValues.put(d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
        }
        if (this.f249835o) {
            contentValues.put("delFlag", Integer.valueOf(this.field_delFlag));
        }
        long j16 = this.systemRowid;
        if (j16 > 0) {
            contentValues.put("rowid", Long.valueOf(j16));
        }
        return contentValues;
    }

    @Override // ht4.f0
    public void createMyTable(ht4.i0 i0Var) {
        createTable(i0Var);
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return D;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return E;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Integer.valueOf(this.field_favId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249816p;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249816p.f300486a;
    }

    public int y0() {
        return this.field_delFlag;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("favId")) {
            this.field_favId = contentValues.getAsInteger("favId").intValue();
            if (z16) {
                this.f249827d = true;
            }
        }
        if (contentValues.containsKey("delTime")) {
            this.field_delTime = contentValues.getAsLong("delTime").longValue();
            if (z16) {
                this.f249828e = true;
            }
        }
        if (contentValues.containsKey("delSource")) {
            this.field_delSource = contentValues.getAsString("delSource");
            if (z16) {
                this.f249829f = true;
            }
        }
        if (contentValues.containsKey("oriXml")) {
            this.field_oriXml = contentValues.getAsString("oriXml");
            if (z16) {
                this.f249830g = true;
            }
        }
        if (contentValues.containsKey("clientVersion")) {
            this.field_clientVersion = contentValues.getAsString("clientVersion");
            if (z16) {
                this.f249831h = true;
            }
        }
        if (contentValues.containsKey("delType")) {
            this.field_delType = contentValues.getAsInteger("delType").intValue();
            if (z16) {
                this.f249832i = true;
            }
        }
        if (contentValues.containsKey("itemType")) {
            this.field_itemType = contentValues.getAsInteger("itemType").intValue();
            if (z16) {
                this.f249833m = true;
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f249834n = true;
            }
        }
        if (contentValues.containsKey("delFlag")) {
            this.field_delFlag = contentValues.getAsInteger("delFlag").intValue();
            if (z16) {
                this.f249835o = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
